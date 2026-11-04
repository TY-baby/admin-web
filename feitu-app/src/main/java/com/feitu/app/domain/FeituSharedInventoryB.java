package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * 共享清单(关联表)
 * @TableName feitu_shared_inventory_b
 */
@TableName(value ="feitu_shared_inventory_b")
@Data
public class FeituSharedInventoryB implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 关联方名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 服务内容
     */
    @TableField(value = "service_content")
    private String serviceContent;

    /**
     * 服务方式
     */
    @TableField(value = "service_way")
    private String serviceWay;

    /**
     * 共享个人信息字段
     */
    @TableField(value = "shared_info")
    private String sharedInfo;

    /**
     * 关联方安全能力描述
     */
    @TableField(value = "security_descriptor")
    private String securityDescriptor;

    /**
     * 状态 0正常 1停用
     */
    @TableField(value = "status")
    private String status;

    /**
     * 逻辑删除 0正常 1停用
     */
    @TableField(value = "del_flag")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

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
        FeituSharedInventoryB other = (FeituSharedInventoryB) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
            && (this.getServiceContent() == null ? other.getServiceContent() == null : this.getServiceContent().equals(other.getServiceContent()))
            && (this.getServiceWay() == null ? other.getServiceWay() == null : this.getServiceWay().equals(other.getServiceWay()))
            && (this.getSharedInfo() == null ? other.getSharedInfo() == null : this.getSharedInfo().equals(other.getSharedInfo()))
            && (this.getSecurityDescriptor() == null ? other.getSecurityDescriptor() == null : this.getSecurityDescriptor().equals(other.getSecurityDescriptor()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getDelFlag() == null ? other.getDelFlag() == null : this.getDelFlag().equals(other.getDelFlag()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getServiceContent() == null) ? 0 : getServiceContent().hashCode());
        result = prime * result + ((getServiceWay() == null) ? 0 : getServiceWay().hashCode());
        result = prime * result + ((getSharedInfo() == null) ? 0 : getSharedInfo().hashCode());
        result = prime * result + ((getSecurityDescriptor() == null) ? 0 : getSecurityDescriptor().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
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
        sb.append(", name=").append(name);
        sb.append(", serviceContent=").append(serviceContent);
        sb.append(", serviceWay=").append(serviceWay);
        sb.append(", sharedInfo=").append(sharedInfo);
        sb.append(", securityDescriptor=").append(securityDescriptor);
        sb.append(", status=").append(status);
        sb.append(", delFlag=").append(delFlag);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}