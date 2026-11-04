package com.feitu.law.service;

import java.util.List;

import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.domain.LawSpecial;
import com.baomidou.mybatisplus.extension.service.IService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 靓号管理Service接口
 * 
 * @author LJ
 * @date 2023-12-04
 */
public interface ILawSpecialService extends IService<LawSpecial>
{
    /**
     * 查询靓号管理
     *
     * @param specialId 靓号管理主键
     * @return 靓号管理
     */
    public LawSpecial selectBroadcastSpecialBySpecialId(Long specialId);

    /**
     * 查询靓号管理列表
     *
     * @param lawSpecial 靓号管理
     * @return 靓号管理集合
     */
    public List<LawSpecial> selectBroadcastSpecialList(LawSpecial lawSpecial);

    /**
     * 新增靓号管理
     *
     * @param lawSpecial 靓号管理
     * @return 结果
     */
    public int insertBroadcastSpecial(LawSpecial lawSpecial);

    /**
     * 修改靓号管理
     *
     * @param lawSpecial 靓号管理
     * @return 结果
     */
    public int updateBroadcastSpecial(LawSpecial lawSpecial);
    /**
     * 赠送
     *
     * @param lrs 靓号管理
     * @return 结果
     */
    public int giveSpecial(LawRoomSpecial lrs);
    /**
     * 批量删除靓号管理
     *
     * @param specialIds 需要删除的靓号管理主键集合
     * @return 结果
     */
    public int deleteBroadcastSpecialBySpecialIds(List<Long> specialIds);

    /**
     * 删除靓号管理信息
     *
     * @param specialId 靓号管理主键
     * @return 结果
     */
    public int deleteBroadcastSpecialBySpecialId(Long specialId);
    /**
     * 我的靓号
     *
     * @param lawSpecial
     * @return 结果
     */
    public  List<LawSpecial> mySpecial(LawSpecial lawSpecial);

    /**
     * 使用靓号
     *
     * @param lawSpecial
     * @return 结果
     */
    public  int useSpecial(LawSpecial lawSpecial);
    /**
     * 查询靓号管理列表
     */

    public List<LawSpecial> findList(LawSpecial lawSpecial);
    /**
     * 定时清理过期靓号
     */
    public int jobSpecial();

    /**
     * 随机生成靓号
     */
    public List<Long> randomSpecial(String specialType, Integer value);

    /**
     * 获取购买历史记录
     * @param lawSpecial
     * @return
     */
    public  List<LawSpecial> purchaseRecord(LawSpecial lawSpecial);
}
