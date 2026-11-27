package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class OverseaTravelCompanyApprover implements Serializable {

  private static final long serialVersionUID = 1L;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer autoIncID;

  @NotNull
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String OTApprover;

  @NotNull
  @Size(min = 0, max = 10, message = "length must be between {min} and {max}")
  private String groupID;

  public OverseaTravelCompanyApprover withAutoIncID(Integer autoIncID) {
    this.setAutoIncID(autoIncID);
    return this;
  }

  public Integer getAutoIncID() {
    return autoIncID;
  }

  public OverseaTravelCompanyApprover withOTApprover(String OTApprover) {
    this.setOTApprover(OTApprover);
    return this;
  }

  public void setAutoIncID(Integer autoIncID) {
    this.autoIncID = autoIncID;
  }

  public OverseaTravelCompanyApprover withGroupID(String groupID) {
    this.setGroupID(groupID);
    return this;
  }

  public String getOTApprover() {
    return OTApprover;
  }

  public void setOTApprover(String OTApprover) {
    this.OTApprover = OTApprover == null ? null : OTApprover.trim();
  }

  public String getGroupID() {
    return groupID;
  }

  public void setGroupID(String groupID) {
    this.groupID = groupID == null ? null : groupID.trim();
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
    OverseaTravelCompanyApprover other = (OverseaTravelCompanyApprover) that;
    return (this.getAutoIncID() == null
            ? other.getAutoIncID() == null
            : this.getAutoIncID().equals(other.getAutoIncID()))
        && (this.getOTApprover() == null
            ? other.getOTApprover() == null
            : this.getOTApprover().equals(other.getOTApprover()))
        && (this.getGroupID() == null
            ? other.getGroupID() == null
            : this.getGroupID().equals(other.getGroupID()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getAutoIncID() == null) ? 0 : getAutoIncID().hashCode());
    result = prime * result + ((getOTApprover() == null) ? 0 : getOTApprover().hashCode());
    result = prime * result + ((getGroupID() == null) ? 0 : getGroupID().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", autoIncID=").append(autoIncID);
    sb.append(", OTApprover=").append(OTApprover);
    sb.append(", groupID=").append(groupID);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
