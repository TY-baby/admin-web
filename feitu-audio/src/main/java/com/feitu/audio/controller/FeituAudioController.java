package com.feitu.audio.controller;

import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.feitu.common.utils.SecurityUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import org.aspectj.weaver.loadtime.Aj;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.audio.domain.FeituAudio;
import com.feitu.audio.service.IFeituAudioService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 录音Controller
 *
 * @author feitu
 * @date 2024-02-21
 */
@RestController
@RequestMapping("/audio/audio")
@Api(tags = {"录音"})
public class FeituAudioController extends BaseController {
    @Autowired
    private IFeituAudioService feituAudioService;

    /**
     * 查询录音列表
     */
    @PreAuthorize("@ss.hasPermi('audio:audio:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituAudio feituAudio) {
        startPage();
        List<FeituAudio> list = feituAudioService.selectFeituAudioList(feituAudio);
        return getDataTable(list);
    }

    /**
     * 导出录音列表
     */
    @PreAuthorize("@ss.hasPermi('audio:audio:export')")
    @Log(title = "录音", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituAudio feituAudio) {
        List<FeituAudio> list = feituAudioService.selectFeituAudioList(feituAudio);
        ExcelUtil<FeituAudio> util = new ExcelUtil<FeituAudio>(FeituAudio.class);
        util.exportExcel(response, list, "录音数据");
    }

    /**
     * 获取录音详细信息
     */
    @PreAuthorize("@ss.hasPermi('audio:audio:query')")
    @GetMapping(value = "/{audioId}")
    public AjaxResult getInfo(@PathVariable("audioId") Long audioId) {
        return success(feituAudioService.selectFeituAudioByAudioId(audioId));
    }

    /**
     * 新增录音
     */
    @PreAuthorize("@ss.hasPermi('audio:audio:add')")
    @Log(title = "录音", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituAudio feituAudio) {
        return toAjax(feituAudioService.insertFeituAudio(feituAudio));
    }

    /**
     * 修改录音
     */
    @PreAuthorize("@ss.hasPermi('audio:audio:edit')")
    @Log(title = "录音", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituAudio feituAudio) {
        return toAjax(feituAudioService.updateFeituAudio(feituAudio));
    }

    /**
     * 删除录音
     */
    @PreAuthorize("@ss.hasPermi('audio:audio:remove')")
    @Log(title = "录音", businessType = BusinessType.DELETE)
    @DeleteMapping("/{audioIds}")
    public AjaxResult remove(@PathVariable Long[] audioIds) {
        return toAjax(feituAudioService.deleteFeituAudioByAudioIds(audioIds));
    }

    @PostMapping("/addAudio")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "audioImg", value = "录音图片", dataType = "String", dataTypeClass = String.class),
            @ApiImplicitParam(name = "audioTitle", value = "录音标题", dataType = "String", dataTypeClass = String.class),
            @ApiImplicitParam(name = "audioKindId", value = "音频标签id", dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "audioDescribe", value = "音频描述", required = true, dataType = "String", dataTypeClass = String.class),
            @ApiImplicitParam(name = "audioTime", value = "音频时长", required = true, dataType = "Integer", dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "audioStatus", value = "音频状态", required = true, dataType = "Integer", dataTypeClass = Integer.class),
    })
    public AjaxResult addAudio(@RequestBody FeituAudio feituAudio) {
        return toAjax(feituAudioService.addAudio(feituAudio));
    }

    @ApiImplicitParam(name = "userId", value = "用户ID", dataType = "Long", dataTypeClass = Long.class)
    @GetMapping("/getAudioList/{userId}")
    public TableDataInfo getAudioList(@PathVariable("userId") Long userId) {
        FeituAudio feituAudio = new FeituAudio();
        feituAudio.setUserId(userId);
        return getDataTable(feituAudioService.getAudioList(feituAudio));
    }

    @Log(title = "录音删除", businessType = BusinessType.UPDATE)
    @PutMapping("/delAudioStatus/{audioId}")
    public AjaxResult delAudioStatus(@PathVariable("audioId") Long audioId) {
        return toAjax(feituAudioService.delAudioStatus(audioId));
    }

    @GetMapping("/audioInfo/{audioId}")
    public AjaxResult audioInfo(@PathVariable("audioId") Long audioId) {
        return success(feituAudioService.selectFeituAudioByAudioId(audioId));
    }

    @GetMapping("/audioSize")
    public AjaxResult audioSize() {
        FeituAudio feituAudio = new FeituAudio();
        feituAudio.setUserId(SecurityUtils.getUserId());
        feituAudio.setAudioStatus(1);
        feituAudio.setIsDelete(1);
        List<FeituAudio> feituAudios = feituAudioService.selectFeituAudioList(feituAudio);
        return success(feituAudios.size());
    }

    @PostMapping("/replaceMelody/{operate}/{audioId}/{userId}")
    public AjaxResult replaceMelody(@PathVariable("operate") Integer operate, @PathVariable("audioId") Long audioId,@PathVariable("userId") Long userId) {
        return success(feituAudioService.replaceMelody(operate, audioId,userId));
    }

}
