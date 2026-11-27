package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.ReportingLevelDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.ReportingLevel;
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
public interface ReportingLevelMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<ReportingLevel>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    BasicColumn[] selectList = BasicColumn.columnList(loginName, supervisor, department, deptDetails, staffRegionID, primarySolutionOwner, bidManager, lastUpdatedBy, lastModifiedOn);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="ReportingLevelResult", value = {
        @Result(column="LoginName", property="loginName", jdbcType=JdbcType.VARCHAR, id=true),
        @Result(column="Supervisor", property="supervisor", jdbcType=JdbcType.VARCHAR),
        @Result(column="Department", property="department", jdbcType=JdbcType.CHAR),
        @Result(column="DeptDetails", property="deptDetails", jdbcType=JdbcType.CHAR),
        @Result(column="StaffRegionID", property="staffRegionID", jdbcType=JdbcType.VARCHAR),
        @Result(column="PrimarySolutionOwner", property="primarySolutionOwner", jdbcType=JdbcType.VARCHAR),
        @Result(column="BidManager", property="bidManager", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastUpdatedBy", property="lastUpdatedBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastModifiedOn", property="lastModifiedOn", jdbcType=JdbcType.TIMESTAMP)
    })
    List<ReportingLevel> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("ReportingLevelResult")
    Optional<ReportingLevel> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, reportingLevel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, reportingLevel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int deleteByPrimaryKey(String loginName_) {
        return delete(c -> 
            c.where(loginName, isEqualTo(loginName_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int insert(ReportingLevel row) {
        return MyBatis3Utils.insert(this::insert, row, reportingLevel, c ->
            c.map(loginName).toProperty("loginName")
            .map(supervisor).toProperty("supervisor")
            .map(department).toProperty("department")
            .map(deptDetails).toProperty("deptDetails")
            .map(staffRegionID).toProperty("staffRegionID")
            .map(primarySolutionOwner).toProperty("primarySolutionOwner")
            .map(bidManager).toProperty("bidManager")
            .map(lastUpdatedBy).toProperty("lastUpdatedBy")
            .map(lastModifiedOn).toProperty("lastModifiedOn")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int insertMultiple(Collection<ReportingLevel> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, reportingLevel, c ->
            c.map(loginName).toProperty("loginName")
            .map(supervisor).toProperty("supervisor")
            .map(department).toProperty("department")
            .map(deptDetails).toProperty("deptDetails")
            .map(staffRegionID).toProperty("staffRegionID")
            .map(primarySolutionOwner).toProperty("primarySolutionOwner")
            .map(bidManager).toProperty("bidManager")
            .map(lastUpdatedBy).toProperty("lastUpdatedBy")
            .map(lastModifiedOn).toProperty("lastModifiedOn")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int insertSelective(ReportingLevel row) {
        return MyBatis3Utils.insert(this::insert, row, reportingLevel, c ->
            c.map(loginName).toPropertyWhenPresent("loginName", row::getLoginName)
            .map(supervisor).toPropertyWhenPresent("supervisor", row::getSupervisor)
            .map(department).toPropertyWhenPresent("department", row::getDepartment)
            .map(deptDetails).toPropertyWhenPresent("deptDetails", row::getDeptDetails)
            .map(staffRegionID).toPropertyWhenPresent("staffRegionID", row::getStaffRegionID)
            .map(primarySolutionOwner).toPropertyWhenPresent("primarySolutionOwner", row::getPrimarySolutionOwner)
            .map(bidManager).toPropertyWhenPresent("bidManager", row::getBidManager)
            .map(lastUpdatedBy).toPropertyWhenPresent("lastUpdatedBy", row::getLastUpdatedBy)
            .map(lastModifiedOn).toPropertyWhenPresent("lastModifiedOn", row::getLastModifiedOn)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default Optional<ReportingLevel> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, reportingLevel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default List<ReportingLevel> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, reportingLevel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default List<ReportingLevel> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, reportingLevel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default Optional<ReportingLevel> selectByPrimaryKey(String loginName_) {
        return selectOne(c ->
            c.where(loginName, isEqualTo(loginName_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, reportingLevel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    static UpdateDSL<UpdateModel> updateAllColumns(ReportingLevel row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(loginName).equalTo(row::getLoginName)
                .set(supervisor).equalTo(row::getSupervisor)
                .set(department).equalTo(row::getDepartment)
                .set(deptDetails).equalTo(row::getDeptDetails)
                .set(staffRegionID).equalTo(row::getStaffRegionID)
                .set(primarySolutionOwner).equalTo(row::getPrimarySolutionOwner)
                .set(bidManager).equalTo(row::getBidManager)
                .set(lastUpdatedBy).equalTo(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalTo(row::getLastModifiedOn);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(ReportingLevel row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(loginName).equalToWhenPresent(row::getLoginName)
                .set(supervisor).equalToWhenPresent(row::getSupervisor)
                .set(department).equalToWhenPresent(row::getDepartment)
                .set(deptDetails).equalToWhenPresent(row::getDeptDetails)
                .set(staffRegionID).equalToWhenPresent(row::getStaffRegionID)
                .set(primarySolutionOwner).equalToWhenPresent(row::getPrimarySolutionOwner)
                .set(bidManager).equalToWhenPresent(row::getBidManager)
                .set(lastUpdatedBy).equalToWhenPresent(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalToWhenPresent(row::getLastModifiedOn);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int updateByPrimaryKey(ReportingLevel row) {
        return update(c ->
            c.set(supervisor).equalTo(row::getSupervisor)
            .set(department).equalTo(row::getDepartment)
            .set(deptDetails).equalTo(row::getDeptDetails)
            .set(staffRegionID).equalTo(row::getStaffRegionID)
            .set(primarySolutionOwner).equalTo(row::getPrimarySolutionOwner)
            .set(bidManager).equalTo(row::getBidManager)
            .set(lastUpdatedBy).equalTo(row::getLastUpdatedBy)
            .set(lastModifiedOn).equalTo(row::getLastModifiedOn)
            .where(loginName, isEqualTo(row::getLoginName))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblReportingLevel")
    default int updateByPrimaryKeySelective(ReportingLevel row) {
        return update(c ->
            c.set(supervisor).equalToWhenPresent(row::getSupervisor)
            .set(department).equalToWhenPresent(row::getDepartment)
            .set(deptDetails).equalToWhenPresent(row::getDeptDetails)
            .set(staffRegionID).equalToWhenPresent(row::getStaffRegionID)
            .set(primarySolutionOwner).equalToWhenPresent(row::getPrimarySolutionOwner)
            .set(bidManager).equalToWhenPresent(row::getBidManager)
            .set(lastUpdatedBy).equalToWhenPresent(row::getLastUpdatedBy)
            .set(lastModifiedOn).equalToWhenPresent(row::getLastModifiedOn)
            .where(loginName, isEqualTo(row::getLoginName))
        );
    }
}