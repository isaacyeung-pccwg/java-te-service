package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class Exchange implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.CurrencyFrom")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String currencyFrom;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.CurrencyTo")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String currencyTo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.Period")
    private Date period;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.Rate")
    private BigDecimal rate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.LastUpdatedBy")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.LastModifiedOn")
    @NotNull
    private Date lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public Exchange withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.CurrencyFrom")
    public String getCurrencyFrom() {
        return currencyFrom;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public Exchange withCurrencyFrom(String currencyFrom) {
        this.setCurrencyFrom(currencyFrom);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.CurrencyFrom")
    public void setCurrencyFrom(String currencyFrom) {
        this.currencyFrom = currencyFrom == null ? null : currencyFrom.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.CurrencyTo")
    public String getCurrencyTo() {
        return currencyTo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public Exchange withCurrencyTo(String currencyTo) {
        this.setCurrencyTo(currencyTo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.CurrencyTo")
    public void setCurrencyTo(String currencyTo) {
        this.currencyTo = currencyTo == null ? null : currencyTo.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.Period")
    public Date getPeriod() {
        return period;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public Exchange withPeriod(Date period) {
        this.setPeriod(period);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.Period")
    public void setPeriod(Date period) {
        this.period = period;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.Rate")
    public BigDecimal getRate() {
        return rate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public Exchange withRate(BigDecimal rate) {
        this.setRate(rate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.Rate")
    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.LastUpdatedBy")
    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public Exchange withLastUpdatedBy(String lastUpdatedBy) {
        this.setLastUpdatedBy(lastUpdatedBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.LastUpdatedBy")
    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy == null ? null : lastUpdatedBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.LastModifiedOn")
    public Date getLastModifiedOn() {
        return lastModifiedOn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public Exchange withLastModifiedOn(Date lastModifiedOn) {
        this.setLastModifiedOn(lastModifiedOn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.LastModifiedOn")
    public void setLastModifiedOn(Date lastModifiedOn) {
        this.lastModifiedOn = lastModifiedOn;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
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
        Exchange other = (Exchange) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getCurrencyFrom() == null ? other.getCurrencyFrom() == null : this.getCurrencyFrom().equals(other.getCurrencyFrom()))
            && (this.getCurrencyTo() == null ? other.getCurrencyTo() == null : this.getCurrencyTo().equals(other.getCurrencyTo()))
            && (this.getPeriod() == null ? other.getPeriod() == null : this.getPeriod().equals(other.getPeriod()))
            && (this.getRate() == null ? other.getRate() == null : this.getRate().equals(other.getRate()))
            && (this.getLastUpdatedBy() == null ? other.getLastUpdatedBy() == null : this.getLastUpdatedBy().equals(other.getLastUpdatedBy()))
            && (this.getLastModifiedOn() == null ? other.getLastModifiedOn() == null : this.getLastModifiedOn().equals(other.getLastModifiedOn()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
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
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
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