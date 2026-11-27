package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class City implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CityCode")
    @NotNull
    @Size(min = 0, max = 7 , message = "length must be between {min} and {max}")
    private String cityCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CityName")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String cityName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CountryID")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String countryID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.Region")
    @NotNull
    @Size(min = 0, max = 30 , message = "length must be between {min} and {max}")
    private String region;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Latitude")
    private BigDecimal latitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Longitude")
    private BigDecimal longitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Active")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer active;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.CreateDate")
    private Date createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.CreateUser")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.LastUpdDate")
    private Date lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.LastUpdUser")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source Table: tblCity")
    public City withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CityCode")
    public String getCityCode() {
        return cityCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source Table: tblCity")
    public City withCityCode(String cityCode) {
        this.setCityCode(cityCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CityCode")
    public void setCityCode(String cityCode) {
        this.cityCode = cityCode == null ? null : cityCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CityName")
    public String getCityName() {
        return cityName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source Table: tblCity")
    public City withCityName(String cityName) {
        this.setCityName(cityName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CityName")
    public void setCityName(String cityName) {
        this.cityName = cityName == null ? null : cityName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CountryID")
    public String getCountryID() {
        return countryID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source Table: tblCity")
    public City withCountryID(String countryID) {
        this.setCountryID(countryID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.CountryID")
    public void setCountryID(String countryID) {
        this.countryID = countryID == null ? null : countryID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.Region")
    public String getRegion() {
        return region;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source Table: tblCity")
    public City withRegion(String region) {
        this.setRegion(region);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.731+08:00", comments="Source field: tblCity.Region")
    public void setRegion(String region) {
        this.region = region == null ? null : region.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Latitude")
    public BigDecimal getLatitude() {
        return latitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    public City withLatitude(BigDecimal latitude) {
        this.setLatitude(latitude);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Latitude")
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Longitude")
    public BigDecimal getLongitude() {
        return longitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    public City withLongitude(BigDecimal longitude) {
        this.setLongitude(longitude);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Longitude")
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Active")
    public Integer getActive() {
        return active;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    public City withActive(Integer active) {
        this.setActive(active);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.Active")
    public void setActive(Integer active) {
        this.active = active;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.CreateDate")
    public Date getCreateDate() {
        return createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    public City withCreateDate(Date createDate) {
        this.setCreateDate(createDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.CreateDate")
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.CreateUser")
    public String getCreateUser() {
        return createUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    public City withCreateUser(String createUser) {
        this.setCreateUser(createUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.CreateUser")
    public void setCreateUser(String createUser) {
        this.createUser = createUser == null ? null : createUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.LastUpdDate")
    public Date getLastUpdDate() {
        return lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    public City withLastUpdDate(Date lastUpdDate) {
        this.setLastUpdDate(lastUpdDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.LastUpdDate")
    public void setLastUpdDate(Date lastUpdDate) {
        this.lastUpdDate = lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.LastUpdUser")
    public String getLastUpdUser() {
        return lastUpdUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
    public City withLastUpdUser(String lastUpdUser) {
        this.setLastUpdUser(lastUpdUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source field: tblCity.LastUpdUser")
    public void setLastUpdUser(String lastUpdUser) {
        this.lastUpdUser = lastUpdUser == null ? null : lastUpdUser.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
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
        City other = (City) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getCityCode() == null ? other.getCityCode() == null : this.getCityCode().equals(other.getCityCode()))
            && (this.getCityName() == null ? other.getCityName() == null : this.getCityName().equals(other.getCityName()))
            && (this.getCountryID() == null ? other.getCountryID() == null : this.getCountryID().equals(other.getCountryID()))
            && (this.getRegion() == null ? other.getRegion() == null : this.getRegion().equals(other.getRegion()))
            && (this.getLatitude() == null ? other.getLatitude() == null : this.getLatitude().equals(other.getLatitude()))
            && (this.getLongitude() == null ? other.getLongitude() == null : this.getLongitude().equals(other.getLongitude()))
            && (this.getActive() == null ? other.getActive() == null : this.getActive().equals(other.getActive()))
            && (this.getCreateDate() == null ? other.getCreateDate() == null : this.getCreateDate().equals(other.getCreateDate()))
            && (this.getCreateUser() == null ? other.getCreateUser() == null : this.getCreateUser().equals(other.getCreateUser()))
            && (this.getLastUpdDate() == null ? other.getLastUpdDate() == null : this.getLastUpdDate().equals(other.getLastUpdDate()))
            && (this.getLastUpdUser() == null ? other.getLastUpdUser() == null : this.getLastUpdUser().equals(other.getLastUpdUser()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.732+08:00", comments="Source Table: tblCity")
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
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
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