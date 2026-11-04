package com.feitu.app.service.impl;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.BroadcastGuildExit;
import com.feitu.app.domain.BroadcastGuildPunishExit;
import com.feitu.app.domain.dto.BroadcastGuildExitDto;
import com.feitu.app.mapper.BroadcastGuildExitMapper;
import com.feitu.app.service.BroadcastGuildPunishExitService;
import com.feitu.app.service.IBroadcastGuildExitService;
import com.feitu.app.service.server.FeituAppBroadcastGuildServer;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.mapper.BroadcastMemberMapper;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.common.constant.HttpStatus;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.UserStatus;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.PageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.money.service.OrderService;
import com.feitu.system.service.SysUserInformationService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 退出工会审核Service业务层处理
 *
 * @author feitu
 * @date 2024-01-20
 */
@Service
public class BroadcastGuildExitServiceImpl extends ServiceImpl<BroadcastGuildExitMapper, BroadcastGuildExit>
        implements IBroadcastGuildExitService {


    @Autowired
    private BroadcastMemberMapper broadcastMemberMapper;

    @Autowired
    private FeituAppBroadcastGuildServer feituAppBroadcastGuildServer;

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private IBroadcastGuildService broadcastGuildService;

    //扣款消费接口
    @Autowired
    private OrderService orderService;

    //强制退出记录
    @Autowired
    private BroadcastGuildPunishExitService broadcastGuildPunishExitService;

    //罚款兔币数量 200人民币
    private static final String PUNISH = "2000";


    /**
     * 查询退出工会审核
     *
     * @param id 退出工会审核主键
     * @return 退出工会审核
     */
    @Override
    public BroadcastGuildExit selectBroadcastGuildExitById(Long id) {
        return this.baseMapper.selectBroadcastGuildExitById(id);
    }

    /**
     * 查询退出工会审核列表
     *
     * @param broadcastGuildExit 退出工会审核
     * @return 退出工会审核
     */
    @Override
    public TableDataInfo selectBroadcastGuildExitList(BroadcastGuildExit broadcastGuildExit) {
        PageUtils.startPage();
        //判断是否是超级管理员
        if (!SecurityUtils.isAdmin(SecurityUtils.getUserId())) {
            //不是则加入公会id
            broadcastGuildExit.setGuildId(SecurityUtils.getLoginUser().getUser().getGuildId());
        }

        List<BroadcastGuildExit> broadcastGuildExits;
        //查询强制退出用户
        if ("2".equals(broadcastGuildExit.getStatus())) {
            Long guildId = broadcastGuildExit.getGuildId();
            //查询强制退出工会数据
            List<BroadcastGuildPunishExit> list = broadcastGuildPunishExitService.list(new LambdaQueryWrapper<BroadcastGuildPunishExit>()
                    .eq(ObjectUtil.isNotEmpty(guildId), BroadcastGuildPunishExit::getGuildId, guildId));

            //转换对象
            broadcastGuildExits = list.stream().map(f -> {
                BroadcastGuildExit exit = new BroadcastGuildExit();
                exit.setId(f.getId());
                exit.setGuildId(f.getGuildId());
                exit.setUserId(f.getUserId());
                exit.setCreateTime(f.getCreateTime());
                return exit;
            }).collect(Collectors.toList());
        } else {
            //查询退出工会数据
            broadcastGuildExits = this.baseMapper.selectBroadcastGuildExitList(broadcastGuildExit);
        }

        //构建返回显示对象
        List<BroadcastGuildExitDto> collect = broadcastGuildExits.stream().map(f -> {
            BroadcastGuildExitDto broadcastGuildExitDto = new BroadcastGuildExitDto();
            BeanUtils.copyProperties(f, broadcastGuildExitDto, BroadcastGuildExitDto.class);
            //查询昵称
            SysUserInformation sysUserInformation = sysUserInformationService.getById(f.getUserId());
            broadcastGuildExitDto.setNickName(sysUserInformation.getNickName());
            //查询公会名
            BroadcastGuild broadcastGuild = broadcastGuildService.getById(f.getGuildId());
            broadcastGuildExitDto.setGuildName(broadcastGuild.getGuildName());
            return broadcastGuildExitDto;
        }).collect(Collectors.toList());

        return getDataTable(collect, broadcastGuildExits);
    }

    /**
     * 新增退出工会审核
     *
     * @param broadcastGuildExit 退出工会审核
     * @return 结果
     */
    @Override
    public int insertBroadcastGuildExit(BroadcastGuildExit broadcastGuildExit) {
        broadcastGuildExit.setCreateTime(DateUtils.getNowDate());
        return this.baseMapper.insertBroadcastGuildExit(broadcastGuildExit);
    }

    /**
     * 修改退出工会审核
     *
     * @param broadcastGuildExit 退出工会审核
     * @return 结果
     */
    @Override
    @Transactional
    public int updateBroadcastGuildExit(BroadcastGuildExit broadcastGuildExit) {
        //通过审核操作
        if (UserStatus.DISABLE.getCode().equals(broadcastGuildExit.getStatus())) {
            Long userId = broadcastGuildExit.getUserId();
            feituAppBroadcastGuildServer.exitGuild(userId);
            //用户退出工会，废弃退出工会记录
            this.baseMapper.discard(userId);
        }

        return this.baseMapper.updateBroadcastGuildExit(broadcastGuildExit);
    }

    /**
     * 批量删除退出工会审核
     *
     * @param ids 需要删除的退出工会审核主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastGuildExitByIds(Long[] ids, String status) {
        //检测是否强制退出删除
        if ("2".equals(status)) {
            return broadcastGuildPunishExitService.removeByIds(Arrays.stream(ids).collect(Collectors.toList())) ? 1 : 0;
        }
        return this.baseMapper.deleteBroadcastGuildExitByIds(ids);
    }

    /**
     * 删除退出工会审核信息
     *
     * @param id 退出工会审核主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastGuildExitById(Long id) {
        return this.baseMapper.deleteBroadcastGuildExitById(id);
    }

    /**
     * @param userReason 退出公会原因参数
     * @Date 2024/1/20 18:08
     * @Author Predator
     * @Description 退出工会
     **/
    @Override
    public int exitGuild(String userReason) {
        if (CharSequenceUtil.isBlank(userReason)) {
            throw new BaseException("请填写退出公户理由！");
        }

        Long userId = SecurityUtils.getUserId();

        BroadcastGuildExit broadcastGuildExit = this.baseMapper
                .selectOne(new LambdaQueryWrapper<BroadcastGuildExit>()
                        .eq(BroadcastGuildExit::getUserId, userId)
                        .eq(BroadcastGuildExit::getStatus, UserStatus.OK.getCode())); //只要未审核

        if (ObjectUtil.isNotEmpty(broadcastGuildExit)) {
            throw new BaseException("退出审核中！");
        }

        //在签约主播表中查询工会id
        BroadcastMember broadcastMember = broadcastMemberMapper
                .selectOne(new LambdaQueryWrapper<BroadcastMember>()
                        .eq(BroadcastMember::getUserId, userId));

        if (ObjectUtil.isEmpty(broadcastMember)) {
            throw new BaseException("没有加入公会！");
        }

        broadcastGuildExit = new BroadcastGuildExit();
        broadcastGuildExit.setGuildId(broadcastMember.getGuildId());
        broadcastGuildExit.setUserReason(userReason);
//
//        if (CharSequenceUtil.isNotEmpty(remarks)) {
//            broadcastGuildExit.setRemarks(remarks);
//        }

        broadcastGuildExit.setUserId(userId);
        return this.baseMapper.insert(broadcastGuildExit);
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/2/3 15:00
     * @Author Predator
     * @Description 强制退出工会
     **/
    @Override
    @Transactional
    public boolean forceExit() {
        Long userId = SecurityUtils.getUserId();
        Long guildId = null;
        //查询工会id
        try {
            guildId = broadcastMemberMapper.selectOne(new LambdaQueryWrapper<BroadcastMember>()
                    .eq(BroadcastMember::getUserId, userId)).getGuildId();
        } catch (NullPointerException e) {
            throw new BaseException("未加入公会！");
        }


        //参数校验
        if (ObjectUtil.isEmpty(guildId)) {
            throw new BaseException("参数异常！");
        }
        //防止 违规操作强制退出
        List<BroadcastGuildExit> broadcastGuildExit = this.baseMapper.forceExitRecord(userId, guildId);
        if (ObjectUtil.isEmpty(broadcastGuildExit)) {
            throw new BaseException("非法操作退出工会！");
        }

        //罚款 扣除2000兔币
        int result = orderService.minusDiamond(userId,
                new BigDecimal(PUNISH),
                "punish",
                SnowFlakeUtil.getRandomStr(),
                "罚款",
                DateUtils.dateTime(),
                0L);

        //扣除成功
        if (result > 0) {
            //走退出工会流程
            feituAppBroadcastGuildServer.exitGuild(userId);
            BroadcastGuildPunishExit broadcastGuildPunishExit = new BroadcastGuildPunishExit();
            broadcastGuildPunishExit.setUserId(userId);
            broadcastGuildPunishExit.setGuildId(guildId);

            //用户退出 废弃之前退出公户记录操作
            this.baseMapper.discard(userId);
            return broadcastGuildPunishExitService.save(broadcastGuildPunishExit);
        } else { //余额不足
            throw new BaseException("用户账户罚款金额不足！退出失败！");
        }
    }

    /**
     * @Date 2024/2/6 11:26
     * @Author Predator
     * @Description 查询用户退出工会结果
     **/
    @Override
    public BroadcastGuildExit selectExitGuild() {
        Long userId = SecurityUtils.getUserId();
        //查询工会id
        return this.baseMapper.selectOne(new LambdaQueryWrapper<BroadcastGuildExit>()
                .eq(BroadcastGuildExit::getAppStatus, 0)
                .eq(BroadcastGuildExit::getGuildId,
                        broadcastMemberMapper.selectOne(new LambdaQueryWrapper<BroadcastMember>()
                                .eq(BroadcastMember::getUserId, userId)).getGuildId())
                .eq(BroadcastGuildExit::getUserId, userId)
                .orderByDesc(BroadcastGuildExit::getCreateTime)
                .last("limit 1"));
    }

    @Override
    public List<BroadcastGuildExitDto> selectList(Long guildId) {
        BroadcastGuildExit broadcastGuildExit = new BroadcastGuildExit();
        broadcastGuildExit.setGuildId(guildId);

        List<BroadcastGuildExit> broadcastGuildExits = this.baseMapper.selectBroadcastGuildExitList(broadcastGuildExit);

        //构建返回显示对象
        return broadcastGuildExits.stream().map(f -> {
            BroadcastGuildExitDto broadcastGuildExitDto = new BroadcastGuildExitDto();
            BeanUtils.copyProperties(f, broadcastGuildExitDto, BroadcastGuildExitDto.class);
            //查询昵称
            SysUserInformation sysUserInformation = sysUserInformationService.getById(f.getUserId());
            broadcastGuildExitDto.setNickName(sysUserInformation.getNickName());
            broadcastGuildExitDto.setAvatar(sysUserInformation.getAvatar());

            return broadcastGuildExitDto;
        }).collect(Collectors.toList());
    }

    /**
     * @param id id
     * @param status 1通过  2拒绝
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/1 13:41
     * @Author Predator
     * @Description app用户审核退出工会操作
     **/
    @Override
    public int examineExit(String id, String status) {
        //通过审核操作
        if (UserStatus.DISABLE.getCode().equals(status)) {
            BroadcastGuildExit broadcastGuildExit = this.baseMapper.selectById(id);
            if(ObjectUtil.isEmpty(broadcastGuildExit)){
                throw new BaseException("参数错误！");
            }
            Long userId = broadcastGuildExit.getUserId();
            feituAppBroadcastGuildServer.exitGuild(userId);
            //用户退出工会，废弃退出工会记录
            this.baseMapper.discard(userId);
        }

        BroadcastGuildExit broadcastGuildExit = new BroadcastGuildExit();
        broadcastGuildExit.setId(Long.valueOf(id));
        broadcastGuildExit.setStatus(status);
        return this.baseMapper.updateBroadcastGuildExit(broadcastGuildExit);
    }

    /**
     * @param listVO 源数据
     * @param list   修改给用户展示的数据
     * @return com.feitu.common.core.page.TableDataInfo
     * @Date 2024/2/3 11:55
     * @Author Predator
     * @Description 分页操作
     **/
    protected TableDataInfo getDataTable(List<?> listVO, List<?> list) {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(listVO);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }
}
