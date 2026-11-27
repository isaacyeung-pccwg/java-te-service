package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.util.Date;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class JoinEventVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer ID;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer TEID;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer travelPlan;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer eventID;

  @NotNull
  @Size(min = 0, max = 255, message = "length must be between {min} and {max}")
  private String eventName;

  @Size(min = 0, max = 10, message = "length must be between {min} and {max}")
  private String joinReasonCode;

  @NotNull
  @Size(min = 0, max = 40, message = "length must be between {min} and {max}")
  private String createBy;

  private Date createDate;

  @NotNull
  @Size(min = 0, max = 40, message = "length must be between {min} and {max}")
  private String updateBy;

  private Date updateDate;

  @Size(min = 0, max = 65535, message = "length must be between {min} and {max}")
  private String joinReasonText;

  public JoinEventVo withID(Integer ID) {
    this.setID(ID);
    return this;
  }

  public Integer getID() {
    return ID;
  }

  public JoinEventVo withTEID(Integer TEID) {
    this.setTEID(TEID);
    return this;
  }

  public void setID(Integer ID) {
    this.ID = ID;
  }

  public JoinEventVo withTravelPlan(Integer travelPlan) {
    this.setTravelPlan(travelPlan);
    return this;
  }

  public JoinEventVo withEventID(Integer eventID) {
    this.setEventID(eventID);
    return this;
  }

  public Integer getTEID() {
    return TEID;
  }

  public JoinEventVo withEventName(String eventName) {
    this.setEventName(eventName);
    return this;
  }

  public void setTEID(Integer TEID) {
    this.TEID = TEID;
  }

  public JoinEventVo withJoinReasonCode(String joinReasonCode) {
    this.setJoinReasonCode(joinReasonCode);
    return this;
  }

  public JoinEventVo withCreateBy(String createBy) {
    this.setCreateBy(createBy);
    return this;
  }

  public Integer getTravelPlan() {
    return travelPlan;
  }

  public JoinEventVo withCreateDate(Date createDate) {
    this.setCreateDate(createDate);
    return this;
  }

  public void setTravelPlan(Integer travelPlan) {
    this.travelPlan = travelPlan;
  }

  public JoinEventVo withUpdateBy(String updateBy) {
    this.setUpdateBy(updateBy);
    return this;
  }

  public JoinEventVo withUpdateDate(Date updateDate) {
    this.setUpdateDate(updateDate);
    return this;
  }

  public Integer getEventID() {
    return eventID;
  }

  public JoinEventVo withJoinReasonText(String joinReasonText) {
    this.setJoinReasonText(joinReasonText);
    return this;
  }

  public void setEventID(Integer eventID) {
    this.eventID = eventID;
  }

  public String getEventName() {
    return eventName;
  }

  public void setEventName(String eventName) {
    this.eventName = eventName == null ? null : eventName.trim();
  }

  public String getJoinReasonCode() {
    return joinReasonCode;
  }

  public void setJoinReasonCode(String joinReasonCode) {
    this.joinReasonCode = joinReasonCode == null ? null : joinReasonCode.trim();
  }

  public String getCreateBy() {
    return createBy;
  }

  public void setCreateBy(String createBy) {
    this.createBy = createBy == null ? null : createBy.trim();
  }

  public Date getCreateDate() {
    return createDate;
  }

  public void setCreateDate(Date createDate) {
    this.createDate = createDate;
  }

  public String getUpdateBy() {
    return updateBy;
  }

  public void setUpdateBy(String updateBy) {
    this.updateBy = updateBy == null ? null : updateBy.trim();
  }

  public Date getUpdateDate() {
    return updateDate;
  }

  public void setUpdateDate(Date updateDate) {
    this.updateDate = updateDate;
  }

  public String getJoinReasonText() {
    return joinReasonText;
  }

  public void setJoinReasonText(String joinReasonText) {
    this.joinReasonText = joinReasonText == null ? null : joinReasonText.trim();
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
    JoinEventVo other = (JoinEventVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getTEID() == null
            ? other.getTEID() == null
            : this.getTEID().equals(other.getTEID()))
        && (this.getTravelPlan() == null
            ? other.getTravelPlan() == null
            : this.getTravelPlan().equals(other.getTravelPlan()))
        && (this.getEventID() == null
            ? other.getEventID() == null
            : this.getEventID().equals(other.getEventID()))
        && (this.getEventName() == null
            ? other.getEventName() == null
            : this.getEventName().equals(other.getEventName()))
        && (this.getJoinReasonCode() == null
            ? other.getJoinReasonCode() == null
            : this.getJoinReasonCode().equals(other.getJoinReasonCode()))
        && (this.getCreateBy() == null
            ? other.getCreateBy() == null
            : this.getCreateBy().equals(other.getCreateBy()))
        && (this.getCreateDate() == null
            ? other.getCreateDate() == null
            : this.getCreateDate().equals(other.getCreateDate()))
        && (this.getUpdateBy() == null
            ? other.getUpdateBy() == null
            : this.getUpdateBy().equals(other.getUpdateBy()))
        && (this.getUpdateDate() == null
            ? other.getUpdateDate() == null
            : this.getUpdateDate().equals(other.getUpdateDate()))
        && (this.getJoinReasonText() == null
            ? other.getJoinReasonText() == null
            : this.getJoinReasonText().equals(other.getJoinReasonText()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getTEID() == null) ? 0 : getTEID().hashCode());
    result = prime * result + ((getTravelPlan() == null) ? 0 : getTravelPlan().hashCode());
    result = prime * result + ((getEventID() == null) ? 0 : getEventID().hashCode());
    result = prime * result + ((getEventName() == null) ? 0 : getEventName().hashCode());
    result = prime * result + ((getJoinReasonCode() == null) ? 0 : getJoinReasonCode().hashCode());
    result = prime * result + ((getCreateBy() == null) ? 0 : getCreateBy().hashCode());
    result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
    result = prime * result + ((getUpdateBy() == null) ? 0 : getUpdateBy().hashCode());
    result = prime * result + ((getUpdateDate() == null) ? 0 : getUpdateDate().hashCode());
    result = prime * result + ((getJoinReasonText() == null) ? 0 : getJoinReasonText().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", TEID=").append(TEID);
    sb.append(", travelPlan=").append(travelPlan);
    sb.append(", eventID=").append(eventID);
    sb.append(", eventName=").append(eventName);
    sb.append(", joinReasonCode=").append(joinReasonCode);
    sb.append(", createBy=").append(createBy);
    sb.append(", createDate=").append(createDate);
    sb.append(", updateBy=").append(updateBy);
    sb.append(", updateDate=").append(updateDate);
    sb.append(", joinReasonText=").append(joinReasonText);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
