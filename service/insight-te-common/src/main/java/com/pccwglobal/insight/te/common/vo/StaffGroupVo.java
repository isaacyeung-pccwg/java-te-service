package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class StaffGroupVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @NotNull
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String loginName;

  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String groupID;

  @NotNull private BigDecimal budgetFrm;
  @NotNull private BigDecimal budgetTo;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer default_Appr;

  @NotNull
  @Size(min = 0, max = 200, message = "length must be between {min} and {max}")
  private String region;

  @NotNull
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String lastUpdatedBy;

  private Date lastModifiedOn;
  @NotNull private Short pool;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer signedCo;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer pool_RFQB;

  @NotNull
  @Size(min = 0, max = 200, message = "length must be between {min} and {max}")
  private String costType;

  @NotNull
  @Size(min = 0, max = 255, message = "length must be between {min} and {max}")
  private String filter1;

  @NotNull
  @Size(min = 0, max = 200, message = "length must be between {min} and {max}")
  private String role;

  public StaffGroupVo withLoginName(String loginName) {
    this.setLoginName(loginName);
    return this;
  }

  public String getLoginName() {
    return loginName;
  }

  public StaffGroupVo withGroupID(String groupID) {
    this.setGroupID(groupID);
    return this;
  }

  public void setLoginName(String loginName) {
    this.loginName = loginName == null ? null : loginName.trim();
  }

  public StaffGroupVo withBudgetFrm(BigDecimal budgetFrm) {
    this.setBudgetFrm(budgetFrm);
    return this;
  }

  public StaffGroupVo withBudgetTo(BigDecimal budgetTo) {
    this.setBudgetTo(budgetTo);
    return this;
  }

  public String getGroupID() {
    return groupID;
  }

  public StaffGroupVo withDefault_Appr(Integer default_Appr) {
    this.setDefault_Appr(default_Appr);
    return this;
  }

  public void setGroupID(String groupID) {
    this.groupID = groupID == null ? null : groupID.trim();
  }

  public StaffGroupVo withRegion(String region) {
    this.setRegion(region);
    return this;
  }

  public StaffGroupVo withLastUpdatedBy(String lastUpdatedBy) {
    this.setLastUpdatedBy(lastUpdatedBy);
    return this;
  }

  public BigDecimal getBudgetFrm() {
    return budgetFrm;
  }

  public StaffGroupVo withLastModifiedOn(Date lastModifiedOn) {
    this.setLastModifiedOn(lastModifiedOn);
    return this;
  }

  public void setBudgetFrm(BigDecimal budgetFrm) {
    this.budgetFrm = budgetFrm;
  }

  public StaffGroupVo withPool(Short pool) {
    this.setPool(pool);
    return this;
  }

  public StaffGroupVo withSignedCo(Integer signedCo) {
    this.setSignedCo(signedCo);
    return this;
  }

  public BigDecimal getBudgetTo() {
    return budgetTo;
  }

  public StaffGroupVo withPool_RFQB(Integer pool_RFQB) {
    this.setPool_RFQB(pool_RFQB);
    return this;
  }

  public void setBudgetTo(BigDecimal budgetTo) {
    this.budgetTo = budgetTo;
  }

  public StaffGroupVo withCostType(String costType) {
    this.setCostType(costType);
    return this;
  }

  public StaffGroupVo withFilter1(String filter1) {
    this.setFilter1(filter1);
    return this;
  }

  public Integer getDefault_Appr() {
    return default_Appr;
  }

  public StaffGroupVo withRole(String role) {
    this.setRole(role);
    return this;
  }

  public void setDefault_Appr(Integer default_Appr) {
    this.default_Appr = default_Appr;
  }

  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region == null ? null : region.trim();
  }

  public String getLastUpdatedBy() {
    return lastUpdatedBy;
  }

  public void setLastUpdatedBy(String lastUpdatedBy) {
    this.lastUpdatedBy = lastUpdatedBy == null ? null : lastUpdatedBy.trim();
  }

  public Date getLastModifiedOn() {
    return lastModifiedOn;
  }

  public void setLastModifiedOn(Date lastModifiedOn) {
    this.lastModifiedOn = lastModifiedOn;
  }

  public Short getPool() {
    return pool;
  }

  public void setPool(Short pool) {
    this.pool = pool;
  }

  public Integer getSignedCo() {
    return signedCo;
  }

  public void setSignedCo(Integer signedCo) {
    this.signedCo = signedCo;
  }

  public Integer getPool_RFQB() {
    return pool_RFQB;
  }

  public void setPool_RFQB(Integer pool_RFQB) {
    this.pool_RFQB = pool_RFQB;
  }

  public String getCostType() {
    return costType;
  }

  public void setCostType(String costType) {
    this.costType = costType == null ? null : costType.trim();
  }

  public String getFilter1() {
    return filter1;
  }

  public void setFilter1(String filter1) {
    this.filter1 = filter1 == null ? null : filter1.trim();
  }

  public String getRole() {
    return role;
  }

  public void setRole(String role) {
    this.role = role == null ? null : role.trim();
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
    StaffGroupVo other = (StaffGroupVo) that;
    return ((this.getLoginName() == null
            ? other.getLoginName() == null
            : this.getLoginName().equals(other.getLoginName()))
        && (this.getGroupID() == null
            ? other.getGroupID() == null
            : this.getGroupID().equals(other.getGroupID()))
        && (this.getBudgetFrm() == null
            ? other.getBudgetFrm() == null
            : this.getBudgetFrm().equals(other.getBudgetFrm()))
        && (this.getBudgetTo() == null
            ? other.getBudgetTo() == null
            : this.getBudgetTo().equals(other.getBudgetTo()))
        && (this.getDefault_Appr() == null
            ? other.getDefault_Appr() == null
            : this.getDefault_Appr().equals(other.getDefault_Appr()))
        && (this.getRegion() == null
            ? other.getRegion() == null
            : this.getRegion().equals(other.getRegion()))
        && (this.getLastUpdatedBy() == null
            ? other.getLastUpdatedBy() == null
            : this.getLastUpdatedBy().equals(other.getLastUpdatedBy()))
        && (this.getLastModifiedOn() == null
            ? other.getLastModifiedOn() == null
            : this.getLastModifiedOn().equals(other.getLastModifiedOn()))
        && (this.getPool() == null
            ? other.getPool() == null
            : this.getPool().equals(other.getPool()))
        && (this.getSignedCo() == null
            ? other.getSignedCo() == null
            : this.getSignedCo().equals(other.getSignedCo()))
        && (this.getPool_RFQB() == null
            ? other.getPool_RFQB() == null
            : this.getPool_RFQB().equals(other.getPool_RFQB()))
        && (this.getCostType() == null
            ? other.getCostType() == null
            : this.getCostType().equals(other.getCostType()))
        && (this.getFilter1() == null
            ? other.getFilter1() == null
            : this.getFilter1().equals(other.getFilter1()))
        && (this.getRole() == null
            ? other.getRole() == null
            : this.getRole().equals(other.getRole())));
  }

  @Override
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
    result = prime * result + ((getPool_RFQB() == null) ? 0 : getPool_RFQB().hashCode());
    result = prime * result + ((getCostType() == null) ? 0 : getCostType().hashCode());
    result = prime * result + ((getFilter1() == null) ? 0 : getFilter1().hashCode());
    result = prime * result + ((getRole() == null) ? 0 : getRole().hashCode());
    return result;
  }

  @Override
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
    sb.append(", pool_RFQB=").append(pool_RFQB);
    sb.append(", costType=").append(costType);
    sb.append(", filter1=").append(filter1);
    sb.append(", role=").append(role);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
