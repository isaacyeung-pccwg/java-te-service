package com.pccwglobal.insight.te.common.vo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class SearchResultRecordVo {

  private int id;
  private String refNo;
  private Date requestDate;
  private StaffInfoVo requester = null;
  private String startDate;
  private List<CountryVo> destinationCountries;
  private BigDecimal balance;
  private String localCurrency;
  private BigDecimal balanceUSD;
  private GenericCodeVo formStatus;

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getRefNo() {
    return refNo;
  }

  public void setRefNo(String refNo) {
    this.refNo = refNo;
  }

  public Date getRequestDate() {
    return requestDate;
  }

  public void setRequestDate(Date requestDate) {
    this.requestDate = requestDate;
  }

  public StaffInfoVo getRequester() {
    return requester;
  }

  public void setRequester(StaffInfoVo requester) {
    this.requester = requester;
  }

  public String getStartDate() {
    return startDate;
  }

  public void setStartDate(String startDate) {
    this.startDate = startDate;
  }

  public List<CountryVo> getDestinationCountries() {
    return destinationCountries;
  }

  public void setDestinationCountries(List<CountryVo> destinationCountries) {
    this.destinationCountries = destinationCountries;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }

  public GenericCodeVo getFormStatus() {
    return formStatus;
  }

  public void setFormStatus(GenericCodeVo formStatus) {
    this.formStatus = formStatus;
  }

  public String getLocalCurrency() {
    return localCurrency;
  }

  public void setLocalCurrency(String localCurrency) {
    this.localCurrency = localCurrency;
  }

  public BigDecimal getBalanceUSD() {
    return balanceUSD;
  }

  public void setBalanceUSD(BigDecimal balanceUSD) {
    this.balanceUSD = balanceUSD;
  }
}
