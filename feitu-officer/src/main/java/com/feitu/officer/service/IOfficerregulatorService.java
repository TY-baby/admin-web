package com.feitu.officer.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.utils.jigou.zim.dto.param.queryuseronlinestate.UserInfo;
import com.feitu.officer.domain.OfficerreguLator;
import com.feitu.officer.domain.RatingDTO;

import java.util.List;

/**
 * 客服管理Service接口
 *
 * @author feitu
 * @date 2024-01-02
 */
public interface IOfficerregulatorService extends IService<OfficerreguLator>
{
    /**
     * 查询客服管理
     *
     * @param id 客服管理主键
     * @return 客服管理
     */
    public OfficerreguLator selectOfficerregulatorById(Long id);

    /**
     * 查询客服管理列表
     *
     * @param officerregulator 客服管理
     * @return 客服管理集合
     */
    public List<OfficerreguLator> selectOfficerregulatorList(OfficerreguLator officerregulator);

    /**
     * 新增客服管理
     *
     * @param officerregulator 客服管理
     * @return 结果
     */
    public int insertOfficerregulator(OfficerreguLator officerregulator);

    /**
     * 修改客服管理
     *
     * @param officerregulator 客服管理
     * @return 结果
     */
    public int updateOfficerregulator(OfficerreguLator officerregulator);

    /**
     * 批量删除客服管理
     *
     * @param ids 需要删除的客服管理主键集合
     * @return 结果
     */
    public int deleteOfficerregulatorByIds(Long[] ids);

    /**
     * 删除客服管理信息
     *
     * @param id 客服管理主键
     * @return 结果
     */
    public int deleteOfficerregulatorById(Long id);

    /**
     * 客服注册到ZEGO
     * @param id 客服id
     * @return
     */
    int registOfficer(Long id);

    /**
     * 获取token(没有鉴权)
     * @return
     */
    String getBasetToken();

    /**
     * 获取用户信息(token登录)
     */
    UserInfo getUserInfo();

    /**
     * 获取当前登录用户userId
     * @return
     */
    Long getNowUserId();

    /**
     *
     * 获取所有被激活客服
     * @return
     */
    List<OfficerreguLator> getAllOfficerOne();

    /**
     * 获取所有刚注册的客服
     * @return
     */
    List<SysUser> getOfficersOfNotOnline();

    /**
     * 根据客服回复速率更改评级
     * @return
     */
    int startCounting();

    /**
     * 客服打分
     * @param dto
     * @return
     */
    int startRating(RatingDTO dto);
}
