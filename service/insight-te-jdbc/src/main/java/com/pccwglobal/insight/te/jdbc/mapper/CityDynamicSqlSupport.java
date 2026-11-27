package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class CityDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    public static final City city = new City();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.ID")
    public static final SqlColumn<Integer> ID = city.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.CityCode")
    public static final SqlColumn<String> cityCode = city.cityCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.CityName")
    public static final SqlColumn<String> cityName = city.cityName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.CountryID")
    public static final SqlColumn<String> countryID = city.countryID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.Region")
    public static final SqlColumn<String> region = city.region;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.Latitude")
    public static final SqlColumn<BigDecimal> latitude = city.latitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.Longitude")
    public static final SqlColumn<BigDecimal> longitude = city.longitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.Active")
    public static final SqlColumn<Integer> active = city.active;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.CreateDate")
    public static final SqlColumn<Date> createDate = city.createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.CreateUser")
    public static final SqlColumn<String> createUser = city.createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.LastUpdDate")
    public static final SqlColumn<Date> lastUpdDate = city.lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblCity.LastUpdUser")
    public static final SqlColumn<String> lastUpdUser = city.lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    public static final class City extends AliasableSqlTable<City> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> cityCode = column("CityCode", JDBCType.VARCHAR);

        public final SqlColumn<String> cityName = column("CityName", JDBCType.VARCHAR);

        public final SqlColumn<String> countryID = column("CountryID", JDBCType.CHAR);

        public final SqlColumn<String> region = column("Region", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> latitude = column("Latitude", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> longitude = column("Longitude", JDBCType.DECIMAL);

        public final SqlColumn<Integer> active = column("Active", JDBCType.INTEGER);

        public final SqlColumn<Date> createDate = column("CreateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> createUser = column("CreateUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastUpdDate = column("LastUpdDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> lastUpdUser = column("LastUpdUser", JDBCType.VARCHAR);

        public City() {
            super("tblCity", City::new);
        }
    }
}