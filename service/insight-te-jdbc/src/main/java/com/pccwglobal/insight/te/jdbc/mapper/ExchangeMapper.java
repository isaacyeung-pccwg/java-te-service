package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.ExchangeDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.Exchange;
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
public interface ExchangeMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    BasicColumn[] selectList = BasicColumn.columnList(ID, currencyFrom, currencyTo, period, rate, lastUpdatedBy, lastModifiedOn);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<Exchange> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="ExchangeResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="CurrencyFrom", property="currencyFrom", jdbcType=JdbcType.CHAR),
        @Result(column="CurrencyTo", property="currencyTo", jdbcType=JdbcType.CHAR),
        @Result(column="Period", property="period", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="Rate", property="rate", jdbcType=JdbcType.DECIMAL),
        @Result(column="LastUpdatedBy", property="lastUpdatedBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastModifiedOn", property="lastModifiedOn", jdbcType=JdbcType.TIMESTAMP)
    })
    List<Exchange> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("ExchangeResult")
    Optional<Exchange> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, exchange, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, exchange, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default int insert(Exchange row) {
        return MyBatis3Utils.insert(this::insert, row, exchange, c ->
            c.map(currencyFrom).toProperty("currencyFrom")
            .map(currencyTo).toProperty("currencyTo")
            .map(period).toProperty("period")
            .map(rate).toProperty("rate")
            .map(lastUpdatedBy).toProperty("lastUpdatedBy")
            .map(lastModifiedOn).toProperty("lastModifiedOn")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default int insertSelective(Exchange row) {
        return MyBatis3Utils.insert(this::insert, row, exchange, c ->
            c.map(currencyFrom).toPropertyWhenPresent("currencyFrom", row::getCurrencyFrom)
            .map(currencyTo).toPropertyWhenPresent("currencyTo", row::getCurrencyTo)
            .map(period).toPropertyWhenPresent("period", row::getPeriod)
            .map(rate).toPropertyWhenPresent("rate", row::getRate)
            .map(lastUpdatedBy).toPropertyWhenPresent("lastUpdatedBy", row::getLastUpdatedBy)
            .map(lastModifiedOn).toPropertyWhenPresent("lastModifiedOn", row::getLastModifiedOn)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default Optional<Exchange> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, exchange, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default List<Exchange> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, exchange, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default List<Exchange> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, exchange, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default Optional<Exchange> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, exchange, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source Table: tblExchange")
    static UpdateDSL<UpdateModel> updateAllColumns(Exchange row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(currencyFrom).equalTo(row::getCurrencyFrom)
                .set(currencyTo).equalTo(row::getCurrencyTo)
                .set(period).equalTo(row::getPeriod)
                .set(rate).equalTo(row::getRate)
                .set(lastUpdatedBy).equalTo(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalTo(row::getLastModifiedOn);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblExchange")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(Exchange row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(currencyFrom).equalToWhenPresent(row::getCurrencyFrom)
                .set(currencyTo).equalToWhenPresent(row::getCurrencyTo)
                .set(period).equalToWhenPresent(row::getPeriod)
                .set(rate).equalToWhenPresent(row::getRate)
                .set(lastUpdatedBy).equalToWhenPresent(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalToWhenPresent(row::getLastModifiedOn);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblExchange")
    default int updateByPrimaryKey(Exchange row) {
        return update(c ->
            c.set(currencyFrom).equalTo(row::getCurrencyFrom)
            .set(currencyTo).equalTo(row::getCurrencyTo)
            .set(period).equalTo(row::getPeriod)
            .set(rate).equalTo(row::getRate)
            .set(lastUpdatedBy).equalTo(row::getLastUpdatedBy)
            .set(lastModifiedOn).equalTo(row::getLastModifiedOn)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblExchange")
    default int updateByPrimaryKeySelective(Exchange row) {
        return update(c ->
            c.set(currencyFrom).equalToWhenPresent(row::getCurrencyFrom)
            .set(currencyTo).equalToWhenPresent(row::getCurrencyTo)
            .set(period).equalToWhenPresent(row::getPeriod)
            .set(rate).equalToWhenPresent(row::getRate)
            .set(lastUpdatedBy).equalToWhenPresent(row::getLastUpdatedBy)
            .set(lastModifiedOn).equalToWhenPresent(row::getLastModifiedOn)
            .where(ID, isEqualTo(row::getID))
        );
    }
}