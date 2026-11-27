package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class SalesRegionVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @NotNull
  @Size(min = 0, max = 4, message = "length must be between {min} and {max}")
  private String ID;

  @NotNull
  @Size(min = 0, max = 200, message = "length must be between {min} and {max}")
  private String description;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer orderID;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer serviceID;

  public SalesRegionVo withID(String ID) {
    this.setID(ID);
    return this;
  }

  public String getID() {
    return ID;
  }

  public SalesRegionVo withDescription(String description) {
    this.setDescription(description);
    return this;
  }

  public void setID(String ID) {
    this.ID = ID == null ? null : ID.trim();
  }

  public SalesRegionVo withOrderID(Integer orderID) {
    this.setOrderID(orderID);
    return this;
  }

  public SalesRegionVo withServiceID(Integer serviceID) {
    this.setServiceID(serviceID);
    return this;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description == null ? null : description.trim();
  }

  public Integer getOrderID() {
    return orderID;
  }

  public void setOrderID(Integer orderID) {
    this.orderID = orderID;
  }

  public Integer getServiceID() {
    return serviceID;
  }

  public void setServiceID(Integer serviceID) {
    this.serviceID = serviceID;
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
    SalesRegionVo other = (SalesRegionVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getDescription() == null
            ? other.getDescription() == null
            : this.getDescription().equals(other.getDescription()))
        && (this.getOrderID() == null
            ? other.getOrderID() == null
            : this.getOrderID().equals(other.getOrderID()))
        && (this.getServiceID() == null
            ? other.getServiceID() == null
            : this.getServiceID().equals(other.getServiceID()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
    result = prime * result + ((getOrderID() == null) ? 0 : getOrderID().hashCode());
    result = prime * result + ((getServiceID() == null) ? 0 : getServiceID().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", description=").append(description);
    sb.append(", orderID=").append(orderID);
    sb.append(", serviceID=").append(serviceID);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
