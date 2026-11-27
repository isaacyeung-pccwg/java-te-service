package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class TitleVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String ID;

  @NotNull
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String titleName;

  public TitleVo withID(String ID) {
    this.setID(ID);
    return this;
  }

  public String getID() {
    return ID;
  }

  public TitleVo withTitleName(String titleName) {
    this.setTitleName(titleName);
    return this;
  }

  public void setID(String ID) {
    this.ID = ID == null ? null : ID.trim();
  }

  public String getTitleName() {
    return titleName;
  }

  public void setTitleName(String titleName) {
    this.titleName = titleName == null ? null : titleName.trim();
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
    TitleVo other = (TitleVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getTitleName() == null
            ? other.getTitleName() == null
            : this.getTitleName().equals(other.getTitleName()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getTitleName() == null) ? 0 : getTitleName().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", titleName=").append(titleName);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
