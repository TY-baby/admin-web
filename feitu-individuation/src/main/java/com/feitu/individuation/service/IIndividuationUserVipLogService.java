package com.feitu.individuation.service;

import java.util.List;
import com.feitu.individuation.domain.IndividuationUserVipLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * vip购买历史记录Service接口
 * 
 * @author feitu
 * @date 2024-01-10
 */
public interface IIndividuationUserVipLogService extends IService<IndividuationUserVipLog>
{
    /**
     * 查询vip购买历史记录
     * 
     * @param userVipId vip购买历史记录主键
     * @return vip购买历史记录
     */
    public IndividuationUserVipLog selectIndividuationUserVipLogByUserVipId(Long userVipId);

    /**
     * 查询vip购买历史记录列表
     * 
     * @param individuationUserVipLog vip购买历史记录
     * @return vip购买历史记录集合
     */
    public List<IndividuationUserVipLog> selectIndividuationUserVipLogList(IndividuationUserVipLog individuationUserVipLog);

    /**
     * 新增vip购买历史记录
     * 
     * @param individuationUserVipLog vip购买历史记录
     * @return 结果
     */
    public int insertIndividuationUserVipLog(IndividuationUserVipLog individuationUserVipLog);

    /**
     * 修改vip购买历史记录
     * 
     * @param individuationUserVipLog vip购买历史记录
     * @return 结果
     */
    public int updateIndividuationUserVipLog(IndividuationUserVipLog individuationUserVipLog);

    /**
     * 批量删除vip购买历史记录
     * 
     * @param userVipIds 需要删除的vip购买历史记录主键集合
     * @return 结果
     */
    public int deleteIndividuationUserVipLogByUserVipIds(Long[] userVipIds);

    /**
     * 删除vip购买历史记录信息
     * 
     * @param userVipId vip购买历史记录主键
     * @return 结果
     */
    public int deleteIndividuationUserVipLogByUserVipId(Long userVipId);
    /**
     * 添加日志
     */
    public int addLog(Long serVipId);
}
