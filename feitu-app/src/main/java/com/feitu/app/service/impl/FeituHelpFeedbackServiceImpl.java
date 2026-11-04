package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituHelpFeedback;
import com.feitu.app.domain.dto.FeituHelpFeedbackDto;
import com.feitu.app.mapper.FeituHelpFeedbackMapper;
import com.feitu.app.service.FeituHelpFeedbackService;
import com.feitu.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author 淼宇
 * @description 针对表【feitu_help_feedback(帮助与反馈列表 表)】的数据库操作Service实现
 * @createDate 2023-12-18 14:06:31
 */
@Service
public class FeituHelpFeedbackServiceImpl extends ServiceImpl<FeituHelpFeedbackMapper, FeituHelpFeedback>
        implements FeituHelpFeedbackService {

    /***
     *	\* @param type 帮助与反馈的type(可以为null)
     *	\* @return java.util.List<com.feitu.app.domain.dto.FeituHelpFeedbackDto>
     *  \* @Date 2023/12/18 14:36
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据type获取帮助反馈列表
     **/
    @Override
    public Map<String, List<FeituHelpFeedbackDto>> getHelpFeedback(String type) {
        Map<String, List<FeituHelpFeedbackDto>> result = new HashMap<>();

        if (StringUtils.isEmpty(type)) {
            //无参数获取
            result.put("data", baseMapper.selectList(new LambdaQueryWrapper<FeituHelpFeedback>().
                            apply("id_type = parent_type")).stream().
                    map(f -> {
                        //创建对象
                        FeituHelpFeedbackDto feituHelpFeedbackDto = new FeituHelpFeedbackDto();
                        //拷贝
                        BeanUtils.copyProperties(f, feituHelpFeedbackDto, FeituHelpFeedbackDto.class);
                        return feituHelpFeedbackDto;
                    }).collect(Collectors.toList()));

            //获取热门
            result.put("popular", baseMapper.selectList(new LambdaQueryWrapper<FeituHelpFeedback>().
                            eq(FeituHelpFeedback::getParentType, "4").apply("id_type != parent_type")).stream().
                    map(f -> {
                        //创建对象
                        FeituHelpFeedbackDto feituHelpFeedbackDto = new FeituHelpFeedbackDto();
                        //拷贝
                        BeanUtils.copyProperties(f, feituHelpFeedbackDto, FeituHelpFeedbackDto.class);
                        return feituHelpFeedbackDto;
                    }).collect(Collectors.toList()));

        } else {
            //有参数获取
            result.put("popular", baseMapper.selectList(new LambdaQueryWrapper<FeituHelpFeedback>().
                            eq(FeituHelpFeedback::getParentType, type).apply("id_type != parent_type")).
                    stream().map(f -> {
                        //创建对象
                        FeituHelpFeedbackDto feituHelpFeedbackDto = new FeituHelpFeedbackDto();
                        //拷贝
                        BeanUtils.copyProperties(f, feituHelpFeedbackDto, FeituHelpFeedbackDto.class);
                        return feituHelpFeedbackDto;
                    }).collect(Collectors.toList()));
        }

        return result;
    }
}




