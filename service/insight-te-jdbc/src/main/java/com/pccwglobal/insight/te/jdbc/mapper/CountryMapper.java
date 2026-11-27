package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.CountryDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.Country;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import javax.annotation.Generated;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.delete.DeleteDSLCompleter;
import org.mybatis.dynamic.sql.select.CountDSLCompleter;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.update.UpdateDSL;
import org.mybatis.dynamic.sql.update.UpdateDSLCompleter;
import org.mybatis.dynamic.sql.update.UpdateModel;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.CommonCountMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonDeleteMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonInsertMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonUpdateMapper;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;

@Mapper
public interface CountryMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<Country>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    BasicColumn[] selectList = BasicColumn.columnList(ID, countryName, finCtyCode, currency, nationality, billAvailable, latitude, longitude, region, EU);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source Table: tblCountry")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="CountryResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.CHAR, id=true),
        @Result(column="CountryName", property="countryName", jdbcType=JdbcType.VARCHAR),
        @Result(column="FinCtyCode", property="finCtyCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="Currency", property="currency", jdbcType=JdbcType.CHAR),
        @Result(column="Nationality", property="nationality", jdbcType=JdbcType.VARCHAR),
        @Result(column="BillAvailable", property="billAvailable", jdbcType=JdbcType.CHAR),
        @Result(column="Latitude", property="latitude", jdbcType=JdbcType.DECIMAL),
        @Result(column="Longitude", property="longitude", jdbcType=JdbcType.DECIMAL),
        @Result(column="Region", property="region", jdbcType=JdbcType.VARCHAR),
        @Result(column="EU", property="EU", jdbcType=JdbcType.INTEGER)
    })
    List<Country> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source Table: tblCountry")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("CountryResult")
    Optional<Country> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source Table: tblCountry")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, country, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source Table: tblCountry")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, country, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source Table: tblCountry")
    default int deleteByPrimaryKey(String ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.737+08:00", comments="Source Table: tblCountry")
    default int insert(Country row) {
        return MyBatis3Utils.insert(this::insert, row, country, c ->
            c.map(ID).toProperty("ID")
            .map(countryName).toProperty("countryName")
            .map(finCtyCode).toProperty("finCtyCode")
            .map(currency).toProperty("currency")
            .map(nationality).toProperty("nationality")
            .map(billAvailable).toProperty("billAvailable")
            .map(latitude).toProperty("latitude")
            .map(longitude).toProperty("longitude")
            .map(region).toProperty("region")
            .map(EU).toProperty("EU")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.738+08:00", comments="Source Table: tblCountry")
    default int insertMultiple(Collection<Country> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, country, c ->
            c.map(ID).toProperty("ID")
            .map(countryName).toProperty("countryName")
            .map(finCtyCode).toProperty("finCtyCode")
            .map(currency).toProperty("currency")
            .map(nationality).toProperty("nationality")
            .map(billAvailable).toProperty("billAvailable")
            .map(latitude).toProperty("latitude")
            .map(longitude).toProperty("longitude")
            .map(region).toProperty("region")
            .map(EU).toProperty("EU")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default int insertSelective(Country row) {
        return MyBatis3Utils.insert(this::insert, row, country, c ->
            c.map(ID).toPropertyWhenPresent("ID", row::getID)
            .map(countryName).toPropertyWhenPresent("countryName", row::getCountryName)
            .map(finCtyCode).toPropertyWhenPresent("finCtyCode", row::getFinCtyCode)
            .map(currency).toPropertyWhenPresent("currency", row::getCurrency)
            .map(nationality).toPropertyWhenPresent("nationality", row::getNationality)
            .map(billAvailable).toPropertyWhenPresent("billAvailable", row::getBillAvailable)
            .map(latitude).toPropertyWhenPresent("latitude", row::getLatitude)
            .map(longitude).toPropertyWhenPresent("longitude", row::getLongitude)
            .map(region).toPropertyWhenPresent("region", row::getRegion)
            .map(EU).toPropertyWhenPresent("EU", row::getEU)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default Optional<Country> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, country, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default List<Country> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, country, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default List<Country> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, country, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default Optional<Country> selectByPrimaryKey(String ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, country, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    static UpdateDSL<UpdateModel> updateAllColumns(Country row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalTo(row::getID)
                .set(countryName).equalTo(row::getCountryName)
                .set(finCtyCode).equalTo(row::getFinCtyCode)
                .set(currency).equalTo(row::getCurrency)
                .set(nationality).equalTo(row::getNationality)
                .set(billAvailable).equalTo(row::getBillAvailable)
                .set(latitude).equalTo(row::getLatitude)
                .set(longitude).equalTo(row::getLongitude)
                .set(region).equalTo(row::getRegion)
                .set(EU).equalTo(row::getEU);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(Country row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalToWhenPresent(row::getID)
                .set(countryName).equalToWhenPresent(row::getCountryName)
                .set(finCtyCode).equalToWhenPresent(row::getFinCtyCode)
                .set(currency).equalToWhenPresent(row::getCurrency)
                .set(nationality).equalToWhenPresent(row::getNationality)
                .set(billAvailable).equalToWhenPresent(row::getBillAvailable)
                .set(latitude).equalToWhenPresent(row::getLatitude)
                .set(longitude).equalToWhenPresent(row::getLongitude)
                .set(region).equalToWhenPresent(row::getRegion)
                .set(EU).equalToWhenPresent(row::getEU);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default int updateByPrimaryKey(Country row) {
        return update(c ->
            c.set(countryName).equalTo(row::getCountryName)
            .set(finCtyCode).equalTo(row::getFinCtyCode)
            .set(currency).equalTo(row::getCurrency)
            .set(nationality).equalTo(row::getNationality)
            .set(billAvailable).equalTo(row::getBillAvailable)
            .set(latitude).equalTo(row::getLatitude)
            .set(longitude).equalTo(row::getLongitude)
            .set(region).equalTo(row::getRegion)
            .set(EU).equalTo(row::getEU)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.739+08:00", comments="Source Table: tblCountry")
    default int updateByPrimaryKeySelective(Country row) {
        return update(c ->
            c.set(countryName).equalToWhenPresent(row::getCountryName)
            .set(finCtyCode).equalToWhenPresent(row::getFinCtyCode)
            .set(currency).equalToWhenPresent(row::getCurrency)
            .set(nationality).equalToWhenPresent(row::getNationality)
            .set(billAvailable).equalToWhenPresent(row::getBillAvailable)
            .set(latitude).equalToWhenPresent(row::getLatitude)
            .set(longitude).equalToWhenPresent(row::getLongitude)
            .set(region).equalToWhenPresent(row::getRegion)
            .set(EU).equalToWhenPresent(row::getEU)
            .where(ID, isEqualTo(row::getID))
        );
    }
}