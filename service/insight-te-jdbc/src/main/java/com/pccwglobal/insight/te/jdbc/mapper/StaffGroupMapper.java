package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.StaffGroupDynamicSqlSupport.*;

import com.pccwglobal.insight.te.jdbc.mapper.StaffGroup;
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
public interface StaffGroupMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<StaffGroup>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    BasicColumn[] selectList = BasicColumn.columnList(loginName, groupID, budgetFrm, budgetTo, default_Appr, region, lastUpdatedBy, lastModifiedOn, pool, signedCo, costType, pool_RFQB, filter1);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="StaffGroupResult", value = {
        @Result(column="LoginName", property="loginName", jdbcType=JdbcType.VARCHAR),
        @Result(column="GroupID", property="groupID", jdbcType=JdbcType.VARCHAR),
        @Result(column="BudgetFrm", property="budgetFrm", jdbcType=JdbcType.DECIMAL),
        @Result(column="BudgetTo", property="budgetTo", jdbcType=JdbcType.DECIMAL),
        @Result(column="Default_Appr", property="default_Appr", jdbcType=JdbcType.INTEGER),
        @Result(column="Region", property="region", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastUpdatedBy", property="lastUpdatedBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastModifiedOn", property="lastModifiedOn", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="Pool", property="pool", jdbcType=JdbcType.SMALLINT),
        @Result(column="SignedCo", property="signedCo", jdbcType=JdbcType.INTEGER),
        @Result(column="CostType", property="costType", jdbcType=JdbcType.VARCHAR),
        @Result(column="Pool_RFQB", property="pool_RFQB", jdbcType=JdbcType.INTEGER),
        @Result(column="Filter1", property="filter1", jdbcType=JdbcType.VARCHAR)
    })
    List<StaffGroup> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("StaffGroupResult")
    Optional<StaffGroup> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, staffGroup, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, staffGroup, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default int insert(StaffGroup row) {
        return MyBatis3Utils.insert(this::insert, row, staffGroup, c ->
            c.map(loginName).toProperty("loginName")
            .map(groupID).toProperty("groupID")
            .map(budgetFrm).toProperty("budgetFrm")
            .map(budgetTo).toProperty("budgetTo")
            .map(default_Appr).toProperty("default_Appr")
            .map(region).toProperty("region")
            .map(lastUpdatedBy).toProperty("lastUpdatedBy")
            .map(lastModifiedOn).toProperty("lastModifiedOn")
            .map(pool).toProperty("pool")
            .map(signedCo).toProperty("signedCo")
            .map(costType).toProperty("costType")
            .map(pool_RFQB).toProperty("pool_RFQB")
            .map(filter1).toProperty("filter1")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default int insertMultiple(Collection<StaffGroup> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, staffGroup, c ->
            c.map(loginName).toProperty("loginName")
            .map(groupID).toProperty("groupID")
            .map(budgetFrm).toProperty("budgetFrm")
            .map(budgetTo).toProperty("budgetTo")
            .map(default_Appr).toProperty("default_Appr")
            .map(region).toProperty("region")
            .map(lastUpdatedBy).toProperty("lastUpdatedBy")
            .map(lastModifiedOn).toProperty("lastModifiedOn")
            .map(pool).toProperty("pool")
            .map(signedCo).toProperty("signedCo")
            .map(costType).toProperty("costType")
            .map(pool_RFQB).toProperty("pool_RFQB")
            .map(filter1).toProperty("filter1")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default int insertSelective(StaffGroup row) {
        return MyBatis3Utils.insert(this::insert, row, staffGroup, c ->
            c.map(loginName).toPropertyWhenPresent("loginName", row::getLoginName)
            .map(groupID).toPropertyWhenPresent("groupID", row::getGroupID)
            .map(budgetFrm).toPropertyWhenPresent("budgetFrm", row::getBudgetFrm)
            .map(budgetTo).toPropertyWhenPresent("budgetTo", row::getBudgetTo)
            .map(default_Appr).toPropertyWhenPresent("default_Appr", row::getDefault_Appr)
            .map(region).toPropertyWhenPresent("region", row::getRegion)
            .map(lastUpdatedBy).toPropertyWhenPresent("lastUpdatedBy", row::getLastUpdatedBy)
            .map(lastModifiedOn).toPropertyWhenPresent("lastModifiedOn", row::getLastModifiedOn)
            .map(pool).toPropertyWhenPresent("pool", row::getPool)
            .map(signedCo).toPropertyWhenPresent("signedCo", row::getSignedCo)
            .map(costType).toPropertyWhenPresent("costType", row::getCostType)
            .map(pool_RFQB).toPropertyWhenPresent("pool_RFQB", row::getPool_RFQB)
            .map(filter1).toPropertyWhenPresent("filter1", row::getFilter1)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default Optional<StaffGroup> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, staffGroup, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default List<StaffGroup> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, staffGroup, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default List<StaffGroup> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, staffGroup, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, staffGroup, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    static UpdateDSL<UpdateModel> updateAllColumns(StaffGroup row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(loginName).equalTo(row::getLoginName)
                .set(groupID).equalTo(row::getGroupID)
                .set(budgetFrm).equalTo(row::getBudgetFrm)
                .set(budgetTo).equalTo(row::getBudgetTo)
                .set(default_Appr).equalTo(row::getDefault_Appr)
                .set(region).equalTo(row::getRegion)
                .set(lastUpdatedBy).equalTo(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalTo(row::getLastModifiedOn)
                .set(pool).equalTo(row::getPool)
                .set(signedCo).equalTo(row::getSignedCo)
                .set(costType).equalTo(row::getCostType)
                .set(pool_RFQB).equalTo(row::getPool_RFQB)
                .set(filter1).equalTo(row::getFilter1);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(StaffGroup row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(loginName).equalToWhenPresent(row::getLoginName)
                .set(groupID).equalToWhenPresent(row::getGroupID)
                .set(budgetFrm).equalToWhenPresent(row::getBudgetFrm)
                .set(budgetTo).equalToWhenPresent(row::getBudgetTo)
                .set(default_Appr).equalToWhenPresent(row::getDefault_Appr)
                .set(region).equalToWhenPresent(row::getRegion)
                .set(lastUpdatedBy).equalToWhenPresent(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalToWhenPresent(row::getLastModifiedOn)
                .set(pool).equalToWhenPresent(row::getPool)
                .set(signedCo).equalToWhenPresent(row::getSignedCo)
                .set(costType).equalToWhenPresent(row::getCostType)
                .set(pool_RFQB).equalToWhenPresent(row::getPool_RFQB)
                .set(filter1).equalToWhenPresent(row::getFilter1);
    }
}