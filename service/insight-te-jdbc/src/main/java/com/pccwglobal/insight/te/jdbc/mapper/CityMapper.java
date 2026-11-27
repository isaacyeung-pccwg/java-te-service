package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.CityDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.City;
import java.util.List;
import java.util.Optional;
import javax.annotation.Generated;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.delete.DeleteDSLCompleter;
import org.mybatis.dynamic.sql.insert.render.InsertStatementProvider;
import org.mybatis.dynamic.sql.select.CountDSLCompleter;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.update.UpdateDSL;
import org.mybatis.dynamic.sql.update.UpdateDSLCompleter;
import org.mybatis.dynamic.sql.update.UpdateModel;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.CommonCountMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonDeleteMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonUpdateMapper;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;

@Mapper
public interface CityMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    BasicColumn[] selectList = BasicColumn.columnList(ID, cityCode, cityName, countryID, region, latitude, longitude, active, createDate, createUser, lastUpdDate, lastUpdUser);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<City> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="CityResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="CityCode", property="cityCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="CityName", property="cityName", jdbcType=JdbcType.VARCHAR),
        @Result(column="CountryID", property="countryID", jdbcType=JdbcType.CHAR),
        @Result(column="Region", property="region", jdbcType=JdbcType.VARCHAR),
        @Result(column="Latitude", property="latitude", jdbcType=JdbcType.DECIMAL),
        @Result(column="Longitude", property="longitude", jdbcType=JdbcType.DECIMAL),
        @Result(column="Active", property="active", jdbcType=JdbcType.INTEGER),
        @Result(column="CreateDate", property="createDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="CreateUser", property="createUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastUpdDate", property="lastUpdDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="LastUpdUser", property="lastUpdUser", jdbcType=JdbcType.VARCHAR)
    })
    List<City> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("CityResult")
    Optional<City> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, city, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, city, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    default int insert(City row) {
        return MyBatis3Utils.insert(this::insert, row, city, c ->
            c.map(cityCode).toProperty("cityCode")
            .map(cityName).toProperty("cityName")
            .map(countryID).toProperty("countryID")
            .map(region).toProperty("region")
            .map(latitude).toProperty("latitude")
            .map(longitude).toProperty("longitude")
            .map(active).toProperty("active")
            .map(createDate).toProperty("createDate")
            .map(createUser).toProperty("createUser")
            .map(lastUpdDate).toProperty("lastUpdDate")
            .map(lastUpdUser).toProperty("lastUpdUser")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblCity")
    default int insertSelective(City row) {
        return MyBatis3Utils.insert(this::insert, row, city, c ->
            c.map(cityCode).toPropertyWhenPresent("cityCode", row::getCityCode)
            .map(cityName).toPropertyWhenPresent("cityName", row::getCityName)
            .map(countryID).toPropertyWhenPresent("countryID", row::getCountryID)
            .map(region).toPropertyWhenPresent("region", row::getRegion)
            .map(latitude).toPropertyWhenPresent("latitude", row::getLatitude)
            .map(longitude).toPropertyWhenPresent("longitude", row::getLongitude)
            .map(active).toPropertyWhenPresent("active", row::getActive)
            .map(createDate).toPropertyWhenPresent("createDate", row::getCreateDate)
            .map(createUser).toPropertyWhenPresent("createUser", row::getCreateUser)
            .map(lastUpdDate).toPropertyWhenPresent("lastUpdDate", row::getLastUpdDate)
            .map(lastUpdUser).toPropertyWhenPresent("lastUpdUser", row::getLastUpdUser)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    default Optional<City> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, city, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    default List<City> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, city, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    default List<City> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, city, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    default Optional<City> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, city, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    static UpdateDSL<UpdateModel> updateAllColumns(City row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(cityCode).equalTo(row::getCityCode)
                .set(cityName).equalTo(row::getCityName)
                .set(countryID).equalTo(row::getCountryID)
                .set(region).equalTo(row::getRegion)
                .set(latitude).equalTo(row::getLatitude)
                .set(longitude).equalTo(row::getLongitude)
                .set(active).equalTo(row::getActive)
                .set(createDate).equalTo(row::getCreateDate)
                .set(createUser).equalTo(row::getCreateUser)
                .set(lastUpdDate).equalTo(row::getLastUpdDate)
                .set(lastUpdUser).equalTo(row::getLastUpdUser);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(City row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(cityCode).equalToWhenPresent(row::getCityCode)
                .set(cityName).equalToWhenPresent(row::getCityName)
                .set(countryID).equalToWhenPresent(row::getCountryID)
                .set(region).equalToWhenPresent(row::getRegion)
                .set(latitude).equalToWhenPresent(row::getLatitude)
                .set(longitude).equalToWhenPresent(row::getLongitude)
                .set(active).equalToWhenPresent(row::getActive)
                .set(createDate).equalToWhenPresent(row::getCreateDate)
                .set(createUser).equalToWhenPresent(row::getCreateUser)
                .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
                .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    default int updateByPrimaryKey(City row) {
        return update(c ->
            c.set(cityCode).equalTo(row::getCityCode)
            .set(cityName).equalTo(row::getCityName)
            .set(countryID).equalTo(row::getCountryID)
            .set(region).equalTo(row::getRegion)
            .set(latitude).equalTo(row::getLatitude)
            .set(longitude).equalTo(row::getLongitude)
            .set(active).equalTo(row::getActive)
            .set(createDate).equalTo(row::getCreateDate)
            .set(createUser).equalTo(row::getCreateUser)
            .set(lastUpdDate).equalTo(row::getLastUpdDate)
            .set(lastUpdUser).equalTo(row::getLastUpdUser)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblCity")
    default int updateByPrimaryKeySelective(City row) {
        return update(c ->
            c.set(cityCode).equalToWhenPresent(row::getCityCode)
            .set(cityName).equalToWhenPresent(row::getCityName)
            .set(countryID).equalToWhenPresent(row::getCountryID)
            .set(region).equalToWhenPresent(row::getRegion)
            .set(latitude).equalToWhenPresent(row::getLatitude)
            .set(longitude).equalToWhenPresent(row::getLongitude)
            .set(active).equalToWhenPresent(row::getActive)
            .set(createDate).equalToWhenPresent(row::getCreateDate)
            .set(createUser).equalToWhenPresent(row::getCreateUser)
            .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
            .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser)
            .where(ID, isEqualTo(row::getID))
        );
    }
}