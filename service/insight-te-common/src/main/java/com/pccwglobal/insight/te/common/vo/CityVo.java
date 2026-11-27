package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class CityVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer ID;

  @NotNull
  @Size(min = 0, max = 7, message = "length must be between {min} and {max}")
  private String cityCode;

  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String cityName;

  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String countryID;

  @NotNull
  @Size(min = 0, max = 30, message = "length must be between {min} and {max}")
  private String region;

  private BigDecimal latitude;
  private BigDecimal longitude;

  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer active;

  private Date createDate;

  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String createUser;

  private Date lastUpdDate;

  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String lastUpdUser;

  public CityVo withID(Integer ID) {
    this.setID(ID);
    return this;
  }

  public Integer getID() {
    return ID;
  }

  public CityVo withCityCode(String cityCode) {
    this.setCityCode(cityCode);
    return this;
  }

  public void setID(Integer ID) {
    this.ID = ID;
  }

  public CityVo withCityName(String cityName) {
    this.setCityName(cityName);
    return this;
  }

  public CityVo withCountryID(String countryID) {
    this.setCountryID(countryID);
    return this;
  }

  public String getCityCode() {
    return cityCode;
  }

  public CityVo withRegion(String region) {
    this.setRegion(region);
    return this;
  }

  public void setCityCode(String cityCode) {
    this.cityCode = cityCode == null ? null : cityCode.trim();
  }

  public CityVo withLatitude(BigDecimal latitude) {
    this.setLatitude(latitude);
    return this;
  }

  public CityVo withLongitude(BigDecimal longitude) {
    this.setLongitude(longitude);
    return this;
  }

  public String getCityName() {
    return cityName;
  }

  public CityVo withActive(Integer active) {
    this.setActive(active);
    return this;
  }

  public void setCityName(String cityName) {
    this.cityName = cityName == null ? null : cityName.trim();
  }

  public CityVo withCreateDate(Date createDate) {
    this.setCreateDate(createDate);
    return this;
  }

  public CityVo withCreateUser(String createUser) {
    this.setCreateUser(createUser);
    return this;
  }

  public String getCountryID() {
    return countryID;
  }

  public CityVo withLastUpdDate(Date lastUpdDate) {
    this.setLastUpdDate(lastUpdDate);
    return this;
  }

  public void setCountryID(String countryID) {
    this.countryID = countryID == null ? null : countryID.trim();
  }

  public CityVo withLastUpdUser(String lastUpdUser) {
    this.setLastUpdUser(lastUpdUser);
    return this;
  }

  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region == null ? null : region.trim();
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

  public Integer getActive() {
    return active;
  }

  public void setActive(Integer active) {
    this.active = active;
  }

  public Date getCreateDate() {
    return createDate;
  }

  public void setCreateDate(Date createDate) {
    this.createDate = createDate;
  }

  public String getCreateUser() {
    return createUser;
  }

  public void setCreateUser(String createUser) {
    this.createUser = createUser == null ? null : createUser.trim();
  }

  public Date getLastUpdDate() {
    return lastUpdDate;
  }

  public void setLastUpdDate(Date lastUpdDate) {
    this.lastUpdDate = lastUpdDate;
  }

  public String getLastUpdUser() {
    return lastUpdUser;
  }

  public void setLastUpdUser(String lastUpdUser) {
    this.lastUpdUser = lastUpdUser == null ? null : lastUpdUser.trim();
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
    CityVo other = (CityVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getCityCode() == null
            ? other.getCityCode() == null
            : this.getCityCode().equals(other.getCityCode()))
        && (this.getCityName() == null
            ? other.getCityName() == null
            : this.getCityName().equals(other.getCityName()))
        && (this.getCountryID() == null
            ? other.getCountryID() == null
            : this.getCountryID().equals(other.getCountryID()))
        && (this.getRegion() == null
            ? other.getRegion() == null
            : this.getRegion().equals(other.getRegion()))
        && (this.getLatitude() == null
            ? other.getLatitude() == null
            : this.getLatitude().equals(other.getLatitude()))
        && (this.getLongitude() == null
            ? other.getLongitude() == null
            : this.getLongitude().equals(other.getLongitude()))
        && (this.getActive() == null
            ? other.getActive() == null
            : this.getActive().equals(other.getActive()))
        && (this.getCreateDate() == null
            ? other.getCreateDate() == null
            : this.getCreateDate().equals(other.getCreateDate()))
        && (this.getCreateUser() == null
            ? other.getCreateUser() == null
            : this.getCreateUser().equals(other.getCreateUser()))
        && (this.getLastUpdDate() == null
            ? other.getLastUpdDate() == null
            : this.getLastUpdDate().equals(other.getLastUpdDate()))
        && (this.getLastUpdUser() == null
            ? other.getLastUpdUser() == null
            : this.getLastUpdUser().equals(other.getLastUpdUser()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
    result = prime * result + ((getCityCode() == null) ? 0 : getCityCode().hashCode());
    result = prime * result + ((getCityName() == null) ? 0 : getCityName().hashCode());
    result = prime * result + ((getCountryID() == null) ? 0 : getCountryID().hashCode());
    result = prime * result + ((getRegion() == null) ? 0 : getRegion().hashCode());
    result = prime * result + ((getLatitude() == null) ? 0 : getLatitude().hashCode());
    result = prime * result + ((getLongitude() == null) ? 0 : getLongitude().hashCode());
    result = prime * result + ((getActive() == null) ? 0 : getActive().hashCode());
    result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
    result = prime * result + ((getCreateUser() == null) ? 0 : getCreateUser().hashCode());
    result = prime * result + ((getLastUpdDate() == null) ? 0 : getLastUpdDate().hashCode());
    result = prime * result + ((getLastUpdUser() == null) ? 0 : getLastUpdUser().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", ID=").append(ID);
    sb.append(", cityCode=").append(cityCode);
    sb.append(", cityName=").append(cityName);
    sb.append(", countryID=").append(countryID);
    sb.append(", region=").append(region);
    sb.append(", latitude=").append(latitude);
    sb.append(", longitude=").append(longitude);
    sb.append(", active=").append(active);
    sb.append(", createDate=").append(createDate);
    sb.append(", createUser=").append(createUser);
    sb.append(", lastUpdDate=").append(lastUpdDate);
    sb.append(", lastUpdUser=").append(lastUpdUser);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
