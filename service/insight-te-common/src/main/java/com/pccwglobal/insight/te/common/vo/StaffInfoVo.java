package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class StaffInfoVo implements Serializable {

  private static final long serialVersionUID = 1L;
  private String loginName;
  private String staffNameFirst;
  private String staffNameLast;
  private String staffNickname;
  private String staffNameChinese;
  private String manNo;
  private String title;
  private String titleText;
  private Date dateJoined;
  private Date dateQuit;
  private String sex;
  private String nationality;
  private String grade;
  private BigDecimal leaveEntitled;
  private BigDecimal leaveBalance;
  private BigDecimal lastYrBalance;
  private BigDecimal floaterleave;
  private String officeLocation;
  private String officeLocationText;
  private String department;
  private String departmentText;
  private String email;
  private String subRegionID;
  private String isStaff;
  private String company;
  private String companyText;
  private String payCurr;
  private String staffNo;
  private String position;
  private String nonRegular;

  public String getLoginName() {
    return loginName;
  }

  public void setLoginName(String loginName) {
    this.loginName = loginName;
  }

  public String getStaffNameFirst() {
    return staffNameFirst;
  }

  public void setStaffNameFirst(String staffNameFirst) {
    this.staffNameFirst = staffNameFirst;
  }

  public String getStaffNameLast() {
    return staffNameLast;
  }

  public void setStaffNameLast(String staffNameLast) {
    this.staffNameLast = staffNameLast;
  }

  public String getStaffNickname() {
    return staffNickname;
  }

  public void setStaffNickname(String staffNickname) {
    this.staffNickname = staffNickname;
  }

  public String getStaffNameChinese() {
    return staffNameChinese;
  }

  public void setStaffNameChinese(String staffNameChinese) {
    this.staffNameChinese = staffNameChinese;
  }

  public String getManNo() {
    return manNo;
  }

  public void setManNo(String manNo) {
    this.manNo = manNo;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Date getDateJoined() {
    return dateJoined;
  }

  public void setDateJoined(Date dateJoined) {
    this.dateJoined = dateJoined;
  }

  public Date getDateQuit() {
    return dateQuit;
  }

  public void setDateQuit(Date dateQuit) {
    this.dateQuit = dateQuit;
  }

  public String getSex() {
    return sex;
  }

  public void setSex(String sex) {
    this.sex = sex;
  }

  public String getNationality() {
    return nationality;
  }

  public void setNationality(String nationality) {
    this.nationality = nationality;
  }

  public String getGrade() {
    return grade;
  }

  public void setGrade(String grade) {
    this.grade = grade;
  }

  public BigDecimal getLeaveEntitled() {
    return leaveEntitled;
  }

  public void setLeaveEntitled(BigDecimal leaveEntitled) {
    this.leaveEntitled = leaveEntitled;
  }

  public BigDecimal getLeaveBalance() {
    return leaveBalance;
  }

  public void setLeaveBalance(BigDecimal leaveBalance) {
    this.leaveBalance = leaveBalance;
  }

  public BigDecimal getLastYrBalance() {
    return lastYrBalance;
  }

  public void setLastYrBalance(BigDecimal lastYrBalance) {
    this.lastYrBalance = lastYrBalance;
  }

  public BigDecimal getFloaterleave() {
    return floaterleave;
  }

  public void setFloaterleave(BigDecimal floaterleave) {
    this.floaterleave = floaterleave;
  }

  public String getOfficeLocation() {
    return officeLocation;
  }

  public void setOfficeLocation(String officeLocation) {
    this.officeLocation = officeLocation;
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getSubRegionID() {
    return subRegionID;
  }

  public void setSubRegionID(String subRegionID) {
    this.subRegionID = subRegionID;
  }

  public String getIsStaff() {
    return isStaff;
  }

  public void setIsStaff(String isStaff) {
    this.isStaff = isStaff;
  }

  public String getCompany() {
    return company;
  }

  public void setCompany(String company) {
    this.company = company;
  }

  public String getPayCurr() {
    return payCurr;
  }

  public void setPayCurr(String payCurr) {
    this.payCurr = payCurr;
  }

  public String getStaffNo() {
    return staffNo;
  }

  public void setStaffNo(String staffNo) {
    this.staffNo = staffNo;
  }

  public String getPosition() {
    return position;
  }

  public void setPosition(String position) {
    this.position = position;
  }

  public String getNonRegular() {
    return nonRegular;
  }

  public void setNonRegular(String nonRegular) {
    this.nonRegular = nonRegular;
  }

  public String getTitleText() {
    return titleText;
  }

  public void setTitleText(String titleText) {
    this.titleText = titleText;
  }

  public String getOfficeLocationText() {
    return officeLocationText;
  }

  public void setOfficeLocationText(String officeLocationText) {
    this.officeLocationText = officeLocationText;
  }

  public String getDepartmentText() {
    return departmentText;
  }

  public void setDepartmentText(String departmentText) {
    this.departmentText = departmentText;
  }

  public String getCompanyText() {
    return companyText;
  }

  public void setCompanyText(String companyText) {
    this.companyText = companyText;
  }

  public String getFullName() {
    return getStaffNameLast()
        + ", "
        + (getStaffNickname().isEmpty() ? "" : getStaffNickname() + " ")
        + getStaffNameFirst();
  }
}
