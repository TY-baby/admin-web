package com.feitu.individuation.app;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.individuation.domain.IndividuationVip;
import com.feitu.individuation.service.IIndividuationVipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * vip管理Controller
 * 
 * @author feitu
 * @date 2024-01-09
 */
@RestController
@RequestMapping("/app/vip")
public class AppIndividuationVipController extends BaseController
{
    @Autowired
    private IIndividuationVipService individuationVipService;

    /**
     * 查询vip管理列表
     */
    @GetMapping("/list")
    public AjaxResult list()
    {
        IndividuationVip individuationVip =new IndividuationVip();
        List<IndividuationVip> list = individuationVipService.selectIndividuationVipList(individuationVip);
        return success(list);
    }


}
