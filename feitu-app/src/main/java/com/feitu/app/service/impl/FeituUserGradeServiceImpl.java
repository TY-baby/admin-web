package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituGradeType;
import com.feitu.app.domain.FeituUserGrade;
import com.feitu.app.domain.dto.GradeDto;
import com.feitu.app.mapper.FeituUserGradeMapper;
import com.feitu.app.service.IFeituGradeTypeService;
import com.feitu.app.service.IFeituUserGradeService;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.user.ExperienceUtils;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 用户等级Service业务层处理
 *
 * @author feitu
 * @date 2023-10-28
 */
@Service
public class FeituUserGradeServiceImpl extends ServiceImpl<FeituUserGradeMapper, FeituUserGrade> implements IFeituUserGradeService {

    @Autowired
    private IFeituGradeTypeService iFeituGradeTypeService;

    /**
     * 查询用户等级
     *
     * @param id 用户等级主键
     * @return 用户等级
     */
    @Override
    public FeituUserGrade selectFeituUserGradeById(Long id) {
        return baseMapper.selectFeituUserGradeById(id);
    }

    /**
     * 查询用户等级列表
     *
     * @param feituUserGrade 用户等级
     * @return 用户等级
     */
    @Override
    public List<FeituUserGrade> selectFeituUserGradeList(FeituUserGrade feituUserGrade) {
        return match(baseMapper.selectFeituUserGradeList(feituUserGrade));
    }

    /**
     * 新增用户等级
     *
     * @param feituUserGrade 用户等级
     * @return 结果
     */
    @Override
    public int insertFeituUserGrade(FeituUserGrade feituUserGrade) {
        return baseMapper.insertFeituUserGrade(feituUserGrade);
    }

    /**
     * 修改用户等级
     *
     * @param feituUserGrade 用户等级
     * @return 结果
     */
    @Override
    public int updateFeituUserGrade(FeituUserGrade feituUserGrade) {
        return baseMapper.updateFeituUserGrade(feituUserGrade);
    }

    /**
     * 批量删除用户等级
     *
     * @param ids 需要删除的用户等级主键
     * @return 结果
     */
    @Override
    public int deleteFeituUserGradeByIds(Long[] ids) {
        return baseMapper.deleteFeituUserGradeByIds(ids);
    }

    /**
     * 删除用户等级信息
     *
     * @param id 用户等级主键
     * @return 结果
     */
    @Override
    public int deleteFeituUserGradeById(Long id) {
        return baseMapper.deleteFeituUserGradeById(id);
    }

    /**
     * app端查询自己财富等级
     *
     * @return GradeVo
     */
    @Override
    public GradeDto getWealth() {
        FeituGradeType byId = iFeituGradeTypeService.getById(1);
        return getGrade(byId);
    }

    /**
     * app端查询自己魅力等级
     *
     * @return GradeVo
     */
    @Override
    public GradeDto getCharm() {
        FeituGradeType byId = iFeituGradeTypeService.getById(2);
        return getGrade(byId);
    }


    @Autowired
    SysUserInformationService sysUserInformationService;

    /***
     *	\* @param type 财富魅力
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/12 20:05
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己等级
     **/
    @Override
    public Map<String, String> getGrade(String type) {
        if (StringUtils.isEmpty(type)) {
            throw new BaseException("参数错误！");
        }
//        SysUserInformation sysUserInformation = sysUserInformationService.getById(SecurityUtils.getUserId());
        SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
        //财富等级
        if ("1".equals(type)) {
            return getGradeValue(sysUserInformation.getWealthGrade(),
                    sysUserInformation.getWealthValue());
        }
        //明星等级
        if ("2".equals(type)) {
            //等级
            return getGradeValue(sysUserInformation.getCharmGrade(),
                    sysUserInformation.getCharmValue());
        }

        return new HashMap<>();
    }

    /***
     *	\* @param grade 等级
     *	\* @return java.lang.String
     *  \* @Date 2023/12/13 11:29
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据用户等级，经验，构建最后的hashmap返回值
     **/
    public Map<String, String> getGradeValue(Integer grade, Long currentValue) {
        HashMap<String, String> hashMap = new HashMap<>();
        //添加等级
        hashMap.put("grade", String.valueOf(grade));
        //当前到下一级总经验
        Long nextValue = ExperienceUtils.getValue(grade);
        //当前一级到下一级差的经验
        Long differ = nextValue - currentValue;
        hashMap.put("differValue", String.valueOf(differ));

        //前一级经验 需要的总经验
        Long upperValue = ExperienceUtils.getValue(grade - 1);

        //计算到下一级差的经验百分比 <==> 当前等级到下一级的所需要的经验:(nextValue - upperValue)
        BigDecimal bigDecimal = BigDecimal.valueOf((float) differ / (nextValue - upperValue)).
                setScale(2, RoundingMode.DOWN); //去掉小数部分取整，也就是正数取左边，负数取右边，相当于向原点靠近的方向取整
        hashMap.put("percentage", String.valueOf(bigDecimal));

        return hashMap;
    }


    /***
     *	\* @param list 筛选源数据
     *	\* @return java.util.List<com.feitu.app.domain.FeituUserGrade>
     *  \* @Date 2023/11/20 14:57
     *  \* @Author Predator
     *  \* @Description
     *  \*  对数据进行状态过滤
     **/
    public List<FeituUserGrade> match(List<FeituUserGrade> list) {
        List<Integer> listStatus = iFeituGradeTypeService.listStatus();
        return list.stream().filter(f -> listStatus.contains(f.getType())).
                collect(Collectors.toList());
    }

    /***
     *	\* @param feituGradeType 等级类型
     *	\* @return com.feitu.app.domain.Vo.GradeVo
     *  \* @Date 2023/10/30 14:32
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据等级类型查看用户对应等级
     **/
    public GradeDto getGrade(FeituGradeType feituGradeType) {
        //获取个人等级
        SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
        GradeDto gradeDto = new GradeDto();
        //查询等级奖励
        List<FeituUserGrade> feituUserGrades = baseMapper.selectList(new LambdaQueryWrapper<FeituUserGrade>().
                eq(FeituUserGrade::getType, feituGradeType.getId()));

        //包装对象
        gradeDto.setGrade(sysUserInformation.getWealthGrade());
        gradeDto.setValue(sysUserInformation.getWealthValue());
        gradeDto.setFeituGradeType(feituGradeType);
        gradeDto.setFeituUserGrades(feituUserGrades);
        return gradeDto;
    }
}
