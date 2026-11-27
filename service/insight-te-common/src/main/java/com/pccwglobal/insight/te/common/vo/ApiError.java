package com.pccwglobal.insight.te.common.vo;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ApiError {

  private String error;
  private int status;
  private String message;
  private Date timestamp = new Date();
  private Map<String, String> errors = new HashMap<>();

  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error;
  }

  public int getStatus() {
    return status;
  }

  public void setStatus(int status) {
    this.status = status;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public Date getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Date timestamp) {
    this.timestamp = timestamp;
  }

  public Map<String, String> getErrors() {
    return errors;
  }

  public void setErrors(Map<String, String> errors) {
    this.errors = errors;
  }
}
