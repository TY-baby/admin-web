package com.feitu.broadcast.service.impl;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.broadcast.MyJob.BroadcastMyJob;
import com.feitu.broadcast.config.JobConfig;
import com.feitu.broadcast.constant.BaseConstans;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.vo.BroadcastGuildVo;
import com.feitu.broadcast.domain.vo.BroadcastMemberVo;
import com.feitu.broadcast.domain.vo.GuildHistoryVo;
import com.feitu.broadcast.mapper.BroadcastGuildMapper;
import com.feitu.broadcast.mapper.BroadcastMemberMapper;
import com.feitu.broadcast.mapper.BroadcastRoomMapper;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.service.SysBackConnectAppService;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.feitu.broadcast.constant.BaseConstans.*;
import static com.feitu.common.constant.NumberConstant.ONE_STRING;
import static com.feitu.common.constant.NumberConstant.THREE;
import static com.feitu.common.utils.uuid.UUID.NormalID;

/**
 * 公会
 * Service业务层处理
 *
 * @author LJ
 * @date 2023-10-12
 */
@Service
public class BroadcastGuildServiceImpl extends ServiceImpl<BroadcastGuildMapper, BroadcastGuild> implements IBroadcastGuildService {
    @Autowired
    private BroadcastGuildMapper broadcastGuildMapper;
    @Autowired
    private BroadcastMemberMapper broadcastMemberMapper;
    @Autowired
    private BroadcastRoomMapper broadcastRoomMapper;

    @Autowired
    private SysBackConnectAppService sysBackConnectAppService;

    /**
     * 查询公会
     *
     * @param guildId 公会
     *                主键
     * @return 公会
     */
    @Override
    public BroadcastGuild selectBroadcastGuildByGuildId(Long guildId) {
        return broadcastGuildMapper.selectBroadcastGuildByGuildId(guildId);
    }

    /**
     * 查询公会
     * 列表
     *
     * @param broadcastGuild 公会
     * @return 公会
     */
    @Override
    public List<BroadcastGuild> selectBroadcastGuildList(BroadcastGuild broadcastGuild) {

        LambdaQueryWrapper<BroadcastGuild> query = new LambdaQueryWrapper<>();
        query.like(!StringUtils.isEmpty(broadcastGuild.getGuildName()), BroadcastGuild::getGuildName, broadcastGuild.getGuildName())
                .eq(!StringUtils.isEmpty(broadcastGuild.getGuildType()), BroadcastGuild::getGuildType, broadcastGuild.getGuildType())
                .eq(!StringUtils.isEmpty(broadcastGuild.getGuildMode()), BroadcastGuild::getGuildMode, broadcastGuild.getGuildMode())
                .eq(!StringUtils.isEmpty(broadcastGuild.getGuildId()), BroadcastGuild::getGuildId, broadcastGuild.getGuildId())
                .ne(BroadcastGuild::getGuildType, THREE)
                .like(broadcastGuild.getCreateBy() != null && broadcastGuild.getCreateBy() != 0, BroadcastGuild::getCreateBy, broadcastGuild.getCreateBy())
                .orderByDesc(BroadcastGuild::getCreateTime);
        if (broadcastGuild.getParams() != null && broadcastGuild.getParams().size() != 0)
            query.between(BroadcastGuild::getCreateTime, broadcastGuild.getParams().get("beginTime"), broadcastGuild.getParams().get("endTime"));

        return broadcastGuildMapper.selectList(query);
    }

    /**
     * 新增公会
     *
     * @param broadcastGuild 公会
     * @return 结果
     */
    @Override
    public Long insertBroadcastGuild(BroadcastGuild broadcastGuild) {
        String uuid = NormalID();
        BroadcastGuild byUserId = findByUserId(SecurityUtils.getUserId());
        if (byUserId != null) throw new BaseException(String.format(GUILD_MESS_0, byUserId.getGuildName()));
        broadcastGuild.setGuildId(Long.valueOf(uuid));
        broadcastGuild.setCreateBy(SecurityUtils.getUserId());
        broadcastGuild.setUserId(SecurityUtils.getUserId());
        broadcastGuildMapper.insert(broadcastGuild);
        String guildJob = String.format("guildJob%s", broadcastGuild.getGuildId());
        String guildTrigger = String.format("guildTrigger%s", broadcastGuild.getGuildId());
        String guildGroup = String.format("guildGroup%s", broadcastGuild.getGuildId());
        try {
            new JobConfig().openJob(BroadcastMyJob.class, guildJob, guildTrigger, guildGroup);
        } catch (SchedulerException e) {
            throw new RuntimeException(e);
        }
        return broadcastGuild.getGuildId();
    }

    /**
     * 获取公会入驻信息信息
     */
    public BroadcastGuild getRegisterInfo() {
        LambdaQueryWrapper<BroadcastGuild> lambda = new LambdaQueryWrapper<>();
        lambda.eq(BroadcastGuild::getUserId, SecurityUtils.getUserId());
        return broadcastGuildMapper.selectOne(lambda);
    }

    /**
     * 判断公会是否存在，公会是否审核通过
     */
    public Boolean ifExist(Long guildId) {
        LambdaQueryWrapper<BroadcastGuild> lambda = new LambdaQueryWrapper<>();
        lambda.eq(BroadcastGuild::getGuildId, guildId);
        BroadcastGuild broadcastGuild = broadcastGuildMapper.selectOne(lambda);
        if (broadcastGuild == null) throw new BaseException(BaseConstans.GUILD_MESS_1);
        if (!ONE_STRING.equals(broadcastGuild.getGuildType()))
            throw new BaseException(String.format(GUILD_MESS_2, guildId));
        return true;
    }

    ;

    /**
     * 修改公会
     *
     * @param broadcastGuild 公会
     * @return 结果
     */
    @Override
    public int updateBroadcastGuild(BroadcastGuild broadcastGuild) {
        broadcastGuild.setUpdateBy(SecurityUtils.getUserId());
        //审核通过将公会会长加入公会成员
        if (ONE_STRING.equals(broadcastGuild.getGuildType())) {
            //通过手机号获取用户id
            BroadcastMember broadcastMember = new BroadcastMember();
            //获取用户id
            BroadcastGuild broadcastGuild1 = broadcastGuildMapper.selectById(broadcastGuild.getGuildId());

            SysBackConnectApp sysBackConnectApp = sysBackConnectAppService.getOne(new LambdaQueryWrapper<SysBackConnectApp>()
                    .eq(SysBackConnectApp::getUserId, broadcastGuild1.getUserId()));

            //判断是否存在防止重复进入
            if (ObjectUtils.isEmpty(broadcastMemberMapper.selectOne(new LambdaQueryWrapper<BroadcastMember>()
                    .eq(BroadcastMember::getUserId, sysBackConnectApp.getUserAppId())))) {

                broadcastMember.setUserId(sysBackConnectApp.getUserAppId());
                broadcastMember.setGuildId(broadcastGuild.getGuildId());
                broadcastMember.setPhonenumber(broadcastGuild.getAgentPhone());
                broadcastMember.setInviteExclusive("2"); //公会长标志位
                broadcastMemberMapper.insertBroadcastMember(broadcastMember);
            }
        }
        return broadcastGuildMapper.updateById(broadcastGuild);
    }

    /**
     * 批量删除公会
     *
     * @param guildIds 需要删除的公会主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastGuildByGuildIds(List<Long> guildIds) {

        return broadcastGuildMapper.deleteBatchIds(guildIds);
    }

    /**
     * 删除公会信息
     *
     * @param guildId 公会
     *                主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastGuildByGuildId(Long guildId) {

        return broadcastGuildMapper.deleteBroadcastGuildByGuildId(guildId);
    }

    /**
     * 根据用户id查询公会是否存在
     *
     * @param userId 用户id
     *               主键
     * @return 结果
     */
    @Override
    public BroadcastGuild findByUserId(Long userId) {
        LambdaQueryWrapper<BroadcastGuild> lambd = new LambdaQueryWrapper();
        lambd.eq(BroadcastGuild::getUserId, userId);
        return broadcastGuildMapper.selectOne(lambd);
    }

    /**
     * 根据手机端用户id查询后端id判断用户是否拥有公会
     *
     * @param userId 用户id
     *               主键
     * @return 结果
     */
    @Override
    public BroadcastGuild checkbyUserId(Long userId) {

        return broadcastGuildMapper.checkbyUserId(userId);
    }

    @Override
    public List<Long> guildIdList() {
        List<Long> guildIds = new ArrayList<>();
        LambdaQueryWrapper<BroadcastGuild> lambd = new LambdaQueryWrapper();
        broadcastGuildMapper.selectList(lambd).stream().forEach(b -> {
            guildIds.add(b.getGuildId());
        });
        return guildIds;
    }

    @Override
    public BroadcastGuild findById(Long guildId) {
        return broadcastGuildMapper.selectById(guildId);

    }


    /**
     * mq 审核报错信息添加
     *
     * @param broadcastGuild
     */
    @Override
    public boolean MqUpdateBroadcastGuild(BroadcastGuild broadcastGuild) {
        return broadcastGuildMapper.MqUpdateBroadcastGuild(broadcastGuild) > 0;
    }

    /**
     * 公会列表
     */
    public List<BroadcastGuildVo> findList(String search) {
        List<BroadcastGuildVo> list = broadcastGuildMapper.findList(search, SecurityUtils.getUserId());
        list = list.stream().filter(l -> !l.getGuildId().equals(11111111L)).collect(Collectors.toList());
        return list;
    }


    /***
     *  \* @Date 2023/12/12 10:22
     *  \* @Author Predator
     *  \* @Description
     *  \* 后台工会注册身份匹配
     **/
    @Override
    public boolean selectGuildUniqueMatching(BroadcastGuild broadcastGuild) {
        BroadcastGuild broadcastGuild1 = broadcastGuildMapper.selectlegalCard(broadcastGuild.getLegalCard());
        if (ObjectUtils.isEmpty(broadcastGuild1)) {
            return true;
        } else {
            throw new BaseException("该法人已存在审核工会/使用工会！");
        }
    }

    /**
     * 获取公会信息
     */
    public BroadcastGuildVo findGuildInfo(Long guildId) {
        return broadcastGuildMapper.findGuildInfo(guildId);

    }

    public void guildJob() {
        broadcastGuildMapper.guildJob(GUILD_MESS_3);
    }

    /**
     * @param value description
     * @return java.util.List<com.feitu.broadcast.domain.BroadcastGuild>
     * @Date 2024/2/5 18:14
     * @Author Predator
     * @Description app搜索公会
     **/
    @Override
    public List<BroadcastGuild> selectAppList(String value) {
        //为空查询全部
        if (CharSequenceUtil.isEmpty(value)) {
            return broadcastGuildMapper.selectList(new LambdaQueryWrapper<BroadcastGuild>()
                    .eq(BroadcastGuild::getGuildType, "1"));
        }

        //查询用户
        return broadcastGuildMapper.selectList(new LambdaQueryWrapper<BroadcastGuild>()
                .eq(BroadcastGuild::getGuildType, "1")
                .like(BroadcastGuild::getGuildId, value)
                .or()
                .like(BroadcastGuild::getGuildName, value));
    }

    /**
     * @param guildId 工会id
     * @return java.util.List<com.feitu.broadcast.domain.vo.GuildHistoryVo>
     * @Date 2024/3/1 14:41
     * @Author Predator
     * @Description 查询退出工会操作信息
     **/
    @Override
    public List<GuildHistoryVo> selectExitList(Long guildId) {
        return broadcastGuildMapper.selectExitList(guildId);
    }

    /**
     * @return java.lang.String
     * @Date 2024/3/5 10:30
     * @Author Predator
     * @Description
     **/
    @Override
    public Map<String, Object> guildInfo(Long guildId) {
        if (ObjectUtils.isEmpty(guildId)) {
            throw new BaseException("公会不存在！");
        }
        //查询公会
        BroadcastGuildVo guildInfo = broadcastGuildMapper.findGuildInfo(guildId);

        //获取所有工会成员成员
        List<BroadcastMemberVo> broadcastMembers = guildMember(guildId, null);

        //查询房间
        List<BroadcastRoom> broadcastRooms = broadcastRoomMapper.selectList(new LambdaQueryWrapper<BroadcastRoom>()
                .eq(BroadcastRoom::getGuildId, guildId)
                .eq(BroadcastRoom::getRoomType, 1));

        HashMap<String, Object> result = new HashMap<>();
        result.put("broadcastGuild", guildInfo); //公会信息
        result.put("BroadcastMembers", broadcastMembers); //公会成员
        result.put("broadcastRooms", broadcastRooms); //房间列表

        Long userId = SecurityUtils.getUserId();
        for (BroadcastMemberVo memberVo : broadcastMembers) {
            if (userId.equals(memberVo.getUserId())) {
                result.put("broadcastRole", memberVo.getInviteExclusive()); //公会角色
                break;
            }
        }

        return result;
    }


    /**
     * @param broadcastGuild 修改工会内容
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/4 11:53
     * @Author Predator
     * @Description 工会修改工会信息
     **/
    @Override
    public int appUpdate(BroadcastGuild broadcastGuild) {
        BroadcastMember broadcastMember = broadcastMemberMapper.selectOne(new LambdaQueryWrapper<BroadcastMember>()
                .eq(BroadcastMember::getUserId, SecurityUtils.getUserId()));

        if (ObjectUtil.isEmpty(broadcastMember)) {
            throw new BaseException("参数异常错误！");
        } else if ("0".equals(broadcastMember.getInviteExclusive())) {
            throw new BaseException("没有权限！");
        }
        //添加公会id
        broadcastGuild.setGuildId(broadcastMember.getGuildId());
        if (ObjectUtil.isNotEmpty(broadcastGuild)) {
            return broadcastGuildMapper.updateById(broadcastGuild);
        }
        return 0;
    }

    /**
     * @param userId 用户成员id
     * @param type   1设置管理员 0取消管理员
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 11:10
     * @Author Predator
     * @Description 设置工会成员管理
     **/
    @Override
    public int setManage(Long userId, String type) {
        //判断工会长账号才有权限
        Long userIdSelf = SecurityUtils.getUserId();
        BroadcastMember broadcastMember = broadcastMemberMapper.checkByUserId(userIdSelf);
        if (ObjectUtil.isNotEmpty(broadcastMember)
                && !"2".equals(broadcastMember.getInviteExclusive())) {
            throw new BaseException("没有设置权限！");
        }

        //判断设置工会长自己
        if(userIdSelf.equals(userId)){
            throw new BaseException("不能设置自己！");
        }

        //判断管理是否达到上限
        if ("1".equals(type)
                && !broadcastMemberMapper.checkManage(userId)) {
            throw new BaseException("管理员达到上限");
        }

        //设置管理员标志位
        return broadcastMemberMapper.update(null, new LambdaUpdateWrapper<BroadcastMember>()
                .set(BroadcastMember::getInviteExclusive, type)
                .eq(BroadcastMember::getUserId, userId));
    }

    /**
     * @param guildId 工会id
     * @param search  搜索条件（昵称或者id）
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 17:52
     * @Author Predator
     * @Description 查询工会成员
     **/
    @Override
    public List<BroadcastMemberVo> guildMember(Long guildId, String search) {
        //查询成员
        return broadcastMemberMapper.selectMembers(guildId, search);
    }

    /**
     * @param guildId 工会id
     * @param search  搜索条件（昵称或者id）
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 17:52
     * @Author Predator
     * @Description 查询工会房间列表
     **/
    @Override
    public List<BroadcastRoom> guildRoom(Long guildId, String search) {
        //查询房间
        LambdaQueryWrapper<BroadcastRoom> wrapper = new LambdaQueryWrapper<BroadcastRoom>()
                .eq(BroadcastRoom::getGuildId, guildId)
                .eq(BroadcastRoom::getRoomType, 1);

        //判断查询条件是否为null
        if (CharSequenceUtil.isNotEmpty(search)) {
            //查询条件
            wrapper.like(BroadcastRoom::getRoomId, search)
                    .or()
                    .like(BroadcastRoom::getRoomTitle, search);
        }

        return broadcastRoomMapper.selectList(wrapper);
    }
}
