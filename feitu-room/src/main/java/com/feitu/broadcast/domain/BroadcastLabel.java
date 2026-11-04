package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.feitu.broadcast.domain.base.Domin;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 标签对象 broadcast_label
 * 
 * @author feitu
 * @date 2023-10-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value="标签对象")
public class BroadcastLabel extends Domin
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(hidden = true)
    private Long labelId;

    /** 标签名 */
    @Excel(name = "标签名")
    @ApiModelProperty(value="标签名")
    private String labelName;

    /** 标签类型（0：个播标签 1:厅播标签） */
    @Excel(name = "标签类型")
    @ApiModelProperty(value="标签类型")
    private String labelType;

    /** 标签状态 */
    @Excel(name = "标签状态")
    @ApiModelProperty(value="标签状态")
    private String labelStatus;

    /** 获取用户列表 */
    @TableField(exist = false)
    private List<BroadcastRoomVo> rooms;


    /** 默认值 */
    @TableField(exist = false)
    private Long defaultLabelId;
}
