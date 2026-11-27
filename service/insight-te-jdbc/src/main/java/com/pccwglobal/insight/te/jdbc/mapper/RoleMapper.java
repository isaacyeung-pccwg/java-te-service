package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.RoleDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.Role;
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
public interface RoleMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    BasicColumn[] selectList = BasicColumn.columnList(ROLE_ID, CODE, NAME, PRECEDENCE, CUSTOMER_REQ, SERVICE_REQ, STATE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ROLE_ID", before=false, resultType=Long.class)
    int insert(InsertStatementProvider<Role> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="RoleResult", value = {
        @Result(column="ROLE_ID", property="ROLE_ID", jdbcType=JdbcType.BIGINT, id=true),
        @Result(column="CODE", property="CODE", jdbcType=JdbcType.VARCHAR),
        @Result(column="NAME", property="NAME", jdbcType=JdbcType.VARCHAR),
        @Result(column="PRECEDENCE", property="PRECEDENCE", jdbcType=JdbcType.INTEGER),
        @Result(column="CUSTOMER_REQ", property="CUSTOMER_REQ", jdbcType=JdbcType.BIT),
        @Result(column="SERVICE_REQ", property="SERVICE_REQ", jdbcType=JdbcType.BIT),
        @Result(column="STATE", property="STATE", jdbcType=JdbcType.VARCHAR),
        @Result(column="CREATED_DT", property="CREATED_DT", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="CREATED_BY", property="CREATED_BY", jdbcType=JdbcType.VARCHAR),
        @Result(column="UPDATED_DT", property="UPDATED_DT", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="UPDATED_BY", property="UPDATED_BY", jdbcType=JdbcType.VARCHAR)
    })
    List<Role> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("RoleResult")
    Optional<Role> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, role, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, role, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default int deleteByPrimaryKey(Long ROLE_ID_) {
        return delete(c -> 
            c.where(ROLE_ID, isEqualTo(ROLE_ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default int insert(Role row) {
        return MyBatis3Utils.insert(this::insert, row, role, c ->
            c.map(CODE).toProperty("CODE")
            .map(NAME).toProperty("NAME")
            .map(PRECEDENCE).toProperty("PRECEDENCE")
            .map(CUSTOMER_REQ).toProperty("CUSTOMER_REQ")
            .map(SERVICE_REQ).toProperty("SERVICE_REQ")
            .map(STATE).toProperty("STATE")
            .map(CREATED_DT).toProperty("CREATED_DT")
            .map(CREATED_BY).toProperty("CREATED_BY")
            .map(UPDATED_DT).toProperty("UPDATED_DT")
            .map(UPDATED_BY).toProperty("UPDATED_BY")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default int insertSelective(Role row) {
        return MyBatis3Utils.insert(this::insert, row, role, c ->
            c.map(CODE).toPropertyWhenPresent("CODE", row::getCODE)
            .map(NAME).toPropertyWhenPresent("NAME", row::getNAME)
            .map(PRECEDENCE).toPropertyWhenPresent("PRECEDENCE", row::getPRECEDENCE)
            .map(CUSTOMER_REQ).toPropertyWhenPresent("CUSTOMER_REQ", row::getCUSTOMER_REQ)
            .map(SERVICE_REQ).toPropertyWhenPresent("SERVICE_REQ", row::getSERVICE_REQ)
            .map(STATE).toPropertyWhenPresent("STATE", row::getSTATE)
            .map(CREATED_DT).toPropertyWhenPresent("CREATED_DT", row::getCREATED_DT)
            .map(CREATED_BY).toPropertyWhenPresent("CREATED_BY", row::getCREATED_BY)
            .map(UPDATED_DT).toPropertyWhenPresent("UPDATED_DT", row::getUPDATED_DT)
            .map(UPDATED_BY).toPropertyWhenPresent("UPDATED_BY", row::getUPDATED_BY)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default Optional<Role> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, role, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default List<Role> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, role, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default List<Role> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, role, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default Optional<Role> selectByPrimaryKey(Long ROLE_ID_) {
        return selectOne(c ->
            c.where(ROLE_ID, isEqualTo(ROLE_ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, role, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    static UpdateDSL<UpdateModel> updateAllColumns(Role row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(CODE).equalTo(row::getCODE)
                .set(NAME).equalTo(row::getNAME)
                .set(PRECEDENCE).equalTo(row::getPRECEDENCE)
                .set(CUSTOMER_REQ).equalTo(row::getCUSTOMER_REQ)
                .set(SERVICE_REQ).equalTo(row::getSERVICE_REQ)
                .set(STATE).equalTo(row::getSTATE)
                .set(CREATED_DT).equalTo(row::getCREATED_DT)
                .set(CREATED_BY).equalTo(row::getCREATED_BY)
                .set(UPDATED_DT).equalTo(row::getUPDATED_DT)
                .set(UPDATED_BY).equalTo(row::getUPDATED_BY);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(Role row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(CODE).equalToWhenPresent(row::getCODE)
                .set(NAME).equalToWhenPresent(row::getNAME)
                .set(PRECEDENCE).equalToWhenPresent(row::getPRECEDENCE)
                .set(CUSTOMER_REQ).equalToWhenPresent(row::getCUSTOMER_REQ)
                .set(SERVICE_REQ).equalToWhenPresent(row::getSERVICE_REQ)
                .set(STATE).equalToWhenPresent(row::getSTATE)
                .set(CREATED_DT).equalToWhenPresent(row::getCREATED_DT)
                .set(CREATED_BY).equalToWhenPresent(row::getCREATED_BY)
                .set(UPDATED_DT).equalToWhenPresent(row::getUPDATED_DT)
                .set(UPDATED_BY).equalToWhenPresent(row::getUPDATED_BY);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default int updateByPrimaryKey(Role row) {
        return update(c ->
            c.set(CODE).equalTo(row::getCODE)
            .set(NAME).equalTo(row::getNAME)
            .set(PRECEDENCE).equalTo(row::getPRECEDENCE)
            .set(CUSTOMER_REQ).equalTo(row::getCUSTOMER_REQ)
            .set(SERVICE_REQ).equalTo(row::getSERVICE_REQ)
            .set(STATE).equalTo(row::getSTATE)
            .set(CREATED_DT).equalTo(row::getCREATED_DT)
            .set(CREATED_BY).equalTo(row::getCREATED_BY)
            .set(UPDATED_DT).equalTo(row::getUPDATED_DT)
            .set(UPDATED_BY).equalTo(row::getUPDATED_BY)
            .where(ROLE_ID, isEqualTo(row::getROLE_ID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: ROLE")
    default int updateByPrimaryKeySelective(Role row) {
        return update(c ->
            c.set(CODE).equalToWhenPresent(row::getCODE)
            .set(NAME).equalToWhenPresent(row::getNAME)
            .set(PRECEDENCE).equalToWhenPresent(row::getPRECEDENCE)
            .set(CUSTOMER_REQ).equalToWhenPresent(row::getCUSTOMER_REQ)
            .set(SERVICE_REQ).equalToWhenPresent(row::getSERVICE_REQ)
            .set(STATE).equalToWhenPresent(row::getSTATE)
            .set(CREATED_DT).equalToWhenPresent(row::getCREATED_DT)
            .set(CREATED_BY).equalToWhenPresent(row::getCREATED_BY)
            .set(UPDATED_DT).equalToWhenPresent(row::getUPDATED_DT)
            .set(UPDATED_BY).equalToWhenPresent(row::getUPDATED_BY)
            .where(ROLE_ID, isEqualTo(row::getROLE_ID))
        );
    }
}