package com.feitu.app.service.server;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.app.constant.BroadcastGuildConstants;
import com.feitu.app.constant.UserCacheConstants;
import com.feitu.app.utils.broadcastguild.AppBroadcastGuildUtils;
import com.feitu.broadcast.domain.*;
import com.feitu.broadcast.mapper.*;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.mylock.RedisDistributedLock;
import com.feitu.common.utils.uuid.UUID;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.service.ISysUserService;
import com.feitu.system.service.SysBackConnectAppService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.TimeUnit;

import static com.feitu.common.utils.uuid.UUID.NormalID;

/**
 * \* @author: Predator
 * \* Date: 2024/1/9 13:46
 * \* Description:
 * \ app 用户注册工会操作操作
 */
@Service
public class FeituAppBroadcastGuildServer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    //redis锁使用
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    //工会操作
    @Autowired
    private BroadcastGuildMapper broadcastGuildMapper;

    //后台用户注册
    @Autowired
    private ISysUserService userService;

    //app和back用户
    @Autowired
    private SysBackConnectAppService sysBackConnectAppService;

    //主播签约表
    @Autowired
    private BroadcastMemberMapper broadcastMemberMapper;

    //房间表
    @Autowired
    private BroadcastRoomMapper broadcastRoomMapper;

    //房间是否开播
    @Autowired
    private BroadcastDebutLogMapper broadcastDebutLogMapper;


    /***
     *	\* @return java.lang.String
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  检验是否有创建一半的工会
     **/
    public BroadcastGuild selectBroadcastGuild() {

        //查询app用户关联（后台）用户数据 存在查询id
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppService.getOne(new LambdaQueryWrapper<SysBackConnectApp>().
                eq(SysBackConnectApp::getUserAppId, SecurityUtils.getUserId()));

        if (ObjectUtil.isNotEmpty(sysBackConnectApp)) {
            //查询工会
            return broadcastGuildMapper.selectOne(new LambdaQueryWrapper<BroadcastGuild>().
                    eq(BroadcastGuild::getUserId, sysBackConnectApp.getUserId()));
        }

        return null;
    }

    /***
     *	\* @param broadcastGuild 信息
     *	\* @return java.lang.boolean
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  设置 对公 对私判断
     *  \*
     **/
    public boolean setGuildMode(String guildMode) {
        //保存对象创建
        BroadcastGuild broadcastGuild = new BroadcastGuild();

        //判断参数校验
        if (Constants.SUCCESS.equals(guildMode)) {
            broadcastGuild.setGuildMode(Constants.SUCCESS);
        } else if (Constants.FAIL.equals(guildMode)) {
            broadcastGuild.setGuildMode(Constants.FAIL);
        } else {
            throw new BaseException("工会创建参数错误！");
        }

        //判断是否有（后台）用户并创建（后台）用户  并关联app用户
        if (createUser()) {
            //用户存在查询id
            Long backUserId = cacheUserId();
            Long guildId = Long.valueOf(NormalID());

            //key 前缀+后台用户id
            String key = BroadcastGuildConstants.APP_CATCH_GUILD_ID + backUserId;
            stringRedisTemplate.opsForValue().set(key, String.valueOf(guildId), 30, TimeUnit.MINUTES);

            //构建工会数据
            broadcastGuild.setGuildId(guildId);

            broadcastGuild.setCreateBy(backUserId);
            broadcastGuild.setUserId(backUserId);
            //保存
            return broadcastGuildMapper.insert(broadcastGuild) > 0;
        }

        return false;

    }


    /***
     *	\* @param broadcastGuild 修改信息
     *	\* @return int
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  注册时分批次修改
     *  \*
     **/
    public int updateBroadcastGuild(BroadcastGuild broadcastGuild) {

        //添加认证
        AppBroadcastGuildUtils.matchBroadcastGuild(broadcastGuild, broadcastGuildMapper);

        //添加工会id
        broadcastGuild.setGuildId(cacheUserGuildId());
        //加入操作人
        broadcastGuild.setUpdateBy(cacheUserId());
        return broadcastGuildMapper.updateById(broadcastGuild);
    }

    /***
     *	\* @param broadcastGuild 信息
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  提交审核工会
     *  \*
     **/
    public int submit(BroadcastGuild broadcastGuild) {

        BroadcastGuild result = broadcastGuildMapper.selectOne(new LambdaQueryWrapper<BroadcastGuild>()
                .eq(BroadcastGuild::getGuildName, broadcastGuild.getGuildName()));

        //判断工会名称
        if (ObjectUtil.isNotEmpty(result)) {
            throw new BaseException("工会名称不能一样，提交失败！");
        }

        broadcastGuild.setGuildId(cacheUserGuildId());

        //更换审核状态 0
        broadcastGuild.setGuildType(Constants.SUCCESS);

        //加入操作人
        broadcastGuild.setUpdateBy(cacheUserId());
        //删除缓存
        delCacheUserId();

        return broadcastGuildMapper.updateById(broadcastGuild);

    }

    /**
     * @param userId 退出app用户id
     * @Date 2024/1/16 13:25
     * @Author Predator
     * @Description 退出工会
     **/
    @Transactional
    public void exitGuild(Long userId) {
        //查看主播签约表
        BroadcastMember broadcastMember = broadcastMemberMapper.selectOne(new LambdaQueryWrapper<BroadcastMember>()
                .eq(BroadcastMember::getUserId, userId));

        //判断是否是工会长
        BroadcastGuild broadcastGuild = broadcastGuildMapper.selectById(broadcastMember.getGuildId());

        //是工会长判断
        if (ObjectUtil.isNotEmpty(broadcastGuild)
                && userId.equals(broadcastGuild.getUserId())) {
            throw new BaseException("工会长不允许退出公户！");
        }

        //有房间处理
        Long roomId = broadcastMember.getRoomId();
        if (ObjectUtil.isNotEmpty(roomId)) {
            //判断房间是否在开播
            BroadcastDebutLog byRoomId = broadcastDebutLogMapper.findByRoomId(roomId);

            //判断是否开播中
            if (ObjectUtil.isNotEmpty(byRoomId)) {
                throw new BaseException("房间未关闭！");
            }

            //（逻辑删除）处理房间问题 broadcast_room
            broadcastRoomMapper.deleteById(roomId);
        }

        //(直接删除)删除签约表
        broadcastMemberMapper.deleteById(broadcastMember.getMemberId());

    }

    /***
     *	\* @return Long 获取工会id
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  缓存工会id 保存 操作
     **/
    private Long cacheUserGuildId() {
        Long backUserId = cacheUserId();
        //key 前缀+后台用户id
        String key = BroadcastGuildConstants.APP_CATCH_GUILD_ID + backUserId;
        String guildId = stringRedisTemplate.opsForValue().get(key);

        if (CharSequenceUtil.isEmpty(guildId)) {

            BroadcastGuild result = broadcastGuildMapper.selectOne(new LambdaQueryWrapper<BroadcastGuild>().
                    eq(BroadcastGuild::getUserId, backUserId));

            if (ObjectUtil.isNotEmpty(result)) {
                //缓存
                stringRedisTemplate.opsForValue().set(key, String.valueOf(result.getGuildId()), 30, TimeUnit.MINUTES);

                return result.getGuildId();
            } else {
                throw new BaseException("网络延迟操作失败！");
            }

        } else {
            return Long.valueOf(guildId);
        }


    }

    /***
     *	\* @return Long 后台用户id
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  缓存app用户对应工会id 保存 操作
     **/
    private Long cacheUserId() {
        Long appUserid = SecurityUtils.getUserId();
        //key 前缀+app用户
        String key = UserCacheConstants.BACK_APP + appUserid;
        String backUserId = stringRedisTemplate.opsForValue().get(key);

        if (CharSequenceUtil.isEmpty(backUserId)) {

            SysBackConnectApp sysBackConnectApp = sysBackConnectAppService.getOne(new LambdaQueryWrapper<SysBackConnectApp>().
                    eq(SysBackConnectApp::getUserAppId, appUserid));

            if (ObjectUtil.isNotEmpty(sysBackConnectApp)) {
                //缓存
                stringRedisTemplate.opsForValue().set(key, String.valueOf(sysBackConnectApp.getUserId()), 30, TimeUnit.MINUTES);

                return sysBackConnectApp.getUserId();
            } else {
                // TODO: 创建后台用户
                createUser();
                //获取缓存数据
                return cacheUserId();
            }
        } else {
            return Long.valueOf(backUserId);
        }

    }

    /***
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  提交 删除缓存
     **/
    private void delCacheUserId() {
        Long userid = SecurityUtils.getUserId();
        //key 前缀+app用户
        String backUserKey = UserCacheConstants.BACK_APP + userid;

        String backUserId = stringRedisTemplate.opsForValue().get(backUserKey);
        if (ObjectUtil.isNotEmpty(backUserId)) {
            //key 前缀+后台用户id
            String guildKey = BroadcastGuildConstants.APP_CATCH_GUILD_ID + backUserId;
            //删除工会id缓存
            stringRedisTemplate.delete(guildKey);
        }
        //删除用户缓存
        stringRedisTemplate.delete(backUserKey);
    }

    /***
     *	\* @param broadcastGuild 修改信息
     *	\* @return int
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  判断是否有（后台）用户并创建（后台）用户  并关联app用户
     **/
    private boolean createUser() {
        /*******************app用户注册后台用用户************************/
        String username = SecurityUtils.getUsername();
        Long appUserId = SecurityUtils.getUserId();

        SysUser sysUser = new SysUser();
        sysUser.setUserName(username);

        /*后台用户不存在时 (双检加锁)*/
        if (userService.checkUserNameUnique(sysUser)) {
            //构建对象
            sysUser.setPhonenumber(username);
            //生成用户id
            Long backUserId = Long.parseLong(UUID.NormalID());
            sysUser.setUserId(backUserId);

            //redis加锁
            RedisDistributedLock lock = new RedisDistributedLock(stringRedisTemplate, "register_lock:" + username);
            lock.lock();
            try {
                //账号密码验证
                if (userService.checkUserNameUnique(sysUser) &&
                        //后台注册用户信息
                        userService.registerUser(sysUser) &&
                        //创建关联用户
                        sysBackConnectAppService.save(new SysBackConnectApp(appUserId, backUserId))) {

                    //保存缓存
                    stringRedisTemplate.opsForValue().set(UserCacheConstants.BACK_APP + appUserId,
                            String.valueOf(backUserId), 30, TimeUnit.MINUTES);
                    return true;
                }
            } finally {
                lock.unlock();
            }

        } else {  //判断有账号但是没有关联

            SysBackConnectApp sysBackConnectApp = sysBackConnectAppService.getOne(new LambdaQueryWrapper<SysBackConnectApp>().
                    eq(SysBackConnectApp::getUserAppId, appUserId));

            if (ObjectUtil.isEmpty(sysBackConnectApp)) {
                //查询后台用户
                Long backUserId = userService.selectUserIdByUserName(username);
                sysBackConnectAppService.save(new SysBackConnectApp(appUserId, backUserId));

                //保存缓存
                stringRedisTemplate.opsForValue().set(UserCacheConstants.BACK_APP + appUserId,
                        String.valueOf(backUserId), 30, TimeUnit.MINUTES);
            }
            return true;
        }

        return false;
    }

}
