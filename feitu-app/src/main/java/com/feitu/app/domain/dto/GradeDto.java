package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.app.domain.FeituGradeType;
import com.feitu.app.domain.FeituUserGrade;
import lombok.Data;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/10/30 14:11
 * \* Description:
 * \ 等级vo
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class GradeDto {
   /**
    * 等级
    */
   private Integer grade;
   /**
    * 经验
    */
   private Long value;
   /**
    * 用户等级奖励
    */
   private List<FeituUserGrade> feituUserGrades;
   /**
    * 类型
    */
   private FeituGradeType feituGradeType;
}
