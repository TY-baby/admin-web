package com.feitu.individuation.service;

import java.util.List;

import com.feitu.common.core.domain.AjaxResult;
import com.feitu.individuation.domain.IndividuationBrowseLog;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 浏览痕迹记录Service接口
 * 
 * @author feitu
 * @date 2024-01-08
 */
public interface IIndividuationBrowseLogService extends IService<IndividuationBrowseLog>
{
    /**
     * 查询浏览痕迹记录
     * 
     * @param browseId 浏览痕迹记录主键
     * @return 浏览痕迹记录
     */
    public IndividuationBrowseLog selectIndividuationBrowseLogByBrowseId(Long browseId);

    /**
     * 查询浏览痕迹记录列表
     * 
     * @param individuationBrowseLog 浏览痕迹记录
     * @return 浏览痕迹记录集合
     */
    public List<IndividuationBrowseLog> selectIndividuationBrowseLogList(IndividuationBrowseLog individuationBrowseLog);

    /**
     * 新增浏览痕迹记录
     * 
     * @param individuationBrowseLog 浏览痕迹记录
     * @return 结果
     */
    public int insertIndividuationBrowseLog(IndividuationBrowseLog individuationBrowseLog);

    /**
     * 修改浏览痕迹记录
     * 
     * @param individuationBrowseLog 浏览痕迹记录
     * @return 结果
     */
    public int updateIndividuationBrowseLog(IndividuationBrowseLog individuationBrowseLog);

    /**
     * 批量删除浏览痕迹记录
     * 
     * @param browseIds 需要删除的浏览痕迹记录主键集合
     * @return 结果
     */
    public int deleteIndividuationBrowseLogByBrowseIds(Long[] browseIds);

    /**
     * 删除浏览痕迹记录信息
     * 
     * @param browseId 浏览痕迹记录主键
     * @return 结果
     */
    public int deleteIndividuationBrowseLogByBrowseId(Long browseId);
    /**
     * 查看访问记录(结合user_vip表排除vip且开启无痕浏览的用户)
     */
    public  List<IndividuationBrowseLog>  getActive(Long userId);
    /**
     * 查看访客记录(结合user_vip表排除vip且开启无痕浏览的用户)
     */
    public  List<IndividuationBrowseLog>  getPassive(Long userId);
}
