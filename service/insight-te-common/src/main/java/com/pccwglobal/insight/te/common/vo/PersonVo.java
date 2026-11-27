package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import java.io.Serializable;

@JsonAutoDetect
public class PersonVo implements Serializable {

  private static final long serialVersionUID = 1L;

  private String loginName;

  private String firstName;

  private String lastName;

  private String nickname;

  private String title;

  private String titleText;

  private String officeLocation;

  private String officeLocationText;

  private String department;

  private String departmentText;

  private String company;

  private String companyText;

  private String position;

  public String getLogin() {
    return loginName;
  }

  public void setLogin(String login) {
    this.loginName = login;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getNickname() {
    return nickname;
  }

  public void setNickname(String nickname) {
    this.nickname = nickname;
  }

  public String getLoginName() {
    return loginName;
  }

  public void setLoginName(String loginName) {
    this.loginName = loginName;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getTitleText() {
    return titleText;
  }

  public void setTitleText(String titleText) {
    this.titleText = titleText;
  }

  public String getOfficeLocation() {
    return officeLocation;
  }

  public void setOfficeLocation(String officeLocation) {
    this.officeLocation = officeLocation;
  }

  public String getOfficeLocationText() {
    return officeLocationText;
  }

  public void setOfficeLocationText(String officeLocationText) {
    this.officeLocationText = officeLocationText;
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }

  public String getDepartmentText() {
    return departmentText;
  }

  public void setDepartmentText(String departmentText) {
    this.departmentText = departmentText;
  }

  public String getCompany() {
    return company;
  }

  public void setCompany(String company) {
    this.company = company;
  }

  public String getCompanyText() {
    return companyText;
  }

  public void setCompanyText(String companyText) {
    this.companyText = companyText;
  }

  public String getPosition() {
    return position;
  }

  public void setPosition(String position) {
    this.position = position;
  }
}
