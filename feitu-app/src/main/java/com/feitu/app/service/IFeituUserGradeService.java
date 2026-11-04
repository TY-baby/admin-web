package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituUserGrade;
import com.feitu.app.domain.dto.GradeDto;

import java.util.List;
import java.util.Map;

/**
 * 用户等级Service接口
 *
 * @author feitu
 * @date 2023-10-28
 */
public interface IFeituUserGradeService extends IService<FeituUserGrade> {
    /**
     * 查询用户等级
     *
     * @param id 用户等级主键
     * @return 用户等级
     */
    FeituUserGrade selectFeituUserGradeById(Long id);

    /**
     * 查询用户等级列表
     *
     * @param feituUserGrade 用户等级
     * @return 用户等级集合
     */
    List<FeituUserGrade> selectFeituUserGradeList(FeituUserGrade feituUserGrade);

    /**
     * 新增用户等级
     *
     * @param feituUserGrade 用户等级
     * @return 结果
     */
    int insertFeituUserGrade(FeituUserGrade feituUserGrade);

    /**
     * 修改用户等级
     *
     * @param feituUserGrade 用户等级
     * @return 结果
     */
    int updateFeituUserGrade(FeituUserGrade feituUserGrade);

    /**
     * 批量删除用户等级
     *
     * @param ids 需要删除的用户等级主键集合
     * @return 结果
     */
    int deleteFeituUserGradeByIds(Long[] ids);

    /**
     * 删除用户等级信息
     *
     * @param id 用户等级主键
     * @return 结果
     */
    int deleteFeituUserGradeById(Long id);

    /**
     * app端查询自己财富等级
     *
     * @return GradeVo
     */
    GradeDto getWealth();

    /**
     * app端查询自己魅力等级
     *
     * @return GradeVo
     */
    GradeDto getCharm();

    /***
     *	\* @param type 财富魅力
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/12 20:05
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己等级
     **/
    Map<String, String> getGrade(String type);
}
