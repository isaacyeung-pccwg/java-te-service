package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.BRBudgetDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.BRBudget;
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
public interface BRBudgetMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    BasicColumn[] selectList = BasicColumn.columnList(ID, salesProjectID, projectNum, projectName, description, justification, impactDesc, projectTargetRFS, requestedCapEx, approvedCapEx, spentCapEx, allocatedCapEx, requestedOpEx, approvedOpEx, spentOpEx, allocatedOpEx, currentStep, BRStatus, projectManager, projectInitiator, projectSponsor, createUser, createDate, lastUpdUser, lastUpdDate, originalBRNo, OTNo, continueFlag, masterBR, urgentFlag, isEGGenerated, EGGeneratedUser, EGGeneratedDate, priorityJustification);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<BRBudget> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="BRBudgetResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="SalesProjectID", property="salesProjectID", jdbcType=JdbcType.VARCHAR),
        @Result(column="ProjectNum", property="projectNum", jdbcType=JdbcType.VARCHAR),
        @Result(column="ProjectName", property="projectName", jdbcType=JdbcType.VARCHAR),
        @Result(column="Description", property="description", jdbcType=JdbcType.VARCHAR),
        @Result(column="Justification", property="justification", jdbcType=JdbcType.VARCHAR),
        @Result(column="ImpactDesc", property="impactDesc", jdbcType=JdbcType.VARCHAR),
        @Result(column="ProjectTargetRFS", property="projectTargetRFS", jdbcType=JdbcType.DATE),
        @Result(column="RequestedCapEx", property="requestedCapEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="ApprovedCapEx", property="approvedCapEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="SpentCapEx", property="spentCapEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="AllocatedCapEx", property="allocatedCapEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="RequestedOpEx", property="requestedOpEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="ApprovedOpEx", property="approvedOpEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="SpentOpEx", property="spentOpEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="AllocatedOpEx", property="allocatedOpEx", jdbcType=JdbcType.DECIMAL),
        @Result(column="CurrentStep", property="currentStep", jdbcType=JdbcType.INTEGER),
        @Result(column="BRStatus", property="BRStatus", jdbcType=JdbcType.VARCHAR),
        @Result(column="ProjectManager", property="projectManager", jdbcType=JdbcType.VARCHAR),
        @Result(column="ProjectInitiator", property="projectInitiator", jdbcType=JdbcType.VARCHAR),
        @Result(column="ProjectSponsor", property="projectSponsor", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateUser", property="createUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateDate", property="createDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="LastUpdUser", property="lastUpdUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastUpdDate", property="lastUpdDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="OriginalBRNo", property="originalBRNo", jdbcType=JdbcType.INTEGER),
        @Result(column="OTNo", property="OTNo", jdbcType=JdbcType.INTEGER),
        @Result(column="ContinueFlag", property="continueFlag", jdbcType=JdbcType.INTEGER),
        @Result(column="MasterBR", property="masterBR", jdbcType=JdbcType.INTEGER),
        @Result(column="UrgentFlag", property="urgentFlag", jdbcType=JdbcType.INTEGER),
        @Result(column="isEGGenerated", property="isEGGenerated", jdbcType=JdbcType.INTEGER),
        @Result(column="EGGeneratedUser", property="EGGeneratedUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="EGGeneratedDate", property="EGGeneratedDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="PriorityJustification", property="priorityJustification", jdbcType=JdbcType.LONGVARCHAR)
    })
    List<BRBudget> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("BRBudgetResult")
    Optional<BRBudget> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, BRBudget, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, BRBudget, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default int insert(BRBudget row) {
        return MyBatis3Utils.insert(this::insert, row, BRBudget, c ->
            c.map(salesProjectID).toProperty("salesProjectID")
            .map(projectNum).toProperty("projectNum")
            .map(projectName).toProperty("projectName")
            .map(description).toProperty("description")
            .map(justification).toProperty("justification")
            .map(impactDesc).toProperty("impactDesc")
            .map(projectTargetRFS).toProperty("projectTargetRFS")
            .map(requestedCapEx).toProperty("requestedCapEx")
            .map(approvedCapEx).toProperty("approvedCapEx")
            .map(spentCapEx).toProperty("spentCapEx")
            .map(allocatedCapEx).toProperty("allocatedCapEx")
            .map(requestedOpEx).toProperty("requestedOpEx")
            .map(approvedOpEx).toProperty("approvedOpEx")
            .map(spentOpEx).toProperty("spentOpEx")
            .map(allocatedOpEx).toProperty("allocatedOpEx")
            .map(currentStep).toProperty("currentStep")
            .map(BRStatus).toProperty("BRStatus")
            .map(projectManager).toProperty("projectManager")
            .map(projectInitiator).toProperty("projectInitiator")
            .map(projectSponsor).toProperty("projectSponsor")
            .map(createUser).toProperty("createUser")
            .map(createDate).toProperty("createDate")
            .map(lastUpdUser).toProperty("lastUpdUser")
            .map(lastUpdDate).toProperty("lastUpdDate")
            .map(originalBRNo).toProperty("originalBRNo")
            .map(OTNo).toProperty("OTNo")
            .map(continueFlag).toProperty("continueFlag")
            .map(masterBR).toProperty("masterBR")
            .map(urgentFlag).toProperty("urgentFlag")
            .map(isEGGenerated).toProperty("isEGGenerated")
            .map(EGGeneratedUser).toProperty("EGGeneratedUser")
            .map(EGGeneratedDate).toProperty("EGGeneratedDate")
            .map(priorityJustification).toProperty("priorityJustification")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default int insertSelective(BRBudget row) {
        return MyBatis3Utils.insert(this::insert, row, BRBudget, c ->
            c.map(salesProjectID).toPropertyWhenPresent("salesProjectID", row::getSalesProjectID)
            .map(projectNum).toPropertyWhenPresent("projectNum", row::getProjectNum)
            .map(projectName).toPropertyWhenPresent("projectName", row::getProjectName)
            .map(description).toPropertyWhenPresent("description", row::getDescription)
            .map(justification).toPropertyWhenPresent("justification", row::getJustification)
            .map(impactDesc).toPropertyWhenPresent("impactDesc", row::getImpactDesc)
            .map(projectTargetRFS).toPropertyWhenPresent("projectTargetRFS", row::getProjectTargetRFS)
            .map(requestedCapEx).toPropertyWhenPresent("requestedCapEx", row::getRequestedCapEx)
            .map(approvedCapEx).toPropertyWhenPresent("approvedCapEx", row::getApprovedCapEx)
            .map(spentCapEx).toPropertyWhenPresent("spentCapEx", row::getSpentCapEx)
            .map(allocatedCapEx).toPropertyWhenPresent("allocatedCapEx", row::getAllocatedCapEx)
            .map(requestedOpEx).toPropertyWhenPresent("requestedOpEx", row::getRequestedOpEx)
            .map(approvedOpEx).toPropertyWhenPresent("approvedOpEx", row::getApprovedOpEx)
            .map(spentOpEx).toPropertyWhenPresent("spentOpEx", row::getSpentOpEx)
            .map(allocatedOpEx).toPropertyWhenPresent("allocatedOpEx", row::getAllocatedOpEx)
            .map(currentStep).toPropertyWhenPresent("currentStep", row::getCurrentStep)
            .map(BRStatus).toPropertyWhenPresent("BRStatus", row::getBRStatus)
            .map(projectManager).toPropertyWhenPresent("projectManager", row::getProjectManager)
            .map(projectInitiator).toPropertyWhenPresent("projectInitiator", row::getProjectInitiator)
            .map(projectSponsor).toPropertyWhenPresent("projectSponsor", row::getProjectSponsor)
            .map(createUser).toPropertyWhenPresent("createUser", row::getCreateUser)
            .map(createDate).toPropertyWhenPresent("createDate", row::getCreateDate)
            .map(lastUpdUser).toPropertyWhenPresent("lastUpdUser", row::getLastUpdUser)
            .map(lastUpdDate).toPropertyWhenPresent("lastUpdDate", row::getLastUpdDate)
            .map(originalBRNo).toPropertyWhenPresent("originalBRNo", row::getOriginalBRNo)
            .map(OTNo).toPropertyWhenPresent("OTNo", row::getOTNo)
            .map(continueFlag).toPropertyWhenPresent("continueFlag", row::getContinueFlag)
            .map(masterBR).toPropertyWhenPresent("masterBR", row::getMasterBR)
            .map(urgentFlag).toPropertyWhenPresent("urgentFlag", row::getUrgentFlag)
            .map(isEGGenerated).toPropertyWhenPresent("isEGGenerated", row::getIsEGGenerated)
            .map(EGGeneratedUser).toPropertyWhenPresent("EGGeneratedUser", row::getEGGeneratedUser)
            .map(EGGeneratedDate).toPropertyWhenPresent("EGGeneratedDate", row::getEGGeneratedDate)
            .map(priorityJustification).toPropertyWhenPresent("priorityJustification", row::getPriorityJustification)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default Optional<BRBudget> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, BRBudget, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default List<BRBudget> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, BRBudget, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default List<BRBudget> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, BRBudget, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default Optional<BRBudget> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, BRBudget, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    static UpdateDSL<UpdateModel> updateAllColumns(BRBudget row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(salesProjectID).equalTo(row::getSalesProjectID)
                .set(projectNum).equalTo(row::getProjectNum)
                .set(projectName).equalTo(row::getProjectName)
                .set(description).equalTo(row::getDescription)
                .set(justification).equalTo(row::getJustification)
                .set(impactDesc).equalTo(row::getImpactDesc)
                .set(projectTargetRFS).equalTo(row::getProjectTargetRFS)
                .set(requestedCapEx).equalTo(row::getRequestedCapEx)
                .set(approvedCapEx).equalTo(row::getApprovedCapEx)
                .set(spentCapEx).equalTo(row::getSpentCapEx)
                .set(allocatedCapEx).equalTo(row::getAllocatedCapEx)
                .set(requestedOpEx).equalTo(row::getRequestedOpEx)
                .set(approvedOpEx).equalTo(row::getApprovedOpEx)
                .set(spentOpEx).equalTo(row::getSpentOpEx)
                .set(allocatedOpEx).equalTo(row::getAllocatedOpEx)
                .set(currentStep).equalTo(row::getCurrentStep)
                .set(BRStatus).equalTo(row::getBRStatus)
                .set(projectManager).equalTo(row::getProjectManager)
                .set(projectInitiator).equalTo(row::getProjectInitiator)
                .set(projectSponsor).equalTo(row::getProjectSponsor)
                .set(createUser).equalTo(row::getCreateUser)
                .set(createDate).equalTo(row::getCreateDate)
                .set(lastUpdUser).equalTo(row::getLastUpdUser)
                .set(lastUpdDate).equalTo(row::getLastUpdDate)
                .set(originalBRNo).equalTo(row::getOriginalBRNo)
                .set(OTNo).equalTo(row::getOTNo)
                .set(continueFlag).equalTo(row::getContinueFlag)
                .set(masterBR).equalTo(row::getMasterBR)
                .set(urgentFlag).equalTo(row::getUrgentFlag)
                .set(isEGGenerated).equalTo(row::getIsEGGenerated)
                .set(EGGeneratedUser).equalTo(row::getEGGeneratedUser)
                .set(EGGeneratedDate).equalTo(row::getEGGeneratedDate)
                .set(priorityJustification).equalTo(row::getPriorityJustification);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(BRBudget row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(salesProjectID).equalToWhenPresent(row::getSalesProjectID)
                .set(projectNum).equalToWhenPresent(row::getProjectNum)
                .set(projectName).equalToWhenPresent(row::getProjectName)
                .set(description).equalToWhenPresent(row::getDescription)
                .set(justification).equalToWhenPresent(row::getJustification)
                .set(impactDesc).equalToWhenPresent(row::getImpactDesc)
                .set(projectTargetRFS).equalToWhenPresent(row::getProjectTargetRFS)
                .set(requestedCapEx).equalToWhenPresent(row::getRequestedCapEx)
                .set(approvedCapEx).equalToWhenPresent(row::getApprovedCapEx)
                .set(spentCapEx).equalToWhenPresent(row::getSpentCapEx)
                .set(allocatedCapEx).equalToWhenPresent(row::getAllocatedCapEx)
                .set(requestedOpEx).equalToWhenPresent(row::getRequestedOpEx)
                .set(approvedOpEx).equalToWhenPresent(row::getApprovedOpEx)
                .set(spentOpEx).equalToWhenPresent(row::getSpentOpEx)
                .set(allocatedOpEx).equalToWhenPresent(row::getAllocatedOpEx)
                .set(currentStep).equalToWhenPresent(row::getCurrentStep)
                .set(BRStatus).equalToWhenPresent(row::getBRStatus)
                .set(projectManager).equalToWhenPresent(row::getProjectManager)
                .set(projectInitiator).equalToWhenPresent(row::getProjectInitiator)
                .set(projectSponsor).equalToWhenPresent(row::getProjectSponsor)
                .set(createUser).equalToWhenPresent(row::getCreateUser)
                .set(createDate).equalToWhenPresent(row::getCreateDate)
                .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser)
                .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
                .set(originalBRNo).equalToWhenPresent(row::getOriginalBRNo)
                .set(OTNo).equalToWhenPresent(row::getOTNo)
                .set(continueFlag).equalToWhenPresent(row::getContinueFlag)
                .set(masterBR).equalToWhenPresent(row::getMasterBR)
                .set(urgentFlag).equalToWhenPresent(row::getUrgentFlag)
                .set(isEGGenerated).equalToWhenPresent(row::getIsEGGenerated)
                .set(EGGeneratedUser).equalToWhenPresent(row::getEGGeneratedUser)
                .set(EGGeneratedDate).equalToWhenPresent(row::getEGGeneratedDate)
                .set(priorityJustification).equalToWhenPresent(row::getPriorityJustification);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default int updateByPrimaryKey(BRBudget row) {
        return update(c ->
            c.set(salesProjectID).equalTo(row::getSalesProjectID)
            .set(projectNum).equalTo(row::getProjectNum)
            .set(projectName).equalTo(row::getProjectName)
            .set(description).equalTo(row::getDescription)
            .set(justification).equalTo(row::getJustification)
            .set(impactDesc).equalTo(row::getImpactDesc)
            .set(projectTargetRFS).equalTo(row::getProjectTargetRFS)
            .set(requestedCapEx).equalTo(row::getRequestedCapEx)
            .set(approvedCapEx).equalTo(row::getApprovedCapEx)
            .set(spentCapEx).equalTo(row::getSpentCapEx)
            .set(allocatedCapEx).equalTo(row::getAllocatedCapEx)
            .set(requestedOpEx).equalTo(row::getRequestedOpEx)
            .set(approvedOpEx).equalTo(row::getApprovedOpEx)
            .set(spentOpEx).equalTo(row::getSpentOpEx)
            .set(allocatedOpEx).equalTo(row::getAllocatedOpEx)
            .set(currentStep).equalTo(row::getCurrentStep)
            .set(BRStatus).equalTo(row::getBRStatus)
            .set(projectManager).equalTo(row::getProjectManager)
            .set(projectInitiator).equalTo(row::getProjectInitiator)
            .set(projectSponsor).equalTo(row::getProjectSponsor)
            .set(createUser).equalTo(row::getCreateUser)
            .set(createDate).equalTo(row::getCreateDate)
            .set(lastUpdUser).equalTo(row::getLastUpdUser)
            .set(lastUpdDate).equalTo(row::getLastUpdDate)
            .set(originalBRNo).equalTo(row::getOriginalBRNo)
            .set(OTNo).equalTo(row::getOTNo)
            .set(continueFlag).equalTo(row::getContinueFlag)
            .set(masterBR).equalTo(row::getMasterBR)
            .set(urgentFlag).equalTo(row::getUrgentFlag)
            .set(isEGGenerated).equalTo(row::getIsEGGenerated)
            .set(EGGeneratedUser).equalTo(row::getEGGeneratedUser)
            .set(EGGeneratedDate).equalTo(row::getEGGeneratedDate)
            .set(priorityJustification).equalTo(row::getPriorityJustification)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblBRBudget")
    default int updateByPrimaryKeySelective(BRBudget row) {
        return update(c ->
            c.set(salesProjectID).equalToWhenPresent(row::getSalesProjectID)
            .set(projectNum).equalToWhenPresent(row::getProjectNum)
            .set(projectName).equalToWhenPresent(row::getProjectName)
            .set(description).equalToWhenPresent(row::getDescription)
            .set(justification).equalToWhenPresent(row::getJustification)
            .set(impactDesc).equalToWhenPresent(row::getImpactDesc)
            .set(projectTargetRFS).equalToWhenPresent(row::getProjectTargetRFS)
            .set(requestedCapEx).equalToWhenPresent(row::getRequestedCapEx)
            .set(approvedCapEx).equalToWhenPresent(row::getApprovedCapEx)
            .set(spentCapEx).equalToWhenPresent(row::getSpentCapEx)
            .set(allocatedCapEx).equalToWhenPresent(row::getAllocatedCapEx)
            .set(requestedOpEx).equalToWhenPresent(row::getRequestedOpEx)
            .set(approvedOpEx).equalToWhenPresent(row::getApprovedOpEx)
            .set(spentOpEx).equalToWhenPresent(row::getSpentOpEx)
            .set(allocatedOpEx).equalToWhenPresent(row::getAllocatedOpEx)
            .set(currentStep).equalToWhenPresent(row::getCurrentStep)
            .set(BRStatus).equalToWhenPresent(row::getBRStatus)
            .set(projectManager).equalToWhenPresent(row::getProjectManager)
            .set(projectInitiator).equalToWhenPresent(row::getProjectInitiator)
            .set(projectSponsor).equalToWhenPresent(row::getProjectSponsor)
            .set(createUser).equalToWhenPresent(row::getCreateUser)
            .set(createDate).equalToWhenPresent(row::getCreateDate)
            .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser)
            .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
            .set(originalBRNo).equalToWhenPresent(row::getOriginalBRNo)
            .set(OTNo).equalToWhenPresent(row::getOTNo)
            .set(continueFlag).equalToWhenPresent(row::getContinueFlag)
            .set(masterBR).equalToWhenPresent(row::getMasterBR)
            .set(urgentFlag).equalToWhenPresent(row::getUrgentFlag)
            .set(isEGGenerated).equalToWhenPresent(row::getIsEGGenerated)
            .set(EGGeneratedUser).equalToWhenPresent(row::getEGGeneratedUser)
            .set(EGGeneratedDate).equalToWhenPresent(row::getEGGeneratedDate)
            .set(priorityJustification).equalToWhenPresent(row::getPriorityJustification)
            .where(ID, isEqualTo(row::getID))
        );
    }
}