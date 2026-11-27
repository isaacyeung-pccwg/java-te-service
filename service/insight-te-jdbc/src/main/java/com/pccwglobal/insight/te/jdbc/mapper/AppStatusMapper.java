package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.AppStatusDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.AppStatus;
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
public interface AppStatusMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.725+08:00", comments="Source Table: tblAppStatus")
    BasicColumn[] selectList = BasicColumn.columnList(ID, statusName);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.718+08:00", comments="Source Table: tblAppStatus")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=String.class)
    int insert(InsertStatementProvider<AppStatus> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.722+08:00", comments="Source Table: tblAppStatus")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="AppStatusResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.CHAR, id=true),
        @Result(column="StatusName", property="statusName", jdbcType=JdbcType.CHAR)
    })
    List<AppStatus> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.722+08:00", comments="Source Table: tblAppStatus")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("AppStatusResult")
    Optional<AppStatus> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.723+08:00", comments="Source Table: tblAppStatus")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, appStatus, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.723+08:00", comments="Source Table: tblAppStatus")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, appStatus, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.723+08:00", comments="Source Table: tblAppStatus")
    default int deleteByPrimaryKey(String ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.723+08:00", comments="Source Table: tblAppStatus")
    default int insert(AppStatus row) {
        return MyBatis3Utils.insert(this::insert, row, appStatus, c ->
            c.map(statusName).toProperty("statusName")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.724+08:00", comments="Source Table: tblAppStatus")
    default int insertSelective(AppStatus row) {
        return MyBatis3Utils.insert(this::insert, row, appStatus, c ->
            c.map(statusName).toPropertyWhenPresent("statusName", row::getStatusName)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.726+08:00", comments="Source Table: tblAppStatus")
    default Optional<AppStatus> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, appStatus, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.726+08:00", comments="Source Table: tblAppStatus")
    default List<AppStatus> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, appStatus, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.726+08:00", comments="Source Table: tblAppStatus")
    default List<AppStatus> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, appStatus, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.727+08:00", comments="Source Table: tblAppStatus")
    default Optional<AppStatus> selectByPrimaryKey(String ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.727+08:00", comments="Source Table: tblAppStatus")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, appStatus, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.727+08:00", comments="Source Table: tblAppStatus")
    static UpdateDSL<UpdateModel> updateAllColumns(AppStatus row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(statusName).equalTo(row::getStatusName);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.727+08:00", comments="Source Table: tblAppStatus")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(AppStatus row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(statusName).equalToWhenPresent(row::getStatusName);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.728+08:00", comments="Source Table: tblAppStatus")
    default int updateByPrimaryKey(AppStatus row) {
        return update(c ->
            c.set(statusName).equalTo(row::getStatusName)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.729+08:00", comments="Source Table: tblAppStatus")
    default int updateByPrimaryKeySelective(AppStatus row) {
        return update(c ->
            c.set(statusName).equalToWhenPresent(row::getStatusName)
            .where(ID, isEqualTo(row::getID))
        );
    }
}