package com.feitu.broadcast.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import javax.validation.constraints.NotEmpty;
import java.util.Date;


/**
 * 公会
 * 对象 broadcast_guild
 *
 * @author LJ
 * @date 2023-10-12
 */
@Data
public class BroadcastGuildVo {
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long guildId;

    /**
     * 家族头像
     */
    @Excel(name = "家族头像")
    private String guildHead;

    /**
     * 家族名称
     */
    @Excel(name = "家族名称")
    private String guildName;

    /**
     * 家族简介
     */
    @Excel(name = "家族简介")
    private String guildBlurb;

    /**
     * 家族公告
     */
    @Excel(name = "家族公告")
    private String guildNotice;

    /**
     * 营业执照
     */
    @Excel(name = "营业执照")
    private String guildLicense;

    /**
     * 法人身份证正面
     */
    @Excel(name = "法人身份证正面")
    private String legalCardFront;

    /**
     * 法人身份证反面
     */
    @Excel(name = "法人身份证反面")
    private String legalCardBack;
 

    /** 企业法人姓名 */
    @Excel(name = "企业法人姓名")
    private String legalName;

    /** 法人邮箱 */
    @Excel(name = "企业法人姓名")
    private String legalEmail;

    /** 法人手机号 */
    @Excel(name = "法人手机号")
    private String legalPhone;

    /** 法人微信 */
    @Excel(name = "法人微信")
    private String legalWechat;

    /** 企业法人身份证号 */
    @Excel(name = "企业法人身份证号")
    private String legalCard;

    /** 公司名称 */
    @Excel(name = "公司名称")
    private String companyName;

    /** 公司地址 */
    @Excel(name = "公司地址")
    private String companyAddress;

    /** 统一社会信用代码 */
    @Excel(name = "统一社会信用代码")
    private String guildUscc;

    /** 代理人Id（用户id） */
    @Excel(name = "法人身份证正面")
    private Long userId;

    /** 代理人姓名（公会会长） */
    @Excel(name = "代理人姓名")
    private String agentName;

    /** 代理人手机号 */
    @Excel(name = "代理人手机号")
    private String agentPhone;

    /** 代理人邮箱 */
    @ApiModelProperty( "代理人邮箱")
    @NotEmpty(message = "代理人邮箱不能为空")
    private String agentEmail;

    /**代理人微信*/
    @ApiModelProperty( "代理人微信")
    @NotEmpty(message = "代理人微信不能为空")
    private String agentWechat;


    /** 代理人身份证号 */
    @Excel(name = "代理人身份证号")
    private String agentCard;

    /** 公司账户名 */
    @Excel(name = "公司账户名")
    private String companyAccount;

    /** 公司开户银行 */
    @Excel(name = "公司开户银行")
    private String companyBank;

    /** 公司开户账号 */
    @Excel(name = "公司开户账号")
    private String companyNumber;

    /** 结算税点 （暂不使用）*/
//    @Excel(name = "结算税点")
//    @NotEmpty(message = "请选择结算税点")
//    private BigDecimal taxPoint;



    /** 开户许可证 */
    @Excel(name = "开户许可证")
    private String accountPermit;

    /** 营业性演出许可证 */
    @Excel(name = "营业性演出许可证")
    private String performancePermit;

//    /**
//     * 法人手持身份证正面
//     */
//    @Excel(name = "法人手持身份证正面")
//    private String legalHandCardFront;
//
//    /**
//     * 法人手持身份证反面
//     */
//    @Excel(name = "法人手持身份证反面")
//    private String legalHandCardBack;
//
//    /**
//     * 公会会长身份证正面
//     */
//    @Excel(name = "公会会长身份证正面")
//    private String guildCardFront;
//
//    /**
//     * 公会会长身份证反面
//     */
//    @Excel(name = "公会会长身份证反面")
//    private String guildCardBack;
//
//    /**
//     * 公会会长手持身份证正面
//     */
//    @Excel(name = "公会会长手持身份证正面")
//    private String guildHandCardFront;
//
//    /**
//     * 公会会长手持身份证反面
//     */
//    @Excel(name = "公会会长手持身份证反面")
//    private String guildHandCardBack;

    /**
     * 审核状态
     */
    @Excel(name = "审核状态")
    @TableField
    private String guildType;

    /** 审核备注 */
    @Excel(name = "审核备注")
    private String guildNotes;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;
    /**
     * 创建人
     */
    @Excel(name = "创建人")
    private Long createBy;
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间")
    private Date updateTime;
    /**
     * 修改人
     */
    @Excel(name = "修改人")
    private Long updateBy;
    /**
     * 注销状态
     */
    @Excel(name = "注销状态")
    @TableLogic
    private Boolean delFlag;

    /** 提现方式 0-自主结算 ：1-统一结算*/
    private String guildMode;

    /** 成员数*/
    private int members;
    /** 验证情况（1.已加入公会2.已申请公会0.未加入）*/
    private int checkJoin;
}
