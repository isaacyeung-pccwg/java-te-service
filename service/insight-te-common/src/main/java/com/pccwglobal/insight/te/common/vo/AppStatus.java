package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class AppStatus implements Serializable {

  private static final long serialVersionUID = 1L;

  @Size(min = 0, max = 2, message = "length must be between {min} and {max}")
  private String ID;

  @NotNull
  @Size(min = 0, max = 30, message = "length must be between {min} and {max}")
  private String statusName;

  public AppStatus withID(String ID) {
    this.setID(ID);
    return this;
  }

  public String getID() {
    return ID;
  }

  public AppStatus withStatusName(String statusName) {
    this.setStatusName(statusName);
    return this;
  }

  public void setID(String ID) {
    this.ID = ID == null ? null : ID.trim();
  }

  public String getStatusName() {
    return statusName;
  }

  public void setStatusName(String statusName) {
    this.statusName = statusName == null ? null : statusName.trim();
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
    AppStatus other = (AppStatus) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getStatusName() == null
            ? other.getStatusName() == null
            : this.getStatusName().equals(other.getStatusName()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getStatusName() == null) ? 0 : getStatusName().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", statusName=").append(statusName);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
