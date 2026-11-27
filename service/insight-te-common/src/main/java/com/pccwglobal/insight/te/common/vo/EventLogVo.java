package com.pccwglobal.insight.te.common.vo;

public class EventLogVo {
  private Integer logId;
  private Integer teId;
  private String docType = "";
  private String description = "";
  private String attachment = "";
  private String logDate = "";
  private String logUser = "";
  private String logUserFirstName = "";
  private String logUserLastName = "";
  private String logUserNickname = "";
  private Boolean hidden;
  private String originalFile = "";
  private String action = "";

  public Integer getLogId() {
    return logId;
  }

  public void setLogId(Integer logId) {
    this.logId = logId;
  }

  public Integer getTeId() {
    return teId;
  }

  public void setTeId(Integer teId) {
    this.teId = teId;
  }

  public String getDocType() {
    return docType;
  }

  public void setDocType(String docType) {
    this.docType = docType;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getAttachment() {
    return attachment;
  }

  public void setAttachment(String attachment) {
    this.attachment = attachment;
  }

  public String getLogDate() {
    return logDate;
  }

  public void setLogDate(String logDate) {
    this.logDate = logDate;
  }

  public String getLogUser() {
    return logUser;
  }

  public void setLogUser(String logUser) {
    this.logUser = logUser;
  }

  public String getLogUserFirstName() {
    return logUserFirstName;
  }

  public void setLogUserFirstName(String logUserFirstName) {
    this.logUserFirstName = logUserFirstName;
  }

  public String getLogUserLastName() {
    return logUserLastName;
  }

  public void setLogUserLastName(String logUserLastName) {
    this.logUserLastName = logUserLastName;
  }

  public String getLogUserNickname() {
    return logUserNickname;
  }

  public void setLogUserNickname(String logUserNickname) {
    this.logUserNickname = logUserNickname;
  }

  public Boolean getHidden() {
    return hidden;
  }

  public void setHidden(Boolean hidden) {
    this.hidden = hidden;
  }

  public String getOriginalFile() {
    return originalFile;
  }

  public void setOriginalFile(String originalFile) {
    this.originalFile = originalFile;
  }

  public String getAction() {
    return action;
  }

  public void setAction(String action) {
    this.action = action;
  }
}
