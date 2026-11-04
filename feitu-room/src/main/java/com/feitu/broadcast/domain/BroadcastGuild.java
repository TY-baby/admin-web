package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.broadcast.domain.base.Domin;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;


/**
 * 公会
对象 broadcast_guild
 *
 * @author LJ
 * @date 2023-10-12
 */
@Data
@ApiModel(value="公会对象",description="公会对象BroadcastGuild")
@JsonInclude
public class BroadcastGuild  extends Domin implements Serializable
{
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.UUID)
    private Long guildId;
    /** 公会头像 */
    @ApiModelProperty( "公会头像")
    private String guildHead;

    /** 公会名称 */
    @ApiModelProperty( "公会名称")
    private String guildName;

    /** 公会简介 */
    @ApiModelProperty( "公会简介")
    private String guildBlurb;

    /** 公会公告 */
    @ApiModelProperty( "公会公告")
    private String guildNotice;

    /** 企业法人姓名 */
    @ApiModelProperty( "企业法人姓名")
    @NotEmpty(message = "企业法人姓名不能为空")
    private String legalName;

    /** 法人邮箱 */
    @ApiModelProperty( "企业法人邮箱")
    @NotEmpty(message = "企业法人邮箱不能为空")
    private String legalEmail;

    /** 法人手机号 */
    @ApiModelProperty( "法人手机号")
    @NotEmpty(message = "法人手机号不能为空")
    private String legalPhone;

    /** 法人微信 */
    @ApiModelProperty( "法人微信")
    @NotEmpty(message = "法人微信不能为空")
    private String legalWechat;

    /** 企业法人身份证号 */
    @ApiModelProperty( "企业法人身份证号")
    @NotEmpty(message = "企业法人身份证号不能为空")
    private String legalCard;

    /** 公司名称 */
    @ApiModelProperty( "公司名称")
    @NotEmpty(message = "公司名称不能为空")
    private String companyName;

    /** 公司地址 */
    @ApiModelProperty( "公司地址")
    @NotEmpty(message = "公司地址不能为空")
    private String companyAddress;

    /** 统一社会信用代码 */
    @ApiModelProperty( "统一社会信用代码")
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String guildUscc;

    /** 代理人Id（用户id） */
    @ApiModelProperty( "法人身份证正面")
    private Long userId;

    /** 代理人姓名（公会会长） */
    @ApiModelProperty( "代理人姓名")
    @NotEmpty(message = "代理人姓名不能为空")
    private String agentName;

    /** 代理人手机号 */
    @ApiModelProperty( "代理人手机号")
    @NotEmpty(message = "代理人手机号不能为空")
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
    @ApiModelProperty( "代理人身份证号")
    @NotEmpty(message = "代理人身份证号不能为空")
    private String agentCard;

    /** 公司账户名 */
    @ApiModelProperty( "公司账户名")
    @NotEmpty(message = "公司账户名不能为空")
    private String companyAccount;

    /** 公司开户银行 */
    @ApiModelProperty( "公司开户银行")
    @NotEmpty(message = "公司开户银行不能为空")
    private String companyBank;

    /** 公司开户账号 */
    @ApiModelProperty( "公司开户账号")
    @NotEmpty(message = "公司开户账号不能为空")
    private String companyNumber;

    /** 结算税点 （暂不使用）*/
//    @ApiModelProperty( "结算税点")
//    @NotEmpty(message = "请选择结算税点")
//    private BigDecimal taxPoint;


    /** 法人身份证正面 */
    @ApiModelProperty( "法人身份证正面")
//    @NotEmpty(message = "请上传法人身份证正面")
    private String legalCardFront;

    /** 法人身份证反面 */
    @ApiModelProperty( "法人身份证反面")
//    @NotEmpty(message = "请上传法人身份证反面")
    private String legalCardBack;

    /** 营业执照 */
    @ApiModelProperty( "营业执照")
//    @NotEmpty(message = "请上传营业执照")
    private String guildLicense;

    /** 开户许可证 */
    @ApiModelProperty( "开户许可证")
//    @NotEmpty(message = "请上传开户许可证")
    private String accountPermit;

    /** 营业性演出许可证 */
    @ApiModelProperty( "营业性演出许可证")
    private String performancePermit;
//暂时不使用的字段
//    /** 法人手持身份证正面 */
//    @ApiModelProperty( "法人手持身份证正面")
//    @NotEmpty(message = "请上传法人手持身份证正面")
//    private String legalHandCardFront;
//
//    /** 法人手持身份证反面 */
//    @ApiModelProperty( "法人手持身份证反面")
//    @NotEmpty(message = "请上传法人手持身份证反面")
//    private String legalHandCardBack;
//
//    /** 公会会长身份证正面 */
//    @ApiModelProperty( "公会会长身份证正面")
//    @NotEmpty(message = "请上传公会会长身份证正面")
//    private String guildCardFront;
//
//    /** 公会会长身份证反面 */
//    @ApiModelProperty( "公会会长身份证反面")
//    @NotEmpty(message = "请上传公会会长身份证反面")
//    private String guildCardBack;
//
//    /** 公会会长手持身份证正面 */
//    @ApiModelProperty( "公会会长手持身份证正面")
//    @NotEmpty(message = "请上传公会会长手持身份证正面")
//    private String guildHandCardFront;
//
//    /** 公会会长手持身份证反面 */
//    @ApiModelProperty( "公会会长手持身份证反面")
//    @NotEmpty(message = "请上传公会会长手持身份证反面")
//    private String guildHandCardBack;
    /** 审核备注 */
    @ApiModelProperty("审核备注")
    private String guildNotes;
    /** 审核状态 （0：审核中 -1：通过-2：未通过-3:注册）*/
    @ApiModelProperty( "审核状态")
    private String guildType;
    /** 提现方式 0-自主结算 ：1-统一结算*/
    @ApiModelProperty( "提现方式")
    @NotEmpty(message = "请选择提现方式")
    private String guildMode;

}
