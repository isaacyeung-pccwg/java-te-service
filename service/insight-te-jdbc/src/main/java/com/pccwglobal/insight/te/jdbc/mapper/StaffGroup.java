package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class StaffGroup implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LoginName")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String loginName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.GroupID")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String groupID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.BudgetFrm")
    @NotNull
    private BigDecimal budgetFrm;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.BudgetTo")
    @NotNull
    private BigDecimal budgetTo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Default_Appr")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer default_Appr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Region")
    @Size(min = 0, max = 500 , message = "length must be between {min} and {max}")
    private String region;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LastUpdatedBy")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LastModifiedOn")
    @NotNull
    private Date lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Pool")
    @NotNull
    private Short pool;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.SignedCo")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer signedCo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.CostType")
    @Size(min = 0, max = 500 , message = "length must be between {min} and {max}")
    private String costType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Pool_RFQB")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer pool_RFQB;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Filter1")
    @NotNull
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String filter1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LoginName")
    public String getLoginName() {
        return loginName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withLoginName(String loginName) {
        this.setLoginName(loginName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LoginName")
    public void setLoginName(String loginName) {
        this.loginName = loginName == null ? null : loginName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.GroupID")
    public String getGroupID() {
        return groupID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withGroupID(String groupID) {
        this.setGroupID(groupID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.GroupID")
    public void setGroupID(String groupID) {
        this.groupID = groupID == null ? null : groupID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.BudgetFrm")
    public BigDecimal getBudgetFrm() {
        return budgetFrm;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withBudgetFrm(BigDecimal budgetFrm) {
        this.setBudgetFrm(budgetFrm);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.BudgetFrm")
    public void setBudgetFrm(BigDecimal budgetFrm) {
        this.budgetFrm = budgetFrm;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.BudgetTo")
    public BigDecimal getBudgetTo() {
        return budgetTo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withBudgetTo(BigDecimal budgetTo) {
        this.setBudgetTo(budgetTo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.BudgetTo")
    public void setBudgetTo(BigDecimal budgetTo) {
        this.budgetTo = budgetTo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Default_Appr")
    public Integer getDefault_Appr() {
        return default_Appr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withDefault_Appr(Integer default_Appr) {
        this.setDefault_Appr(default_Appr);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Default_Appr")
    public void setDefault_Appr(Integer default_Appr) {
        this.default_Appr = default_Appr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Region")
    public String getRegion() {
        return region;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withRegion(String region) {
        this.setRegion(region);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Region")
    public void setRegion(String region) {
        this.region = region == null ? null : region.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LastUpdatedBy")
    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withLastUpdatedBy(String lastUpdatedBy) {
        this.setLastUpdatedBy(lastUpdatedBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LastUpdatedBy")
    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy == null ? null : lastUpdatedBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LastModifiedOn")
    public Date getLastModifiedOn() {
        return lastModifiedOn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withLastModifiedOn(Date lastModifiedOn) {
        this.setLastModifiedOn(lastModifiedOn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.LastModifiedOn")
    public void setLastModifiedOn(Date lastModifiedOn) {
        this.lastModifiedOn = lastModifiedOn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Pool")
    public Short getPool() {
        return pool;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withPool(Short pool) {
        this.setPool(pool);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Pool")
    public void setPool(Short pool) {
        this.pool = pool;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.SignedCo")
    public Integer getSignedCo() {
        return signedCo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withSignedCo(Integer signedCo) {
        this.setSignedCo(signedCo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.SignedCo")
    public void setSignedCo(Integer signedCo) {
        this.signedCo = signedCo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.CostType")
    public String getCostType() {
        return costType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withCostType(String costType) {
        this.setCostType(costType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.CostType")
    public void setCostType(String costType) {
        this.costType = costType == null ? null : costType.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Pool_RFQB")
    public Integer getPool_RFQB() {
        return pool_RFQB;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withPool_RFQB(Integer pool_RFQB) {
        this.setPool_RFQB(pool_RFQB);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Pool_RFQB")
    public void setPool_RFQB(Integer pool_RFQB) {
        this.pool_RFQB = pool_RFQB;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Filter1")
    public String getFilter1() {
        return filter1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    public StaffGroup withFilter1(String filter1) {
        this.setFilter1(filter1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source field: tblStaffGps.Filter1")
    public void setFilter1(String filter1) {
        this.filter1 = filter1 == null ? null : filter1.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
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
        StaffGroup other = (StaffGroup) that;
        return (this.getLoginName() == null ? other.getLoginName() == null : this.getLoginName().equals(other.getLoginName()))
            && (this.getGroupID() == null ? other.getGroupID() == null : this.getGroupID().equals(other.getGroupID()))
            && (this.getBudgetFrm() == null ? other.getBudgetFrm() == null : this.getBudgetFrm().equals(other.getBudgetFrm()))
            && (this.getBudgetTo() == null ? other.getBudgetTo() == null : this.getBudgetTo().equals(other.getBudgetTo()))
            && (this.getDefault_Appr() == null ? other.getDefault_Appr() == null : this.getDefault_Appr().equals(other.getDefault_Appr()))
            && (this.getRegion() == null ? other.getRegion() == null : this.getRegion().equals(other.getRegion()))
            && (this.getLastUpdatedBy() == null ? other.getLastUpdatedBy() == null : this.getLastUpdatedBy().equals(other.getLastUpdatedBy()))
            && (this.getLastModifiedOn() == null ? other.getLastModifiedOn() == null : this.getLastModifiedOn().equals(other.getLastModifiedOn()))
            && (this.getPool() == null ? other.getPool() == null : this.getPool().equals(other.getPool()))
            && (this.getSignedCo() == null ? other.getSignedCo() == null : this.getSignedCo().equals(other.getSignedCo()))
            && (this.getCostType() == null ? other.getCostType() == null : this.getCostType().equals(other.getCostType()))
            && (this.getPool_RFQB() == null ? other.getPool_RFQB() == null : this.getPool_RFQB().equals(other.getPool_RFQB()))
            && (this.getFilter1() == null ? other.getFilter1() == null : this.getFilter1().equals(other.getFilter1()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getLoginName() == null) ? 0 : getLoginName().hashCode());
        result = prime * result + ((getGroupID() == null) ? 0 : getGroupID().hashCode());
        result = prime * result + ((getBudgetFrm() == null) ? 0 : getBudgetFrm().hashCode());
        result = prime * result + ((getBudgetTo() == null) ? 0 : getBudgetTo().hashCode());
        result = prime * result + ((getDefault_Appr() == null) ? 0 : getDefault_Appr().hashCode());
        result = prime * result + ((getRegion() == null) ? 0 : getRegion().hashCode());
        result = prime * result + ((getLastUpdatedBy() == null) ? 0 : getLastUpdatedBy().hashCode());
        result = prime * result + ((getLastModifiedOn() == null) ? 0 : getLastModifiedOn().hashCode());
        result = prime * result + ((getPool() == null) ? 0 : getPool().hashCode());
        result = prime * result + ((getSignedCo() == null) ? 0 : getSignedCo().hashCode());
        result = prime * result + ((getCostType() == null) ? 0 : getCostType().hashCode());
        result = prime * result + ((getPool_RFQB() == null) ? 0 : getPool_RFQB().hashCode());
        result = prime * result + ((getFilter1() == null) ? 0 : getFilter1().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", loginName=").append(loginName);
        sb.append(", groupID=").append(groupID);
        sb.append(", budgetFrm=").append(budgetFrm);
        sb.append(", budgetTo=").append(budgetTo);
        sb.append(", default_Appr=").append(default_Appr);
        sb.append(", region=").append(region);
        sb.append(", lastUpdatedBy=").append(lastUpdatedBy);
        sb.append(", lastModifiedOn=").append(lastModifiedOn);
        sb.append(", pool=").append(pool);
        sb.append(", signedCo=").append(signedCo);
        sb.append(", costType=").append(costType);
        sb.append(", pool_RFQB=").append(pool_RFQB);
        sb.append(", filter1=").append(filter1);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}