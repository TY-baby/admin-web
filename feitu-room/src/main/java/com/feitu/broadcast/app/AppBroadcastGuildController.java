package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.vo.BroadcastGuildVo;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.broadcast.service.IBroadcastInviteService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.SecurityUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.feitu.common.constant.NumberConstant.*;

/**
 * 公会
 * Controller
 *
 * @author LJ
 * @date 2023-10-12
 */
@RestController
@RequestMapping("/app/guild")
@Slf4j
@Api(tags = "公会")
public class AppBroadcastGuildController extends BaseController {
    @Autowired
    private IBroadcastGuildService broadcastGuildService;
    @Autowired
    private IBroadcastInviteService broadcastInviteService;

    /**
     * @param value description
     * @return com.feitu.common.core.page.TableDataInfo
     * @Date 2024/2/5 18:20
     * @Author Predator
     * @Description app根据公会id和名字查询
     **/
    @GetMapping("/selectAppList")
    @ApiOperation(value = "app查询公会信息", tags = {"获取用户信息copy"}, notes = "注意问题点")
    public TableDataInfo selectAppList(String value) {
        startPage();
        List<BroadcastGuild> list = broadcastGuildService.selectAppList(value);
        return getDataTable(list);
    }

    /**
     * 查询公会列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "查看公会信息", tags = {"获取用户信息copy"}, notes = "注意问题点")
    public TableDataInfo list(BroadcastGuild broadcastGuild) {
        startPage();
        List<BroadcastGuild> list = broadcastGuildService.selectBroadcastGuildList(broadcastGuild);
        return getDataTable(list);
    }

    /**
     * 新增公会
     */
    @Log(title = "添加公会", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated BroadcastGuild broadcastGuild) {
        return success(broadcastGuildService.insertBroadcastGuild(broadcastGuild));
    }


    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 10:30
     * @Author Predator
     * @Description 获取公户信息
     **/
    @GetMapping("/guildInfo")
    @ApiOperation(value = "公会列表")
    public AjaxResult guildInfo(Long guildId) {
        return success(broadcastGuildService.guildInfo(guildId));
    }


    /**
     * @param guildId 工会id
     * @param search 搜索条件（昵称或者id）
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 17:52
     * @Author Predator
     * @Description 查询工会成员
     **/
    @GetMapping("/guildMember")
    public AjaxResult guildMember(Long guildId,String search){
        return success(broadcastGuildService.guildMember(guildId,search));
    }


    /**
     * @param guildId 工会id
     * @param search 搜索条件（昵称或者id）
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 17:52
     * @Author Predator
     * @Description 查询工会房间列表
     **/
    @GetMapping("/guildRoom")
    public AjaxResult guildRoom(Long guildId,String search){
        return success(broadcastGuildService.guildRoom(guildId,search));
    }


    /**
     * @param broadcastGuild 修改工会内容
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/4 11:53
     * @Author Predator
     * @Description 工会修改工会信息
     **/
    @PutMapping("/appUpdate")
    public AjaxResult appUpdate(@RequestBody BroadcastGuild broadcastGuild) {
        return toAjax(broadcastGuildService.appUpdate(broadcastGuild));
    }


    /**
     * @param userId 用户成员id
     * @param type  1设置管理员 0取消管理员
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 11:10
     * @Author Predator
     * @Description 设置工会成员管理
     **/
    @PutMapping("/setManage")
    public AjaxResult setManage(Long userId, String type) {
        return toAjax(broadcastGuildService.setManage(userId, type));
    }


    /**
     * 公会列表
     */
    @GetMapping("/findList")
    @ApiOperation(value = "公会列表")
    public AjaxResult findList(String search) {
        BroadcastGuildVo guildInfo = null;
        Map<String, Object> map = new HashMap<>();
        //map type 1公会申请中 2公会会长  3用户 4用户已加入公会
        //判断是否为公会会长
        BroadcastGuild byUserId = broadcastGuildService.checkbyUserId(SecurityUtils.getUserId());

        //工会申请中   1
        if (byUserId != null && byUserId.getGuildType().equals(ZERO_STRING)) {
            map.put("type", ONE);
            map.put("param", byUserId.getGuildType());
            map.put("list", null);
//            map.put("guildInfo", guildInfo);
            return success(map);
        }

        //工会会长
        if (byUserId != null && byUserId.getGuildType().equals(ONE_STRING)) {
            //公会会长返回申请加入公会的列表
//            List<BroadcastInvite> arr = broadcastInviteService.selectBroadcastInviteList(new BroadcastInvite(byUserId.getGuildId(), THREE_STRING));
            //获取公会信息
//            guildInfo = broadcastGuildService.findGuildInfo(byUserId.getGuildId());
            map = broadcastGuildService.guildInfo(byUserId.getGuildId());

            map.put("type", TWO);
            map.put("param", null);
//            map.put("list", arr);
//            map.put("guildInfo", guildInfo);
            return success(map);
        }

        //非公会会长返回公会列表
        List<BroadcastGuildVo> list = broadcastGuildService.findList(search);
        int checkJoin = 0;
        for (BroadcastGuildVo l : list) {
            //已加入公会就只返回当前公会
            if (l.getCheckJoin() == ONE) {
//                BroadcastGuildVo b = l;
//                list.clear();
//                list.add(b);
                map = broadcastGuildService.guildInfo(l.getGuildId());
                map.put("type", FOUR);
                return success(map);
            }
            if (l.getCheckJoin() == TWO) checkJoin = l.getCheckJoin();
        }

        //3用户
        map.put("type", 3);
        map.put("param", null);
        map.put("list", list);
        map.put("guildInfo", guildInfo);
        map.put("checkJoin", checkJoin);

        return success(map);
    }


}
