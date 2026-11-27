package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class ExchangeVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer ID;

  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String currencyFrom;

  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String currencyTo;

  private Date period;
  private BigDecimal rate;

  @NotNull
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String lastUpdatedBy;

  private Date lastModifiedOn;

  public ExchangeVo withID(Integer ID) {
    this.setID(ID);
    return this;
  }

  public Integer getID() {
    return ID;
  }

  public ExchangeVo withCurrencyFrom(String currencyFrom) {
    this.setCurrencyFrom(currencyFrom);
    return this;
  }

  public void setID(Integer ID) {
    this.ID = ID;
  }

  public ExchangeVo withCurrencyTo(String currencyTo) {
    this.setCurrencyTo(currencyTo);
    return this;
  }

  public ExchangeVo withPeriod(Date period) {
    this.setPeriod(period);
    return this;
  }

  public String getCurrencyFrom() {
    return currencyFrom;
  }

  public ExchangeVo withRate(BigDecimal rate) {
    this.setRate(rate);
    return this;
  }

  public void setCurrencyFrom(String currencyFrom) {
    this.currencyFrom = currencyFrom == null ? null : currencyFrom.trim();
  }

  public ExchangeVo withLastUpdatedBy(String lastUpdatedBy) {
    this.setLastUpdatedBy(lastUpdatedBy);
    return this;
  }

  public ExchangeVo withLastModifiedOn(Date lastModifiedOn) {
    this.setLastModifiedOn(lastModifiedOn);
    return this;
  }

  public String getCurrencyTo() {
    return currencyTo;
  }

  public void setCurrencyTo(String currencyTo) {
    this.currencyTo = currencyTo == null ? null : currencyTo.trim();
  }

  public Date getPeriod() {
    return period;
  }

  public void setPeriod(Date period) {
    this.period = period;
  }

  public BigDecimal getRate() {
    return rate;
  }

  public void setRate(BigDecimal rate) {
    this.rate = rate;
  }

  public String getLastUpdatedBy() {
    return lastUpdatedBy;
  }

  public void setLastUpdatedBy(String lastUpdatedBy) {
    this.lastUpdatedBy = lastUpdatedBy == null ? null : lastUpdatedBy.trim();
  }

  public Date getLastModifiedOn() {
    return lastModifiedOn;
  }

  public void setLastModifiedOn(Date lastModifiedOn) {
    this.lastModifiedOn = lastModifiedOn;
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
    ExchangeVo other = (ExchangeVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getCurrencyFrom() == null
            ? other.getCurrencyFrom() == null
            : this.getCurrencyFrom().equals(other.getCurrencyFrom()))
        && (this.getCurrencyTo() == null
            ? other.getCurrencyTo() == null
            : this.getCurrencyTo().equals(other.getCurrencyTo()))
        && (this.getPeriod() == null
            ? other.getPeriod() == null
            : this.getPeriod().equals(other.getPeriod()))
        && (this.getRate() == null
            ? other.getRate() == null
            : this.getRate().equals(other.getRate()))
        && (this.getLastUpdatedBy() == null
            ? other.getLastUpdatedBy() == null
            : this.getLastUpdatedBy().equals(other.getLastUpdatedBy()))
        && (this.getLastModifiedOn() == null
            ? other.getLastModifiedOn() == null
            : this.getLastModifiedOn().equals(other.getLastModifiedOn()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getCurrencyFrom() == null) ? 0 : getCurrencyFrom().hashCode());
    result = prime * result + ((getCurrencyTo() == null) ? 0 : getCurrencyTo().hashCode());
    result = prime * result + ((getPeriod() == null) ? 0 : getPeriod().hashCode());
    result = prime * result + ((getRate() == null) ? 0 : getRate().hashCode());
    result = prime * result + ((getLastUpdatedBy() == null) ? 0 : getLastUpdatedBy().hashCode());
    result = prime * result + ((getLastModifiedOn() == null) ? 0 : getLastModifiedOn().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", currencyFrom=").append(currencyFrom);
    sb.append(", currencyTo=").append(currencyTo);
    sb.append(", period=").append(period);
    sb.append(", rate=").append(rate);
    sb.append(", lastUpdatedBy=").append(lastUpdatedBy);
    sb.append(", lastModifiedOn=").append(lastModifiedOn);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
