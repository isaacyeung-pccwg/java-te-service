package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class CompanyEntity implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoCode")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String coCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoName")
    @NotNull
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String coName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.Active")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer active;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.HvStaff")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer hvStaff;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.ACCode")
    @NotNull
    @Size(min = 0, max = 5 , message = "length must be between {min} and {max}")
    private String ACCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.SignedCo")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer signedCo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoCode")
    public String getCoCode() {
        return coCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public CompanyEntity withCoCode(String coCode) {
        this.setCoCode(coCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoCode")
    public void setCoCode(String coCode) {
        this.coCode = coCode == null ? null : coCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoName")
    public String getCoName() {
        return coName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public CompanyEntity withCoName(String coName) {
        this.setCoName(coName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoName")
    public void setCoName(String coName) {
        this.coName = coName == null ? null : coName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.Active")
    public Integer getActive() {
        return active;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public CompanyEntity withActive(Integer active) {
        this.setActive(active);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.Active")
    public void setActive(Integer active) {
        this.active = active;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.HvStaff")
    public Integer getHvStaff() {
        return hvStaff;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public CompanyEntity withHvStaff(Integer hvStaff) {
        this.setHvStaff(hvStaff);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.HvStaff")
    public void setHvStaff(Integer hvStaff) {
        this.hvStaff = hvStaff;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.ACCode")
    public String getACCode() {
        return ACCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public CompanyEntity withACCode(String ACCode) {
        this.setACCode(ACCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.ACCode")
    public void setACCode(String ACCode) {
        this.ACCode = ACCode == null ? null : ACCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.SignedCo")
    public Integer getSignedCo() {
        return signedCo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public CompanyEntity withSignedCo(Integer signedCo) {
        this.setSignedCo(signedCo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.SignedCo")
    public void setSignedCo(Integer signedCo) {
        this.signedCo = signedCo;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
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
        CompanyEntity other = (CompanyEntity) that;
        return (this.getCoCode() == null ? other.getCoCode() == null : this.getCoCode().equals(other.getCoCode()))
            && (this.getCoName() == null ? other.getCoName() == null : this.getCoName().equals(other.getCoName()))
            && (this.getActive() == null ? other.getActive() == null : this.getActive().equals(other.getActive()))
            && (this.getHvStaff() == null ? other.getHvStaff() == null : this.getHvStaff().equals(other.getHvStaff()))
            && (this.getACCode() == null ? other.getACCode() == null : this.getACCode().equals(other.getACCode()))
            && (this.getSignedCo() == null ? other.getSignedCo() == null : this.getSignedCo().equals(other.getSignedCo()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getCoCode() == null) ? 0 : getCoCode().hashCode());
        result = prime * result + ((getCoName() == null) ? 0 : getCoName().hashCode());
        result = prime * result + ((getActive() == null) ? 0 : getActive().hashCode());
        result = prime * result + ((getHvStaff() == null) ? 0 : getHvStaff().hashCode());
        result = prime * result + ((getACCode() == null) ? 0 : getACCode().hashCode());
        result = prime * result + ((getSignedCo() == null) ? 0 : getSignedCo().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", coCode=").append(coCode);
        sb.append(", coName=").append(coName);
        sb.append(", active=").append(active);
        sb.append(", hvStaff=").append(hvStaff);
        sb.append(", ACCode=").append(ACCode);
        sb.append(", signedCo=").append(signedCo);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}