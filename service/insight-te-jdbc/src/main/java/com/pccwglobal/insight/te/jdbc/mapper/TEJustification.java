package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class TEJustification implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.TEID")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer TEID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.Type")
    @NotNull
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.CreateBy")
    @NotNull
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String createBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.CreateDate")
    @NotNull
    private Date createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.UpdateBy")
    @NotNull
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String updateBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.UpdateDate")
    @NotNull
    private Date updateDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.Justification")
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String justification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.TEID")
    public Integer getTEID() {
        return TEID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withTEID(Integer TEID) {
        this.setTEID(TEID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.TEID")
    public void setTEID(Integer TEID) {
        this.TEID = TEID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.Type")
    public String getType() {
        return type;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withType(String type) {
        this.setType(type);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.Type")
    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.CreateBy")
    public String getCreateBy() {
        return createBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withCreateBy(String createBy) {
        this.setCreateBy(createBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.CreateBy")
    public void setCreateBy(String createBy) {
        this.createBy = createBy == null ? null : createBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.CreateDate")
    public Date getCreateDate() {
        return createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withCreateDate(Date createDate) {
        this.setCreateDate(createDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.CreateDate")
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.UpdateBy")
    public String getUpdateBy() {
        return updateBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withUpdateBy(String updateBy) {
        this.setUpdateBy(updateBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.UpdateBy")
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy == null ? null : updateBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.UpdateDate")
    public Date getUpdateDate() {
        return updateDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withUpdateDate(Date updateDate) {
        this.setUpdateDate(updateDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.UpdateDate")
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.Justification")
    public String getJustification() {
        return justification;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public TEJustification withJustification(String justification) {
        this.setJustification(justification);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.Justification")
    public void setJustification(String justification) {
        this.justification = justification == null ? null : justification.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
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
        TEJustification other = (TEJustification) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getTEID() == null ? other.getTEID() == null : this.getTEID().equals(other.getTEID()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getCreateBy() == null ? other.getCreateBy() == null : this.getCreateBy().equals(other.getCreateBy()))
            && (this.getCreateDate() == null ? other.getCreateDate() == null : this.getCreateDate().equals(other.getCreateDate()))
            && (this.getUpdateBy() == null ? other.getUpdateBy() == null : this.getUpdateBy().equals(other.getUpdateBy()))
            && (this.getUpdateDate() == null ? other.getUpdateDate() == null : this.getUpdateDate().equals(other.getUpdateDate()))
            && (this.getJustification() == null ? other.getJustification() == null : this.getJustification().equals(other.getJustification()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getTEID() == null) ? 0 : getTEID().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getCreateBy() == null) ? 0 : getCreateBy().hashCode());
        result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
        result = prime * result + ((getUpdateBy() == null) ? 0 : getUpdateBy().hashCode());
        result = prime * result + ((getUpdateDate() == null) ? 0 : getUpdateDate().hashCode());
        result = prime * result + ((getJustification() == null) ? 0 : getJustification().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", TEID=").append(TEID);
        sb.append(", type=").append(type);
        sb.append(", createBy=").append(createBy);
        sb.append(", createDate=").append(createDate);
        sb.append(", updateBy=").append(updateBy);
        sb.append(", updateDate=").append(updateDate);
        sb.append(", justification=").append(justification);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}