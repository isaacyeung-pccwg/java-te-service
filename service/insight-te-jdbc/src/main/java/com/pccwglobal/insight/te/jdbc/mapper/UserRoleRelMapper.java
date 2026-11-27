package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.UserRoleRelDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.UserRoleRel;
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
public interface UserRoleRelMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<UserRoleRel>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    BasicColumn[] selectList = BasicColumn.columnList(USER_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY, STATE);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="UserRoleRelResult", value = {
        @Result(column="USER_ID", property="USER_ID", jdbcType=JdbcType.BIGINT, id=true),
        @Result(column="ROLE_ID", property="ROLE_ID", jdbcType=JdbcType.BIGINT, id=true),
        @Result(column="CREATED_DT", property="CREATED_DT", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="CREATED_BY", property="CREATED_BY", jdbcType=JdbcType.VARCHAR),
        @Result(column="UPDATED_DT", property="UPDATED_DT", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="UPDATED_BY", property="UPDATED_BY", jdbcType=JdbcType.VARCHAR),
        @Result(column="STATE", property="STATE", jdbcType=JdbcType.VARCHAR)
    })
    List<UserRoleRel> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("UserRoleRelResult")
    Optional<UserRoleRel> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, userRoleRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, userRoleRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default int deleteByPrimaryKey(Long USER_ID_, Long ROLE_ID_) {
        return delete(c -> 
            c.where(USER_ID, isEqualTo(USER_ID_))
            .and(ROLE_ID, isEqualTo(ROLE_ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default int insert(UserRoleRel row) {
        return MyBatis3Utils.insert(this::insert, row, userRoleRel, c ->
            c.map(USER_ID).toProperty("USER_ID")
            .map(ROLE_ID).toProperty("ROLE_ID")
            .map(CREATED_DT).toProperty("CREATED_DT")
            .map(CREATED_BY).toProperty("CREATED_BY")
            .map(UPDATED_DT).toProperty("UPDATED_DT")
            .map(UPDATED_BY).toProperty("UPDATED_BY")
            .map(STATE).toProperty("STATE")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default int insertMultiple(Collection<UserRoleRel> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, userRoleRel, c ->
            c.map(USER_ID).toProperty("USER_ID")
            .map(ROLE_ID).toProperty("ROLE_ID")
            .map(CREATED_DT).toProperty("CREATED_DT")
            .map(CREATED_BY).toProperty("CREATED_BY")
            .map(UPDATED_DT).toProperty("UPDATED_DT")
            .map(UPDATED_BY).toProperty("UPDATED_BY")
            .map(STATE).toProperty("STATE")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default int insertSelective(UserRoleRel row) {
        return MyBatis3Utils.insert(this::insert, row, userRoleRel, c ->
            c.map(USER_ID).toPropertyWhenPresent("USER_ID", row::getUSER_ID)
            .map(ROLE_ID).toPropertyWhenPresent("ROLE_ID", row::getROLE_ID)
            .map(CREATED_DT).toPropertyWhenPresent("CREATED_DT", row::getCREATED_DT)
            .map(CREATED_BY).toPropertyWhenPresent("CREATED_BY", row::getCREATED_BY)
            .map(UPDATED_DT).toPropertyWhenPresent("UPDATED_DT", row::getUPDATED_DT)
            .map(UPDATED_BY).toPropertyWhenPresent("UPDATED_BY", row::getUPDATED_BY)
            .map(STATE).toPropertyWhenPresent("STATE", row::getSTATE)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default Optional<UserRoleRel> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, userRoleRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default List<UserRoleRel> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, userRoleRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default List<UserRoleRel> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, userRoleRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default Optional<UserRoleRel> selectByPrimaryKey(Long USER_ID_, Long ROLE_ID_) {
        return selectOne(c ->
            c.where(USER_ID, isEqualTo(USER_ID_))
            .and(ROLE_ID, isEqualTo(ROLE_ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, userRoleRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    static UpdateDSL<UpdateModel> updateAllColumns(UserRoleRel row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(USER_ID).equalTo(row::getUSER_ID)
                .set(ROLE_ID).equalTo(row::getROLE_ID)
                .set(CREATED_DT).equalTo(row::getCREATED_DT)
                .set(CREATED_BY).equalTo(row::getCREATED_BY)
                .set(UPDATED_DT).equalTo(row::getUPDATED_DT)
                .set(UPDATED_BY).equalTo(row::getUPDATED_BY)
                .set(STATE).equalTo(row::getSTATE);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: USER_ROLE_REL")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(UserRoleRel row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(USER_ID).equalToWhenPresent(row::getUSER_ID)
                .set(ROLE_ID).equalToWhenPresent(row::getROLE_ID)
                .set(CREATED_DT).equalToWhenPresent(row::getCREATED_DT)
                .set(CREATED_BY).equalToWhenPresent(row::getCREATED_BY)
                .set(UPDATED_DT).equalToWhenPresent(row::getUPDATED_DT)
                .set(UPDATED_BY).equalToWhenPresent(row::getUPDATED_BY)
                .set(STATE).equalToWhenPresent(row::getSTATE);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: USER_ROLE_REL")
    default int updateByPrimaryKey(UserRoleRel row) {
        return update(c ->
            c.set(CREATED_DT).equalTo(row::getCREATED_DT)
            .set(CREATED_BY).equalTo(row::getCREATED_BY)
            .set(UPDATED_DT).equalTo(row::getUPDATED_DT)
            .set(UPDATED_BY).equalTo(row::getUPDATED_BY)
            .set(STATE).equalTo(row::getSTATE)
            .where(USER_ID, isEqualTo(row::getUSER_ID))
            .and(ROLE_ID, isEqualTo(row::getROLE_ID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: USER_ROLE_REL")
    default int updateByPrimaryKeySelective(UserRoleRel row) {
        return update(c ->
            c.set(CREATED_DT).equalToWhenPresent(row::getCREATED_DT)
            .set(CREATED_BY).equalToWhenPresent(row::getCREATED_BY)
            .set(UPDATED_DT).equalToWhenPresent(row::getUPDATED_DT)
            .set(UPDATED_BY).equalToWhenPresent(row::getUPDATED_BY)
            .set(STATE).equalToWhenPresent(row::getSTATE)
            .where(USER_ID, isEqualTo(row::getUSER_ID))
            .and(ROLE_ID, isEqualTo(row::getROLE_ID))
        );
    }
}