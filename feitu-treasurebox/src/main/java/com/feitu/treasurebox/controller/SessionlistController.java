package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.ClearAllMessageDTO;
import com.feitu.treasurebox.domain.RecipientVO;
import com.feitu.treasurebox.domain.SessionListDTO;
import com.feitu.treasurebox.domain.Sessionlist;
import com.feitu.treasurebox.service.ISessionlistService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 会话列表Controller
 *
 * @author feitu
 * @date 2023-12-19
 */
@RestController
@RequestMapping("/sessionlist/sessionlist")
@Api(value = "会话列表")
public class SessionlistController extends BaseController {
    @Autowired
    private ISessionlistService sessionlistService;

    /**
     * 查询会话列表列表
     */
    @PreAuthorize("@ss.hasPermi('sessionlist:sessionlist:list')")
    @GetMapping("/list")
    public TableDataInfo list(Sessionlist sessionlist) {
        startPage();
        List<Sessionlist> list = sessionlistService.selectSessionlistList(sessionlist);
        return getDataTable(list);
    }

    /**
     * 导出会话列表列表
     */
    @PreAuthorize("@ss.hasPermi('sessionlist:sessionlist:export')")
    @Log(title = "会话列表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Sessionlist sessionlist) {
        List<Sessionlist> list = sessionlistService.selectSessionlistList(sessionlist);
        ExcelUtil<Sessionlist> util = new ExcelUtil<Sessionlist>(Sessionlist.class);
        util.exportExcel(response, list, "会话列表数据");
    }

    /**
     * 获取会话列表详细信息
     */
    @PreAuthorize("@ss.hasPermi('sessionlist:sessionlist:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sessionlistService.selectSessionlistById(id));
    }

    /**
     * 新增会话列表
     */
    @PreAuthorize("@ss.hasPermi('sessionlist:sessionlist:add')")
    @Log(title = "会话列表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Sessionlist sessionlist) {
        return toAjax(sessionlistService.insertSessionlist(sessionlist));
    }

    /**
     * 修改会话列表
     */
    @PreAuthorize("@ss.hasPermi('sessionlist:sessionlist:edit')")
    @Log(title = "会话列表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Sessionlist sessionlist) {
        return toAjax(sessionlistService.updateSessionlist(sessionlist));
    }

    /**
     * 删除会话列表
     */
    @PreAuthorize("@ss.hasPermi('sessionlist:sessionlist:remove')")
    @Log(title = "会话列表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sessionlistService.deleteSessionlistByIds(ids));
    }

    /**
     * 全部已读
     */
    @PutMapping("/readAll/{userId}")
    @ApiOperation("全部已读")
    public AjaxResult readAll(@PathVariable("userId") Long userId) {
        return toAjax(sessionlistService.readAll(userId));
    }

    /**
     * 查询当期用户所有会话
     *
     * @param userId 发送人id
     * @return
     */
    @GetMapping("/getAllSessionList/{userId}")
    @ApiOperation(value = "查询当期用户所有会话")
    public AjaxResult getAllSessionList(@PathVariable("userId") Long userId) {
        return success(sessionlistService.getAllSessionList(userId));
    }

    /**
     * 查询当期用户系统消息会话
     *
     * @param userId 发送者id
     * @return 会话框信息
     */
    @GetMapping("/getSysSessionList/{userId}")
    @ApiOperation(value = "查询系统消息")
    public AjaxResult getSysSessionList(@PathVariable("userId") Long userId) {
        return success(sessionlistService.getSysSessionList(userId));
    }

    /**
     * 查询当期用户好友消息会话
     *
     * @param userId 发送者id
     * @return 会话框信息
     */
    @GetMapping("/getFriendSessionList/{userId}")
    @ApiOperation(value = "查询好友消息")
    public AjaxResult getFriendSessionList(@PathVariable("userId") Long userId) {
        return success(sessionlistService.getFriendSessionList(userId));
    }

    /**
     * 查询当期用户陌生人消息会话
     *
     * @param userId 发送者id
     * @return 会话框信息
     */
    @GetMapping("/getStrangerSessionList/{userId}")
    @ApiOperation(value = "查询陌生人消息")
    public AjaxResult getStrangerSessionList(@PathVariable("userId") Long userId) {
        return success(sessionlistService.getStrangerSessionList(userId));
    }

    /**
     * 发送者删除聊天记录
     *
     * @return
     */
    @PostMapping("/deRecipientlUser")
    @ApiOperation(value = "发送者删除聊天记录")
    public AjaxResult deRecipientlUser(@RequestBody RecipientVO conversationId) {
        return success(sessionlistService.deRecipientlUser(conversationId.getConversationId()));
    }

    /**
     * 发送消息保存至会话列表
     *
     * @param dto:conversationId：会话id userId：发送人id
     *                                recipientId：接收人id
     *                                message：消息
     *                                type：类型：0礼物，1图片，2文本
     *                                recipientPortrait：接收人头像
     *                                userPortrait：发送人头像
     * @return
     */
    @PostMapping("/saveInSessionList")
    @ApiOperation(value = "发送消息保存至会话列表")
    public AjaxResult saveInSessionList(@RequestBody SessionListDTO dto) {
        return success(sessionlistService.saveInSessionList(dto));
    }

    /**
     * 清除未读计数器
     *
     * @return
     */
    @PostMapping("/clearUnreadMessageCount")
    @ApiOperation(value = "清除未读计数器")
    public AjaxResult clearUnreadMessageCount(@RequestBody RecipientVO conversationId) {
        return success(sessionlistService.clearUnreadMessageCount(conversationId.getConversationId()));
    }

    /**
     * 删除全部消息
     *
     * @param dto userId:用户id
     * @return
     */
    @PostMapping("/clearAllMessage")
    @ApiOperation(value = "删除全部")
    public AjaxResult clearAllMessage(@RequestBody ClearAllMessageDTO dto) {
        return success(sessionlistService.clearAllMessage(dto.getUserId()));
    }

    /**
     * 根据用户名模糊查询
     *
     * @param nickName
     * @return
     */
    @GetMapping("/getUserByNickName")
    public TableDataInfo getUserByNickName(@RequestParam String nickName) {
        return getDataTable(sessionlistService.getUserByNickName(nickName));
    }

}
