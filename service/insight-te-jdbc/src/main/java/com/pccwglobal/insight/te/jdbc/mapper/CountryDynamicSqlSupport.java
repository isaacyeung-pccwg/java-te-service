package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class CountryDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    public static final Country country = new Country();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.ID")
    public static final SqlColumn<String> ID = country.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.CountryName")
    public static final SqlColumn<String> countryName = country.countryName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.FinCtyCode")
    public static final SqlColumn<String> finCtyCode = country.finCtyCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Currency")
    public static final SqlColumn<String> currency = country.currency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.Nationality")
    public static final SqlColumn<String> nationality = country.nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source field: tblCountry.BillAvailable")
    public static final SqlColumn<String> billAvailable = country.billAvailable;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source field: tblCountry.Latitude")
    public static final SqlColumn<BigDecimal> latitude = country.latitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source field: tblCountry.Longitude")
    public static final SqlColumn<BigDecimal> longitude = country.longitude;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source field: tblCountry.Region")
    public static final SqlColumn<String> region = country.region;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source field: tblCountry.EU")
    public static final SqlColumn<Integer> EU = country.EU;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.736+08:00", comments="Source Table: tblCountry")
    public static final class Country extends AliasableSqlTable<Country> {
        public final SqlColumn<String> ID = column("ID", JDBCType.CHAR);

        public final SqlColumn<String> countryName = column("CountryName", JDBCType.VARCHAR);

        public final SqlColumn<String> finCtyCode = column("FinCtyCode", JDBCType.VARCHAR);

        public final SqlColumn<String> currency = column("Currency", JDBCType.CHAR);

        public final SqlColumn<String> nationality = column("Nationality", JDBCType.VARCHAR);

        public final SqlColumn<String> billAvailable = column("BillAvailable", JDBCType.CHAR);

        public final SqlColumn<BigDecimal> latitude = column("Latitude", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> longitude = column("Longitude", JDBCType.DECIMAL);

        public final SqlColumn<String> region = column("Region", JDBCType.VARCHAR);

        public final SqlColumn<Integer> EU = column("EU", JDBCType.INTEGER);

        public Country() {
            super("tblCountry", Country::new);
        }
    }
}