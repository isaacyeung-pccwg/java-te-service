package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.util.Date;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class EventVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer ID;

  @NotNull
  @Size(min = 0, max = 255, message = "length must be between {min} and {max}")
  private String name;

  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String type;

  @Size(min = 0, max = 10, message = "length must be between {min} and {max}")
  private String status;

  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String countryID;

  @NotNull
  @Size(min = 0, max = 80, message = "length must be between {min} and {max}")
  private String city;

  @Size(min = 0, max = 255, message = "length must be between {min} and {max}")
  private String address;

  @Size(min = 0, max = 255, message = "length must be between {min} and {max}")
  private String shortDesc;

  private Date startDate;
  private Date endDate;
  private Date publishedDate;
  private Date enrollDeadlineDate;

  @Size(min = 0, max = 255, message = "length must be between {min} and {max}")
  private String URL;

  @NotNull private Boolean requireCEOAppr;
  @NotNull private Boolean requireEventAppr;
  private Date SMTApprDeadlineDate;
  @NotNull private Boolean enableEnroll;

  @NotNull
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String createdBy;

  private Date createdDate;

  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String updatedBy;

  private Date updatedDate;

  @Size(min = 0, max = 2147483647, message = "length must be between {min} and {max}")
  private String detailedDesc;

  private String reasonCode;
  private String reasonOther;
  private String justification;

  public String getReasonCode() {
    return reasonCode;
  }

  public void setReasonCode(String reasonCode) {
    this.reasonCode = reasonCode;
  }

  public String getReasonOther() {
    return reasonOther;
  }

  public void setReasonOther(String reasonOther) {
    this.reasonOther = reasonOther;
  }

  public String getJustification() {
    return justification;
  }

  public void setJustification(String justification) {
    this.justification = justification;
  }

  public EventVo withID(Integer ID) {
    this.setID(ID);
    return this;
  }

  public Integer getID() {
    return ID;
  }

  public EventVo withName(String name) {
    this.setName(name);
    return this;
  }

  public void setID(Integer ID) {
    this.ID = ID;
  }

  public EventVo withType(String type) {
    this.setType(type);
    return this;
  }

  public EventVo withStatus(String status) {
    this.setStatus(status);
    return this;
  }

  public String getName() {
    return name;
  }

  public EventVo withCountryID(String countryID) {
    this.setCountryID(countryID);
    return this;
  }

  public void setName(String name) {
    this.name = name == null ? null : name.trim();
  }

  public EventVo withCity(String city) {
    this.setCity(city);
    return this;
  }

  public EventVo withAddress(String address) {
    this.setAddress(address);
    return this;
  }

  public String getType() {
    return type;
  }

  public EventVo withShortDesc(String shortDesc) {
    this.setShortDesc(shortDesc);
    return this;
  }

  public void setType(String type) {
    this.type = type == null ? null : type.trim();
  }

  public EventVo withStartDate(Date startDate) {
    this.setStartDate(startDate);
    return this;
  }

  public EventVo withEndDate(Date endDate) {
    this.setEndDate(endDate);
    return this;
  }

  public String getStatus() {
    return status;
  }

  public EventVo withPublishedDate(Date publishedDate) {
    this.setPublishedDate(publishedDate);
    return this;
  }

  public void setStatus(String status) {
    this.status = status == null ? null : status.trim();
  }

  public EventVo withEnrollDeadlineDate(Date enrollDeadlineDate) {
    this.setEnrollDeadlineDate(enrollDeadlineDate);
    return this;
  }

  public EventVo withURL(String URL) {
    this.setURL(URL);
    return this;
  }

  public String getCountryID() {
    return countryID;
  }

  public EventVo withRequireCEOAppr(Boolean requireCEOAppr) {
    this.setRequireCEOAppr(requireCEOAppr);
    return this;
  }

  public void setCountryID(String countryID) {
    this.countryID = countryID == null ? null : countryID.trim();
  }

  public EventVo withRequireEventAppr(Boolean requireEventAppr) {
    this.setRequireEventAppr(requireEventAppr);
    return this;
  }

  public EventVo withSMTApprDeadlineDate(Date SMTApprDeadlineDate) {
    this.setSMTApprDeadlineDate(SMTApprDeadlineDate);
    return this;
  }

  public String getCity() {
    return city;
  }

  public EventVo withEnableEnroll(Boolean enableEnroll) {
    this.setEnableEnroll(enableEnroll);
    return this;
  }

  public void setCity(String city) {
    this.city = city == null ? null : city.trim();
  }

  public EventVo withCreatedBy(String createdBy) {
    this.setCreatedBy(createdBy);
    return this;
  }

  public EventVo withCreatedDate(Date createdDate) {
    this.setCreatedDate(createdDate);
    return this;
  }

  public String getAddress() {
    return address;
  }

  public EventVo withUpdatedBy(String updatedBy) {
    this.setUpdatedBy(updatedBy);
    return this;
  }

  public void setAddress(String address) {
    this.address = address == null ? null : address.trim();
  }

  public EventVo withUpdatedDate(Date updatedDate) {
    this.setUpdatedDate(updatedDate);
    return this;
  }

  public EventVo withDetailedDesc(String detailedDesc) {
    this.setDetailedDesc(detailedDesc);
    return this;
  }

  public String getShortDesc() {
    return shortDesc;
  }

  public void setShortDesc(String shortDesc) {
    this.shortDesc = shortDesc == null ? null : shortDesc.trim();
  }

  public Date getStartDate() {
    return startDate;
  }

  public void setStartDate(Date startDate) {
    this.startDate = startDate;
  }

  public Date getEndDate() {
    return endDate;
  }

  public void setEndDate(Date endDate) {
    this.endDate = endDate;
  }

  public Date getPublishedDate() {
    return publishedDate;
  }

  public void setPublishedDate(Date publishedDate) {
    this.publishedDate = publishedDate;
  }

  public Date getEnrollDeadlineDate() {
    return enrollDeadlineDate;
  }

  public void setEnrollDeadlineDate(Date enrollDeadlineDate) {
    this.enrollDeadlineDate = enrollDeadlineDate;
  }

  public String getURL() {
    return URL;
  }

  public void setURL(String URL) {
    this.URL = URL == null ? null : URL.trim();
  }

  public Boolean getRequireCEOAppr() {
    return requireCEOAppr;
  }

  public void setRequireCEOAppr(Boolean requireCEOAppr) {
    this.requireCEOAppr = requireCEOAppr;
  }

  public Boolean getRequireEventAppr() {
    return requireEventAppr;
  }

  public void setRequireEventAppr(Boolean requireEventAppr) {
    this.requireEventAppr = requireEventAppr;
  }

  public Date getSMTApprDeadlineDate() {
    return SMTApprDeadlineDate;
  }

  public void setSMTApprDeadlineDate(Date SMTApprDeadlineDate) {
    this.SMTApprDeadlineDate = SMTApprDeadlineDate;
  }

  public Boolean getEnableEnroll() {
    return enableEnroll;
  }

  public void setEnableEnroll(Boolean enableEnroll) {
    this.enableEnroll = enableEnroll;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy == null ? null : createdBy.trim();
  }

  public Date getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(Date createdDate) {
    this.createdDate = createdDate;
  }

  public String getUpdatedBy() {
    return updatedBy;
  }

  public void setUpdatedBy(String updatedBy) {
    this.updatedBy = updatedBy == null ? null : updatedBy.trim();
  }

  public Date getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(Date updatedDate) {
    this.updatedDate = updatedDate;
  }

  public String getDetailedDesc() {
    return detailedDesc;
  }

  public void setDetailedDesc(String detailedDesc) {
    this.detailedDesc = detailedDesc == null ? null : detailedDesc.trim();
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
    EventVo other = (EventVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getName() == null
            ? other.getName() == null
            : this.getName().equals(other.getName()))
        && (this.getType() == null
            ? other.getType() == null
            : this.getType().equals(other.getType()))
        && (this.getStatus() == null
            ? other.getStatus() == null
            : this.getStatus().equals(other.getStatus()))
        && (this.getCountryID() == null
            ? other.getCountryID() == null
            : this.getCountryID().equals(other.getCountryID()))
        && (this.getCity() == null
            ? other.getCity() == null
            : this.getCity().equals(other.getCity()))
        && (this.getAddress() == null
            ? other.getAddress() == null
            : this.getAddress().equals(other.getAddress()))
        && (this.getShortDesc() == null
            ? other.getShortDesc() == null
            : this.getShortDesc().equals(other.getShortDesc()))
        && (this.getStartDate() == null
            ? other.getStartDate() == null
            : this.getStartDate().equals(other.getStartDate()))
        && (this.getEndDate() == null
            ? other.getEndDate() == null
            : this.getEndDate().equals(other.getEndDate()))
        && (this.getPublishedDate() == null
            ? other.getPublishedDate() == null
            : this.getPublishedDate().equals(other.getPublishedDate()))
        && (this.getEnrollDeadlineDate() == null
            ? other.getEnrollDeadlineDate() == null
            : this.getEnrollDeadlineDate().equals(other.getEnrollDeadlineDate()))
        && (this.getURL() == null ? other.getURL() == null : this.getURL().equals(other.getURL()))
        && (this.getRequireCEOAppr() == null
            ? other.getRequireCEOAppr() == null
            : this.getRequireCEOAppr().equals(other.getRequireCEOAppr()))
        && (this.getRequireEventAppr() == null
            ? other.getRequireEventAppr() == null
            : this.getRequireEventAppr().equals(other.getRequireEventAppr()))
        && (this.getSMTApprDeadlineDate() == null
            ? other.getSMTApprDeadlineDate() == null
            : this.getSMTApprDeadlineDate().equals(other.getSMTApprDeadlineDate()))
        && (this.getEnableEnroll() == null
            ? other.getEnableEnroll() == null
            : this.getEnableEnroll().equals(other.getEnableEnroll()))
        && (this.getCreatedBy() == null
            ? other.getCreatedBy() == null
            : this.getCreatedBy().equals(other.getCreatedBy()))
        && (this.getCreatedDate() == null
            ? other.getCreatedDate() == null
            : this.getCreatedDate().equals(other.getCreatedDate()))
        && (this.getUpdatedBy() == null
            ? other.getUpdatedBy() == null
            : this.getUpdatedBy().equals(other.getUpdatedBy()))
        && (this.getUpdatedDate() == null
            ? other.getUpdatedDate() == null
            : this.getUpdatedDate().equals(other.getUpdatedDate()))
        && (this.getDetailedDesc() == null
            ? other.getDetailedDesc() == null
            : this.getDetailedDesc().equals(other.getDetailedDesc()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
    result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
    result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
    result = prime * result + ((getCountryID() == null) ? 0 : getCountryID().hashCode());
    result = prime * result + ((getCity() == null) ? 0 : getCity().hashCode());
    result = prime * result + ((getAddress() == null) ? 0 : getAddress().hashCode());
    result = prime * result + ((getShortDesc() == null) ? 0 : getShortDesc().hashCode());
    result = prime * result + ((getStartDate() == null) ? 0 : getStartDate().hashCode());
    result = prime * result + ((getEndDate() == null) ? 0 : getEndDate().hashCode());
    result = prime * result + ((getPublishedDate() == null) ? 0 : getPublishedDate().hashCode());
    result =
        prime * result
            + ((getEnrollDeadlineDate() == null) ? 0 : getEnrollDeadlineDate().hashCode());
    result = prime * result + ((getURL() == null) ? 0 : getURL().hashCode());
    result = prime * result + ((getRequireCEOAppr() == null) ? 0 : getRequireCEOAppr().hashCode());
    result =
        prime * result + ((getRequireEventAppr() == null) ? 0 : getRequireEventAppr().hashCode());
    result =
        prime * result
            + ((getSMTApprDeadlineDate() == null) ? 0 : getSMTApprDeadlineDate().hashCode());
    result = prime * result + ((getEnableEnroll() == null) ? 0 : getEnableEnroll().hashCode());
    result = prime * result + ((getCreatedBy() == null) ? 0 : getCreatedBy().hashCode());
    result = prime * result + ((getCreatedDate() == null) ? 0 : getCreatedDate().hashCode());
    result = prime * result + ((getUpdatedBy() == null) ? 0 : getUpdatedBy().hashCode());
    result = prime * result + ((getUpdatedDate() == null) ? 0 : getUpdatedDate().hashCode());
    result = prime * result + ((getDetailedDesc() == null) ? 0 : getDetailedDesc().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", name=").append(name);
    sb.append(", type=").append(type);
    sb.append(", status=").append(status);
    sb.append(", countryID=").append(countryID);
    sb.append(", city=").append(city);
    sb.append(", address=").append(address);
    sb.append(", shortDesc=").append(shortDesc);
    sb.append(", startDate=").append(startDate);
    sb.append(", endDate=").append(endDate);
    sb.append(", publishedDate=").append(publishedDate);
    sb.append(", enrollDeadlineDate=").append(enrollDeadlineDate);
    sb.append(", URL=").append(URL);
    sb.append(", requireCEOAppr=").append(requireCEOAppr);
    sb.append(", requireEventAppr=").append(requireEventAppr);
    sb.append(", SMTApprDeadlineDate=").append(SMTApprDeadlineDate);
    sb.append(", enableEnroll=").append(enableEnroll);
    sb.append(", createdBy=").append(createdBy);
    sb.append(", createdDate=").append(createdDate);
    sb.append(", updatedBy=").append(updatedBy);
    sb.append(", updatedDate=").append(updatedDate);
    sb.append(", detailedDesc=").append(detailedDesc);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
