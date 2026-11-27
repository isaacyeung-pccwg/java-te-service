package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import java.io.Serializable;

@JsonAutoDetect
public class SalesHeadVo implements Serializable {

  private static final long serialVersionUID = 1L;

  private String login;

  private String firstname;

  private String lastname;

  public String getLogin() {
    return login;
  }

  public void setLogin(String login) {
    this.login = login;
  }

  public String getFirstname() {
    return firstname;
  }

  public void setFirstname(String firstname) {
    this.firstname = firstname;
  }

  public String getLastname() {
    return lastname;
  }

  public void setLastname(String lastname) {
    this.lastname = lastname;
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
    SalesHeadVo other = (SalesHeadVo) that;
    return (this.getLogin() == null
            ? other.getLogin() == null
            : this.getLogin().equals(other.getLogin()))
        && (this.getFirstname() == null
            ? other.getFirstname() == null
            : this.getFirstname().equals(other.getFirstname()))
        && (this.getLastname() == null
            ? other.getLastname() == null
            : this.getLastname().equals(other.getLastname()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getLogin() == null) ? 0 : getLogin().hashCode());
    result = prime * result + ((getFirstname() == null) ? 0 : getFirstname().hashCode());
    result = prime * result + ((getLastname() == null) ? 0 : getLastname().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", login=").append(login);
    sb.append(", firstname=").append(firstname);
    sb.append(", lastname=").append(lastname);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
