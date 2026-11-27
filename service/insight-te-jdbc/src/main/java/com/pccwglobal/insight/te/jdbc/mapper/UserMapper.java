package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.UserDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.User;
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
public interface UserMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    BasicColumn[] selectList = BasicColumn.columnList(USER_ID, LOGIN_NAME, PWD_RESET, EMAIL, NAME, STATE, ALLOW_CONCURRENT_LOGIN, PREFERRED_LOCALE, LOGIN_ATTEMPT, HOMEPAGE, LAST_SYSTEM_READ_TIME, LAST_USER_READ_TIME, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.USER_ID", before=false, resultType=Long.class)
    int insert(InsertStatementProvider<User> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="UserResult", value = {
        @Result(column="USER_ID", property="USER_ID", jdbcType=JdbcType.BIGINT, id=true),
        @Result(column="LOGIN_NAME", property="LOGIN_NAME", jdbcType=JdbcType.VARCHAR),
        @Result(column="PWD_RESET", property="PWD_RESET", jdbcType=JdbcType.BIT),
        @Result(column="EMAIL", property="EMAIL", jdbcType=JdbcType.VARCHAR),
        @Result(column="NAME", property="NAME", jdbcType=JdbcType.VARCHAR),
        @Result(column="STATE", property="STATE", jdbcType=JdbcType.VARCHAR),
        @Result(column="ALLOW_CONCURRENT_LOGIN", property="ALLOW_CONCURRENT_LOGIN", jdbcType=JdbcType.DECIMAL),
        @Result(column="PREFERRED_LOCALE", property="PREFERRED_LOCALE", jdbcType=JdbcType.BIGINT),
        @Result(column="LOGIN_ATTEMPT", property="LOGIN_ATTEMPT", jdbcType=JdbcType.INTEGER),
        @Result(column="HOMEPAGE", property="HOMEPAGE", jdbcType=JdbcType.VARCHAR),
        @Result(column="LAST_SYSTEM_READ_TIME", property="LAST_SYSTEM_READ_TIME", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="LAST_USER_READ_TIME", property="LAST_USER_READ_TIME", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="CREATED_DT", property="CREATED_DT", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="CREATED_BY", property="CREATED_BY", jdbcType=JdbcType.VARCHAR),
        @Result(column="UPDATED_DT", property="UPDATED_DT", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="UPDATED_BY", property="UPDATED_BY", jdbcType=JdbcType.VARCHAR)
    })
    List<User> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("UserResult")
    Optional<User> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, user, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, user, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default int deleteByPrimaryKey(Long USER_ID_) {
        return delete(c -> 
            c.where(USER_ID, isEqualTo(USER_ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default int insert(User row) {
        return MyBatis3Utils.insert(this::insert, row, user, c ->
            c.map(LOGIN_NAME).toProperty("LOGIN_NAME")
            .map(PWD_RESET).toProperty("PWD_RESET")
            .map(EMAIL).toProperty("EMAIL")
            .map(NAME).toProperty("NAME")
            .map(STATE).toProperty("STATE")
            .map(ALLOW_CONCURRENT_LOGIN).toProperty("ALLOW_CONCURRENT_LOGIN")
            .map(PREFERRED_LOCALE).toProperty("PREFERRED_LOCALE")
            .map(LOGIN_ATTEMPT).toProperty("LOGIN_ATTEMPT")
            .map(HOMEPAGE).toProperty("HOMEPAGE")
            .map(LAST_SYSTEM_READ_TIME).toProperty("LAST_SYSTEM_READ_TIME")
            .map(LAST_USER_READ_TIME).toProperty("LAST_USER_READ_TIME")
            .map(CREATED_DT).toProperty("CREATED_DT")
            .map(CREATED_BY).toProperty("CREATED_BY")
            .map(UPDATED_DT).toProperty("UPDATED_DT")
            .map(UPDATED_BY).toProperty("UPDATED_BY")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default int insertSelective(User row) {
        return MyBatis3Utils.insert(this::insert, row, user, c ->
            c.map(LOGIN_NAME).toPropertyWhenPresent("LOGIN_NAME", row::getLOGIN_NAME)
            .map(PWD_RESET).toPropertyWhenPresent("PWD_RESET", row::getPWD_RESET)
            .map(EMAIL).toPropertyWhenPresent("EMAIL", row::getEMAIL)
            .map(NAME).toPropertyWhenPresent("NAME", row::getNAME)
            .map(STATE).toPropertyWhenPresent("STATE", row::getSTATE)
            .map(ALLOW_CONCURRENT_LOGIN).toPropertyWhenPresent("ALLOW_CONCURRENT_LOGIN", row::getALLOW_CONCURRENT_LOGIN)
            .map(PREFERRED_LOCALE).toPropertyWhenPresent("PREFERRED_LOCALE", row::getPREFERRED_LOCALE)
            .map(LOGIN_ATTEMPT).toPropertyWhenPresent("LOGIN_ATTEMPT", row::getLOGIN_ATTEMPT)
            .map(HOMEPAGE).toPropertyWhenPresent("HOMEPAGE", row::getHOMEPAGE)
            .map(LAST_SYSTEM_READ_TIME).toPropertyWhenPresent("LAST_SYSTEM_READ_TIME", row::getLAST_SYSTEM_READ_TIME)
            .map(LAST_USER_READ_TIME).toPropertyWhenPresent("LAST_USER_READ_TIME", row::getLAST_USER_READ_TIME)
            .map(CREATED_DT).toPropertyWhenPresent("CREATED_DT", row::getCREATED_DT)
            .map(CREATED_BY).toPropertyWhenPresent("CREATED_BY", row::getCREATED_BY)
            .map(UPDATED_DT).toPropertyWhenPresent("UPDATED_DT", row::getUPDATED_DT)
            .map(UPDATED_BY).toPropertyWhenPresent("UPDATED_BY", row::getUPDATED_BY)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default Optional<User> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, user, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default List<User> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, user, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default List<User> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, user, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default Optional<User> selectByPrimaryKey(Long USER_ID_) {
        return selectOne(c ->
            c.where(USER_ID, isEqualTo(USER_ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, user, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    static UpdateDSL<UpdateModel> updateAllColumns(User row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(LOGIN_NAME).equalTo(row::getLOGIN_NAME)
                .set(PWD_RESET).equalTo(row::getPWD_RESET)
                .set(EMAIL).equalTo(row::getEMAIL)
                .set(NAME).equalTo(row::getNAME)
                .set(STATE).equalTo(row::getSTATE)
                .set(ALLOW_CONCURRENT_LOGIN).equalTo(row::getALLOW_CONCURRENT_LOGIN)
                .set(PREFERRED_LOCALE).equalTo(row::getPREFERRED_LOCALE)
                .set(LOGIN_ATTEMPT).equalTo(row::getLOGIN_ATTEMPT)
                .set(HOMEPAGE).equalTo(row::getHOMEPAGE)
                .set(LAST_SYSTEM_READ_TIME).equalTo(row::getLAST_SYSTEM_READ_TIME)
                .set(LAST_USER_READ_TIME).equalTo(row::getLAST_USER_READ_TIME)
                .set(CREATED_DT).equalTo(row::getCREATED_DT)
                .set(CREATED_BY).equalTo(row::getCREATED_BY)
                .set(UPDATED_DT).equalTo(row::getUPDATED_DT)
                .set(UPDATED_BY).equalTo(row::getUPDATED_BY);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(User row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(LOGIN_NAME).equalToWhenPresent(row::getLOGIN_NAME)
                .set(PWD_RESET).equalToWhenPresent(row::getPWD_RESET)
                .set(EMAIL).equalToWhenPresent(row::getEMAIL)
                .set(NAME).equalToWhenPresent(row::getNAME)
                .set(STATE).equalToWhenPresent(row::getSTATE)
                .set(ALLOW_CONCURRENT_LOGIN).equalToWhenPresent(row::getALLOW_CONCURRENT_LOGIN)
                .set(PREFERRED_LOCALE).equalToWhenPresent(row::getPREFERRED_LOCALE)
                .set(LOGIN_ATTEMPT).equalToWhenPresent(row::getLOGIN_ATTEMPT)
                .set(HOMEPAGE).equalToWhenPresent(row::getHOMEPAGE)
                .set(LAST_SYSTEM_READ_TIME).equalToWhenPresent(row::getLAST_SYSTEM_READ_TIME)
                .set(LAST_USER_READ_TIME).equalToWhenPresent(row::getLAST_USER_READ_TIME)
                .set(CREATED_DT).equalToWhenPresent(row::getCREATED_DT)
                .set(CREATED_BY).equalToWhenPresent(row::getCREATED_BY)
                .set(UPDATED_DT).equalToWhenPresent(row::getUPDATED_DT)
                .set(UPDATED_BY).equalToWhenPresent(row::getUPDATED_BY);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default int updateByPrimaryKey(User row) {
        return update(c ->
            c.set(LOGIN_NAME).equalTo(row::getLOGIN_NAME)
            .set(PWD_RESET).equalTo(row::getPWD_RESET)
            .set(EMAIL).equalTo(row::getEMAIL)
            .set(NAME).equalTo(row::getNAME)
            .set(STATE).equalTo(row::getSTATE)
            .set(ALLOW_CONCURRENT_LOGIN).equalTo(row::getALLOW_CONCURRENT_LOGIN)
            .set(PREFERRED_LOCALE).equalTo(row::getPREFERRED_LOCALE)
            .set(LOGIN_ATTEMPT).equalTo(row::getLOGIN_ATTEMPT)
            .set(HOMEPAGE).equalTo(row::getHOMEPAGE)
            .set(LAST_SYSTEM_READ_TIME).equalTo(row::getLAST_SYSTEM_READ_TIME)
            .set(LAST_USER_READ_TIME).equalTo(row::getLAST_USER_READ_TIME)
            .set(CREATED_DT).equalTo(row::getCREATED_DT)
            .set(CREATED_BY).equalTo(row::getCREATED_BY)
            .set(UPDATED_DT).equalTo(row::getUPDATED_DT)
            .set(UPDATED_BY).equalTo(row::getUPDATED_BY)
            .where(USER_ID, isEqualTo(row::getUSER_ID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    default int updateByPrimaryKeySelective(User row) {
        return update(c ->
            c.set(LOGIN_NAME).equalToWhenPresent(row::getLOGIN_NAME)
            .set(PWD_RESET).equalToWhenPresent(row::getPWD_RESET)
            .set(EMAIL).equalToWhenPresent(row::getEMAIL)
            .set(NAME).equalToWhenPresent(row::getNAME)
            .set(STATE).equalToWhenPresent(row::getSTATE)
            .set(ALLOW_CONCURRENT_LOGIN).equalToWhenPresent(row::getALLOW_CONCURRENT_LOGIN)
            .set(PREFERRED_LOCALE).equalToWhenPresent(row::getPREFERRED_LOCALE)
            .set(LOGIN_ATTEMPT).equalToWhenPresent(row::getLOGIN_ATTEMPT)
            .set(HOMEPAGE).equalToWhenPresent(row::getHOMEPAGE)
            .set(LAST_SYSTEM_READ_TIME).equalToWhenPresent(row::getLAST_SYSTEM_READ_TIME)
            .set(LAST_USER_READ_TIME).equalToWhenPresent(row::getLAST_USER_READ_TIME)
            .set(CREATED_DT).equalToWhenPresent(row::getCREATED_DT)
            .set(CREATED_BY).equalToWhenPresent(row::getCREATED_BY)
            .set(UPDATED_DT).equalToWhenPresent(row::getUPDATED_DT)
            .set(UPDATED_BY).equalToWhenPresent(row::getUPDATED_BY)
            .where(USER_ID, isEqualTo(row::getUSER_ID))
        );
    }
}