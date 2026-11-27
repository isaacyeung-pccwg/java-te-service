package com.pccwglobal.insight.te.common.vo;

import java.math.BigDecimal;

public class RelatedTravelAndEntertainmentVo {

  private Integer id;
  private Integer masterId;
  private String refNo;
  private BigDecimal balance;
  private String currency;
  private GenericCodeVo status;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getRefNo() {
    return refNo;
  }

  public void setRefNo(String refNo) {
    this.refNo = refNo;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }

  public GenericCodeVo getStatus() {
    return status;
  }

  public void setStatus(GenericCodeVo status) {
    this.status = status;
  }

  public Integer getMasterId() {
    return masterId;
  }

  public void setMasterId(Integer masterId) {
    this.masterId = masterId;
  }
}
