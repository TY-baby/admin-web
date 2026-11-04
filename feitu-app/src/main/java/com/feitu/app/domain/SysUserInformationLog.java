package com.feitu.app.domain;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.feitu.app.app.domain.dto.FeituRealAuthenticationDto;
import com.feitu.app.domain.dto.ModifyMobilePhoneDto;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.ip.IpUtils;
import com.feitu.system.domain.vo.InformationMQ;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户信息修改日志表
 * @TableName sys_user_information_log
 */
@TableName(value ="sys_user_information_log")
@Data
public class SysUserInformationLog implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 密码
     */
    @TableField(value = "password")
    private String password;

    /**
     * 用户昵称
     */
    @TableField(value = "nick_name")
    private String nickName;

    /**
     * 手机号码
     */
    @TableField(value = "phone_number")
    private String phoneNumber;

    /**
     * 头像地址
     */
    @TableField(value = "avatar")
    private String avatar;

    /**
     * 用户性别（0男 1女）
     */
    @TableField(value = "sex")
    private Integer sex;

    /**
     * 用户地址
     */
    @TableField(value = "area")
    private String area;

    /**
     * 生日
     */
    @TableField(value = "birthday_time")
    private Date birthdayTime;

    /**
     * 个人介绍
     */
    @TableField(value = "signature")
    private String signature;

    /**
     * 相册地址
     */
    @TableField(value = "album")
    private String album;

    /**
     * 个人装扮Json
     */
    @TableField(value = "dress_up")
    private String dressUp;

    /**
     * 希望认识标签(6个以“,”分割)
     */
    @TableField(value = "hope_tags")
    private String hopeTags;

    /**
     * 个人标签id字符串(6个以","分割)
     */
    @TableField(value = "personal_tags")
    private String personalTags;

    /**
     * 贵族id
     */
    @TableField(value = "noble_id")
    private String nobleId;

    /**
     * 实名认证id
     */
    @TableField(value = "real_authentication_id")
    private Long realAuthenticationId;

    /**
     * 修改时用户ip
     */
    @TableField(value = "update_ip")
    private String updateIp;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private Date createTime;

    /**
     * 失败原因
     */
    @TableField(value = "reason")
    private String reason;

    /**
     * 逻辑删除
     */
    @TableField(value = "del_flag")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public SysUserInformationLog(){

    }

    /**
     * @param informationMQ 修改个人信息体
     * @Date 2023/12/25 15:25
     * @Author Predator
     * @Description 异步修改个人信息
     **/
    public SysUserInformationLog(InformationMQ informationMQ){
        this.userId = informationMQ.getId();

        this.nickName = informationMQ.getNickName();
        //判断是否是修改相册
        if(ObjectUtil.isNotEmpty(informationMQ.getAlbums())){
            this.album = "<+>"+StringUtils.join(informationMQ.getAlbums(),",");
        }
        this.avatar = informationMQ.getAvatar();
        this.signature  = informationMQ.getSignature();

        this.delFlag = "0";
    }

    /**
     * @param sysUserInformation 修改个人信息体
     * @Date 2023/12/25 15:25
     * @Author Predator
     * @Description 修改个人信息
     **/
    public SysUserInformationLog(SysUserInformation sysUserInformation){
        this.userId = sysUserInformation.getId();
        this.nickName = sysUserInformation.getNickName();
        this.avatar = sysUserInformation.getAvatar();
        this.album = sysUserInformation.getAlbum();
        this.area = sysUserInformation.getArea();
        this.sex = sysUserInformation.getSex();
        this.dressUp = sysUserInformation.getDressUp();
        this.nobleId = sysUserInformation.getNobleId();

        this.signature  = sysUserInformation.getSignature();
        this.birthdayTime = sysUserInformation.getBirthdayTime();
        this.realAuthenticationId = sysUserInformation.getRealAuthenticationId();

        //加入ip
        this.updateIp = SecurityUtils.getLoginUser().getIpaddr();
        this.delFlag = "0";
    }

    /**
     * @param feituRealAuthenticationDto 认证实体
     * @Date 2023/12/25 15:25
     * @Author Predator
     * @Description 修改认证实体
     **/
    public SysUserInformationLog(FeituRealAuthenticationDto feituRealAuthenticationDto){
        this.userId = SecurityUtils.getUserId();
        this.realAuthenticationId = feituRealAuthenticationDto.getId();

        //加入ip
        this.updateIp = SecurityUtils.getLoginUser().getIpaddr();
        this.delFlag = "0";
    }

    /**
     * @param album 认证实体
     * @Date 2023/12/25 15:25
     * @Author Predator
     * @Description 修改认证实体
     **/
    public SysUserInformationLog(String album){
        this.userId = SecurityUtils.getUserId();
        this.album = "<->"+album;

        //加入ip
        this.updateIp = SecurityUtils.getLoginUser().getIpaddr();
        this.delFlag = "0";
    }

    /**
     * @param modifyMobilePhoneDto 修改手机号
     * @Date 2023/12/25 15:25
     * @Author Predator
     * @Description 修改手机号
     **/
    public SysUserInformationLog(ModifyMobilePhoneDto modifyMobilePhoneDto){
        this.userId = SecurityUtils.getUserId();
        this.phoneNumber = modifyMobilePhoneDto.getPhoneNumber();

        //加入ip
        this.updateIp = SecurityUtils.getLoginUser().getIpaddr();
        this.delFlag = "0";
    }

    /**
     * @param sysUserApp 注册信息体
     * @Date 2023/12/25 15:26
     * @Author Predator
     * @Description 注册信息体
     **/
    public SysUserInformationLog(SysUserApp sysUserApp){
        this.userId = sysUserApp.getUserId();
        this.password = sysUserApp.getPassword();
        this.phoneNumber = sysUserApp.getPhonenumber();
        this.nickName = sysUserApp.getSysUserInformation().getNickName();
        this.avatar = sysUserApp.getSysUserInformation().getAvatar();

        this.updateIp = IpUtils.getIpAddr();
        this.delFlag = "0";
    }

    /**
     * @param userId 用户id
     * @param password 明文密码
     * @Date 2024/1/2 18:01
     * @Author Predator
     * @Description 修改密码日志对象转换
     **/
    public void setSysUserApp(String userId ,String password){
        this.userId = Long.valueOf(userId);
        this.password = password;

        this.updateIp = IpUtils.getIpAddr();
        this.delFlag = "0";
    }


    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        SysUserInformationLog other = (SysUserInformationLog) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getUserId() == null ? other.getUserId() == null : this.getUserId().equals(other.getUserId()))
            && (this.getNickName() == null ? other.getNickName() == null : this.getNickName().equals(other.getNickName()))
            && (this.getPhoneNumber() == null ? other.getPhoneNumber() == null : this.getPhoneNumber().equals(other.getPhoneNumber()))
            && (this.getAvatar() == null ? other.getAvatar() == null : this.getAvatar().equals(other.getAvatar()))
            && (this.getSex() == null ? other.getSex() == null : this.getSex().equals(other.getSex()))
            && (this.getArea() == null ? other.getArea() == null : this.getArea().equals(other.getArea()))
            && (this.getBirthdayTime() == null ? other.getBirthdayTime() == null : this.getBirthdayTime().equals(other.getBirthdayTime()))
            && (this.getSignature() == null ? other.getSignature() == null : this.getSignature().equals(other.getSignature()))
            && (this.getAlbum() == null ? other.getAlbum() == null : this.getAlbum().equals(other.getAlbum()))
            && (this.getDressUp() == null ? other.getDressUp() == null : this.getDressUp().equals(other.getDressUp()))
            && (this.getHopeTags() == null ? other.getHopeTags() == null : this.getHopeTags().equals(other.getHopeTags()))
            && (this.getPersonalTags() == null ? other.getPersonalTags() == null : this.getPersonalTags().equals(other.getPersonalTags()))
            && (this.getNobleId() == null ? other.getNobleId() == null : this.getNobleId().equals(other.getNobleId()))
            && (this.getRealAuthenticationId() == null ? other.getRealAuthenticationId() == null : this.getRealAuthenticationId().equals(other.getRealAuthenticationId()))
            && (this.getUpdateIp() == null ? other.getUpdateIp() == null : this.getUpdateIp().equals(other.getUpdateIp()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getReason() == null ? other.getReason() == null : this.getReason().equals(other.getReason()))
            && (this.getDelFlag() == null ? other.getDelFlag() == null : this.getDelFlag().equals(other.getDelFlag()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getUserId() == null) ? 0 : getUserId().hashCode());
        result = prime * result + ((getNickName() == null) ? 0 : getNickName().hashCode());
        result = prime * result + ((getPhoneNumber() == null) ? 0 : getPhoneNumber().hashCode());
        result = prime * result + ((getAvatar() == null) ? 0 : getAvatar().hashCode());
        result = prime * result + ((getSex() == null) ? 0 : getSex().hashCode());
        result = prime * result + ((getArea() == null) ? 0 : getArea().hashCode());
        result = prime * result + ((getBirthdayTime() == null) ? 0 : getBirthdayTime().hashCode());
        result = prime * result + ((getSignature() == null) ? 0 : getSignature().hashCode());
        result = prime * result + ((getAlbum() == null) ? 0 : getAlbum().hashCode());
        result = prime * result + ((getDressUp() == null) ? 0 : getDressUp().hashCode());
        result = prime * result + ((getHopeTags() == null) ? 0 : getHopeTags().hashCode());
        result = prime * result + ((getPersonalTags() == null) ? 0 : getPersonalTags().hashCode());
        result = prime * result + ((getNobleId() == null) ? 0 : getNobleId().hashCode());
        result = prime * result + ((getRealAuthenticationId() == null) ? 0 : getRealAuthenticationId().hashCode());
        result = prime * result + ((getUpdateIp() == null) ? 0 : getUpdateIp().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getReason() == null) ? 0 : getReason().hashCode());
        result = prime * result + ((getDelFlag() == null) ? 0 : getDelFlag().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", userId=").append(userId);
        sb.append(", nickName=").append(nickName);
        sb.append(", phoneNumber=").append(phoneNumber);
        sb.append(", avatar=").append(avatar);
        sb.append(", sex=").append(sex);
        sb.append(", area=").append(area);
        sb.append(", birthdayTime=").append(birthdayTime);
        sb.append(", signature=").append(signature);
        sb.append(", album=").append(album);
        sb.append(", dressUp=").append(dressUp);
        sb.append(", hopeTags=").append(hopeTags);
        sb.append(", personalTags=").append(personalTags);
        sb.append(", nobleId=").append(nobleId);
        sb.append(", realAuthenticationId=").append(realAuthenticationId);
        sb.append(", updateIp=").append(updateIp);
        sb.append(", createTime=").append(createTime);
        sb.append(", reason=").append(reason);
        sb.append(", delFlag=").append(delFlag);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}