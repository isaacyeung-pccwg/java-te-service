package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class CountryVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String ID;

  @NotNull
  @Size(min = 0, max = 100, message = "length must be between {min} and {max}")
  private String countryName;

  @NotNull
  @Size(min = 0, max = 5, message = "length must be between {min} and {max}")
  private String finCtyCode;

  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String currency;

  @NotNull
  @Size(min = 0, max = 200, message = "length must be between {min} and {max}")
  private String nationality;

  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String billAvailable;

  private BigDecimal latitude;
  private BigDecimal longitude;

  @NotNull
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String region;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer EU;

  public CountryVo withID(String ID) {
    this.setID(ID);
    return this;
  }

  public String getID() {
    return ID;
  }

  public CountryVo withCountryName(String countryName) {
    this.setCountryName(countryName);
    return this;
  }

  public void setID(String ID) {
    this.ID = ID == null ? null : ID.trim();
  }

  public CountryVo withFinCtyCode(String finCtyCode) {
    this.setFinCtyCode(finCtyCode);
    return this;
  }

  public CountryVo withCurrency(String currency) {
    this.setCurrency(currency);
    return this;
  }

  public String getCountryName() {
    return countryName;
  }

  public CountryVo withNationality(String nationality) {
    this.setNationality(nationality);
    return this;
  }

  public void setCountryName(String countryName) {
    this.countryName = countryName == null ? null : countryName.trim();
  }

  public CountryVo withBillAvailable(String billAvailable) {
    this.setBillAvailable(billAvailable);
    return this;
  }

  public CountryVo withLatitude(BigDecimal latitude) {
    this.setLatitude(latitude);
    return this;
  }

  public String getFinCtyCode() {
    return finCtyCode;
  }

  public CountryVo withLongitude(BigDecimal longitude) {
    this.setLongitude(longitude);
    return this;
  }

  public void setFinCtyCode(String finCtyCode) {
    this.finCtyCode = finCtyCode == null ? null : finCtyCode.trim();
  }

  public CountryVo withRegion(String region) {
    this.setRegion(region);
    return this;
  }

  public CountryVo withEU(Integer EU) {
    this.setEU(EU);
    return this;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency == null ? null : currency.trim();
  }

  public String getNationality() {
    return nationality;
  }

  public void setNationality(String nationality) {
    this.nationality = nationality == null ? null : nationality.trim();
  }

  public String getBillAvailable() {
    return billAvailable;
  }

  public void setBillAvailable(String billAvailable) {
    this.billAvailable = billAvailable == null ? null : billAvailable.trim();
  }

  public BigDecimal getLatitude() {
    return latitude;
  }

  public void setLatitude(BigDecimal latitude) {
    this.latitude = latitude;
  }

  public BigDecimal getLongitude() {
    return longitude;
  }

  public void setLongitude(BigDecimal longitude) {
    this.longitude = longitude;
  }

  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region == null ? null : region.trim();
  }

  public Integer getEU() {
    return EU;
  }

  public void setEU(Integer EU) {
    this.EU = EU;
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
    CountryVo other = (CountryVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getCountryName() == null
            ? other.getCountryName() == null
            : this.getCountryName().equals(other.getCountryName()))
        && (this.getFinCtyCode() == null
            ? other.getFinCtyCode() == null
            : this.getFinCtyCode().equals(other.getFinCtyCode()))
        && (this.getCurrency() == null
            ? other.getCurrency() == null
            : this.getCurrency().equals(other.getCurrency()))
        && (this.getNationality() == null
            ? other.getNationality() == null
            : this.getNationality().equals(other.getNationality()))
        && (this.getBillAvailable() == null
            ? other.getBillAvailable() == null
            : this.getBillAvailable().equals(other.getBillAvailable()))
        && (this.getLatitude() == null
            ? other.getLatitude() == null
            : this.getLatitude().equals(other.getLatitude()))
        && (this.getLongitude() == null
            ? other.getLongitude() == null
            : this.getLongitude().equals(other.getLongitude()))
        && (this.getRegion() == null
            ? other.getRegion() == null
            : this.getRegion().equals(other.getRegion()))
        && (this.getEU() == null ? other.getEU() == null : this.getEU().equals(other.getEU()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getCountryName() == null) ? 0 : getCountryName().hashCode());
    result = prime * result + ((getFinCtyCode() == null) ? 0 : getFinCtyCode().hashCode());
    result = prime * result + ((getCurrency() == null) ? 0 : getCurrency().hashCode());
    result = prime * result + ((getNationality() == null) ? 0 : getNationality().hashCode());
    result = prime * result + ((getBillAvailable() == null) ? 0 : getBillAvailable().hashCode());
    result = prime * result + ((getLatitude() == null) ? 0 : getLatitude().hashCode());
    result = prime * result + ((getLongitude() == null) ? 0 : getLongitude().hashCode());
    result = prime * result + ((getRegion() == null) ? 0 : getRegion().hashCode());
    result = prime * result + ((getEU() == null) ? 0 : getEU().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", countryName=").append(countryName);
    sb.append(", finCtyCode=").append(finCtyCode);
    sb.append(", currency=").append(currency);
    sb.append(", nationality=").append(nationality);
    sb.append(", billAvailable=").append(billAvailable);
    sb.append(", latitude=").append(latitude);
    sb.append(", longitude=").append(longitude);
    sb.append(", region=").append(region);
    sb.append(", EU=").append(EU);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
