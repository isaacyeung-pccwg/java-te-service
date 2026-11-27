package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class Country implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.ID")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.CountryName")
    @NotNull
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String countryName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.FinCtyCode")
    @NotNull
    @Size(min = 0, max = 5 , message = "length must be between {min} and {max}")
    private String finCtyCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.Currency")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String currency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.Nationality")
    @NotNull
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.BillAvailable")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String billAvailable;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Latitude")
    private BigDecimal latitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Longitude")
    private BigDecimal longitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Region")
    @NotNull
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String region;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.EU")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer EU;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.ID")
    public String getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCountry")
    public Country withID(String ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.ID")
    public void setID(String ID) {
        this.ID = ID == null ? null : ID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.CountryName")
    public String getCountryName() {
        return countryName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCountry")
    public Country withCountryName(String countryName) {
        this.setCountryName(countryName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.CountryName")
    public void setCountryName(String countryName) {
        this.countryName = countryName == null ? null : countryName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.FinCtyCode")
    public String getFinCtyCode() {
        return finCtyCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCountry")
    public Country withFinCtyCode(String finCtyCode) {
        this.setFinCtyCode(finCtyCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.FinCtyCode")
    public void setFinCtyCode(String finCtyCode) {
        this.finCtyCode = finCtyCode == null ? null : finCtyCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.Currency")
    public String getCurrency() {
        return currency;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCountry")
    public Country withCurrency(String currency) {
        this.setCurrency(currency);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.Currency")
    public void setCurrency(String currency) {
        this.currency = currency == null ? null : currency.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.Nationality")
    public String getNationality() {
        return nationality;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCountry")
    public Country withNationality(String nationality) {
        this.setNationality(nationality);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.Nationality")
    public void setNationality(String nationality) {
        this.nationality = nationality == null ? null : nationality.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source field: tblCountry.BillAvailable")
    public String getBillAvailable() {
        return billAvailable;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    public Country withBillAvailable(String billAvailable) {
        this.setBillAvailable(billAvailable);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.BillAvailable")
    public void setBillAvailable(String billAvailable) {
        this.billAvailable = billAvailable == null ? null : billAvailable.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Latitude")
    public BigDecimal getLatitude() {
        return latitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    public Country withLatitude(BigDecimal latitude) {
        this.setLatitude(latitude);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Latitude")
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Longitude")
    public BigDecimal getLongitude() {
        return longitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    public Country withLongitude(BigDecimal longitude) {
        this.setLongitude(longitude);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Longitude")
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Region")
    public String getRegion() {
        return region;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    public Country withRegion(String region) {
        this.setRegion(region);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Region")
    public void setRegion(String region) {
        this.region = region == null ? null : region.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.EU")
    public Integer getEU() {
        return EU;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    public Country withEU(Integer EU) {
        this.setEU(EU);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.EU")
    public void setEU(Integer EU) {
        this.EU = EU;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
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
        Country other = (Country) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getCountryName() == null ? other.getCountryName() == null : this.getCountryName().equals(other.getCountryName()))
            && (this.getFinCtyCode() == null ? other.getFinCtyCode() == null : this.getFinCtyCode().equals(other.getFinCtyCode()))
            && (this.getCurrency() == null ? other.getCurrency() == null : this.getCurrency().equals(other.getCurrency()))
            && (this.getNationality() == null ? other.getNationality() == null : this.getNationality().equals(other.getNationality()))
            && (this.getBillAvailable() == null ? other.getBillAvailable() == null : this.getBillAvailable().equals(other.getBillAvailable()))
            && (this.getLatitude() == null ? other.getLatitude() == null : this.getLatitude().equals(other.getLatitude()))
            && (this.getLongitude() == null ? other.getLongitude() == null : this.getLongitude().equals(other.getLongitude()))
            && (this.getRegion() == null ? other.getRegion() == null : this.getRegion().equals(other.getRegion()))
            && (this.getEU() == null ? other.getEU() == null : this.getEU().equals(other.getEU()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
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
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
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