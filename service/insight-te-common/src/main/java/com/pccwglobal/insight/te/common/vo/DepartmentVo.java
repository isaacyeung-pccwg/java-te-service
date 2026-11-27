package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class DepartmentVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String ID;

  @NotNull
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String deptName;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer active;

  public DepartmentVo withID(String ID) {
    this.setID(ID);
    return this;
  }

  public String getID() {
    return ID;
  }

  public DepartmentVo withDeptName(String deptName) {
    this.setDeptName(deptName);
    return this;
  }

  public void setID(String ID) {
    this.ID = ID == null ? null : ID.trim();
  }

  public DepartmentVo withActive(Integer active) {
    this.setActive(active);
    return this;
  }

  public String getDeptName() {
    return deptName;
  }

  public void setDeptName(String deptName) {
    this.deptName = deptName == null ? null : deptName.trim();
  }

  public Integer getActive() {
    return active;
  }

  public void setActive(Integer active) {
    this.active = active;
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
    DepartmentVo other = (DepartmentVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getDeptName() == null
            ? other.getDeptName() == null
            : this.getDeptName().equals(other.getDeptName()))
        && (this.getActive() == null
            ? other.getActive() == null
            : this.getActive().equals(other.getActive()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getDeptName() == null) ? 0 : getDeptName().hashCode());
    result = prime * result + ((getActive() == null) ? 0 : getActive().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", deptName=").append(deptName);
    sb.append(", active=").append(active);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
