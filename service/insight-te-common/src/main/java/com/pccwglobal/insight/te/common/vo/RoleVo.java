package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class RoleVo implements Serializable {

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  private static final long serialVersionUID = 1L;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.ROLE_ID")
  private Long ROLE_ID;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.CODE")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String CODE;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.NAME")
  @NotNull
  @Size(min = 0, max = 100, message = "length must be between {min} and {max}")
  private String NAME;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.PRECEDENCE")
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer PRECEDENCE;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CUSTOMER_REQ")
  @NotNull
  private Boolean CUSTOMER_REQ;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.SERVICE_REQ")
  @NotNull
  private Boolean SERVICE_REQ;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.STATE")
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String STATE;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CREATED_DT")
  private Date CREATED_DT;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CREATED_BY")
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String CREATED_BY;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.UPDATED_DT")
  private Date UPDATED_DT;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.UPDATED_BY")
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String UPDATED_BY;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withROLE_ID(Long ROLE_ID) {
    this.setROLE_ID(ROLE_ID);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.ROLE_ID")
  public Long getROLE_ID() {
    return ROLE_ID;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withCODE(String CODE) {
    this.setCODE(CODE);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.ROLE_ID")
  public void setROLE_ID(Long ROLE_ID) {
    this.ROLE_ID = ROLE_ID;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withNAME(String NAME) {
    this.setNAME(NAME);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withPRECEDENCE(Integer PRECEDENCE) {
    this.setPRECEDENCE(PRECEDENCE);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.CODE")
  public String getCODE() {
    return CODE;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withCUSTOMER_REQ(Boolean CUSTOMER_REQ) {
    this.setCUSTOMER_REQ(CUSTOMER_REQ);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.CODE")
  public void setCODE(String CODE) {
    this.CODE = CODE == null ? null : CODE.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withSERVICE_REQ(Boolean SERVICE_REQ) {
    this.setSERVICE_REQ(SERVICE_REQ);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withSTATE(String STATE) {
    this.setSTATE(STATE);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.NAME")
  public String getNAME() {
    return NAME;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withCREATED_DT(Date CREATED_DT) {
    this.setCREATED_DT(CREATED_DT);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.849+10:00",
      comments = "Source field: ROLE.NAME")
  public void setNAME(String NAME) {
    this.NAME = NAME == null ? null : NAME.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withCREATED_BY(String CREATED_BY) {
    this.setCREATED_BY(CREATED_BY);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withUPDATED_DT(Date UPDATED_DT) {
    this.setUPDATED_DT(UPDATED_DT);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.PRECEDENCE")
  public Integer getPRECEDENCE() {
    return PRECEDENCE;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public RoleVo withUPDATED_BY(String UPDATED_BY) {
    this.setUPDATED_BY(UPDATED_BY);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.PRECEDENCE")
  public void setPRECEDENCE(Integer PRECEDENCE) {
    this.PRECEDENCE = PRECEDENCE;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CUSTOMER_REQ")
  public Boolean getCUSTOMER_REQ() {
    return CUSTOMER_REQ;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CUSTOMER_REQ")
  public void setCUSTOMER_REQ(Boolean CUSTOMER_REQ) {
    this.CUSTOMER_REQ = CUSTOMER_REQ;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.SERVICE_REQ")
  public Boolean getSERVICE_REQ() {
    return SERVICE_REQ;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.SERVICE_REQ")
  public void setSERVICE_REQ(Boolean SERVICE_REQ) {
    this.SERVICE_REQ = SERVICE_REQ;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.STATE")
  public String getSTATE() {
    return STATE;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.STATE")
  public void setSTATE(String STATE) {
    this.STATE = STATE == null ? null : STATE.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CREATED_DT")
  public Date getCREATED_DT() {
    return CREATED_DT;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CREATED_DT")
  public void setCREATED_DT(Date CREATED_DT) {
    this.CREATED_DT = CREATED_DT;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CREATED_BY")
  public String getCREATED_BY() {
    return CREATED_BY;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.CREATED_BY")
  public void setCREATED_BY(String CREATED_BY) {
    this.CREATED_BY = CREATED_BY == null ? null : CREATED_BY.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.UPDATED_DT")
  public Date getUPDATED_DT() {
    return UPDATED_DT;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.UPDATED_DT")
  public void setUPDATED_DT(Date UPDATED_DT) {
    this.UPDATED_DT = UPDATED_DT;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.UPDATED_BY")
  public String getUPDATED_BY() {
    return UPDATED_BY;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source field: ROLE.UPDATED_BY")
  public void setUPDATED_BY(String UPDATED_BY) {
    this.UPDATED_BY = UPDATED_BY == null ? null : UPDATED_BY.trim();
  }

  @Override
  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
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
    RoleVo other = (RoleVo) that;
    return (this.getROLE_ID() == null
            ? other.getROLE_ID() == null
            : this.getROLE_ID().equals(other.getROLE_ID()))
        && (this.getCODE() == null
            ? other.getCODE() == null
            : this.getCODE().equals(other.getCODE()))
        && (this.getNAME() == null
            ? other.getNAME() == null
            : this.getNAME().equals(other.getNAME()))
        && (this.getPRECEDENCE() == null
            ? other.getPRECEDENCE() == null
            : this.getPRECEDENCE().equals(other.getPRECEDENCE()))
        && (this.getCUSTOMER_REQ() == null
            ? other.getCUSTOMER_REQ() == null
            : this.getCUSTOMER_REQ().equals(other.getCUSTOMER_REQ()))
        && (this.getSERVICE_REQ() == null
            ? other.getSERVICE_REQ() == null
            : this.getSERVICE_REQ().equals(other.getSERVICE_REQ()))
        && (this.getSTATE() == null
            ? other.getSTATE() == null
            : this.getSTATE().equals(other.getSTATE()))
        && (this.getCREATED_DT() == null
            ? other.getCREATED_DT() == null
            : this.getCREATED_DT().equals(other.getCREATED_DT()))
        && (this.getCREATED_BY() == null
            ? other.getCREATED_BY() == null
            : this.getCREATED_BY().equals(other.getCREATED_BY()))
        && (this.getUPDATED_DT() == null
            ? other.getUPDATED_DT() == null
            : this.getUPDATED_DT().equals(other.getUPDATED_DT()))
        && (this.getUPDATED_BY() == null
            ? other.getUPDATED_BY() == null
            : this.getUPDATED_BY().equals(other.getUPDATED_BY()));
  }

  @Override
  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getROLE_ID() == null) ? 0 : getROLE_ID().hashCode());
    result = prime * result + ((getCODE() == null) ? 0 : getCODE().hashCode());
    result = prime * result + ((getNAME() == null) ? 0 : getNAME().hashCode());
    result = prime * result + ((getPRECEDENCE() == null) ? 0 : getPRECEDENCE().hashCode());
    result = prime * result + ((getCUSTOMER_REQ() == null) ? 0 : getCUSTOMER_REQ().hashCode());
    result = prime * result + ((getSERVICE_REQ() == null) ? 0 : getSERVICE_REQ().hashCode());
    result = prime * result + ((getSTATE() == null) ? 0 : getSTATE().hashCode());
    result = prime * result + ((getCREATED_DT() == null) ? 0 : getCREATED_DT().hashCode());
    result = prime * result + ((getCREATED_BY() == null) ? 0 : getCREATED_BY().hashCode());
    result = prime * result + ((getUPDATED_DT() == null) ? 0 : getUPDATED_DT().hashCode());
    result = prime * result + ((getUPDATED_BY() == null) ? 0 : getUPDATED_BY().hashCode());
    return result;
  }

  @Override
  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-12T13:26:05.85+10:00",
      comments = "Source Table: ROLE")
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ROLE_ID=").append(ROLE_ID);
    sb.append(", CODE=").append(CODE);
    sb.append(", NAME=").append(NAME);
    sb.append(", PRECEDENCE=").append(PRECEDENCE);
    sb.append(", CUSTOMER_REQ=").append(CUSTOMER_REQ);
    sb.append(", SERVICE_REQ=").append(SERVICE_REQ);
    sb.append(", STATE=").append(STATE);
    sb.append(", CREATED_DT=").append(CREATED_DT);
    sb.append(", CREATED_BY=").append(CREATED_BY);
    sb.append(", UPDATED_DT=").append(UPDATED_DT);
    sb.append(", UPDATED_BY=").append(UPDATED_BY);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
