package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.EventEnrolmentDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.EventEnrolment;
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
public interface EventEnrolmentMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    BasicColumn[] selectList = BasicColumn.columnList(ID, eventID, requesterLogin, status, reasonCode, reasonOthers, justification, attend, submittedDate, agreedTncID, createdBy, createdDate, updatedBy, updatedDate);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<EventEnrolment> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="EventEnrolmentResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="EventID", property="eventID", jdbcType=JdbcType.INTEGER),
        @Result(column="RequesterLogin", property="requesterLogin", jdbcType=JdbcType.VARCHAR),
        @Result(column="Status", property="status", jdbcType=JdbcType.VARCHAR),
        @Result(column="ReasonCode", property="reasonCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="ReasonOthers", property="reasonOthers", jdbcType=JdbcType.VARCHAR),
        @Result(column="Justification", property="justification", jdbcType=JdbcType.VARCHAR),
        @Result(column="Attend", property="attend", jdbcType=JdbcType.BIT),
        @Result(column="SubmittedDate", property="submittedDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="AgreedTncID", property="agreedTncID", jdbcType=JdbcType.INTEGER),
        @Result(column="CreatedBy", property="createdBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreatedDate", property="createdDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="UpdatedBy", property="updatedBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="UpdatedDate", property="updatedDate", jdbcType=JdbcType.TIMESTAMP)
    })
    List<EventEnrolment> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("EventEnrolmentResult")
    Optional<EventEnrolment> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, eventEnrolment, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, eventEnrolment, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default int insert(EventEnrolment row) {
        return MyBatis3Utils.insert(this::insert, row, eventEnrolment, c ->
            c.map(eventID).toProperty("eventID")
            .map(requesterLogin).toProperty("requesterLogin")
            .map(status).toProperty("status")
            .map(reasonCode).toProperty("reasonCode")
            .map(reasonOthers).toProperty("reasonOthers")
            .map(justification).toProperty("justification")
            .map(attend).toProperty("attend")
            .map(submittedDate).toProperty("submittedDate")
            .map(agreedTncID).toProperty("agreedTncID")
            .map(createdBy).toProperty("createdBy")
            .map(createdDate).toProperty("createdDate")
            .map(updatedBy).toProperty("updatedBy")
            .map(updatedDate).toProperty("updatedDate")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default int insertSelective(EventEnrolment row) {
        return MyBatis3Utils.insert(this::insert, row, eventEnrolment, c ->
            c.map(eventID).toPropertyWhenPresent("eventID", row::getEventID)
            .map(requesterLogin).toPropertyWhenPresent("requesterLogin", row::getRequesterLogin)
            .map(status).toPropertyWhenPresent("status", row::getStatus)
            .map(reasonCode).toPropertyWhenPresent("reasonCode", row::getReasonCode)
            .map(reasonOthers).toPropertyWhenPresent("reasonOthers", row::getReasonOthers)
            .map(justification).toPropertyWhenPresent("justification", row::getJustification)
            .map(attend).toPropertyWhenPresent("attend", row::getAttend)
            .map(submittedDate).toPropertyWhenPresent("submittedDate", row::getSubmittedDate)
            .map(agreedTncID).toPropertyWhenPresent("agreedTncID", row::getAgreedTncID)
            .map(createdBy).toPropertyWhenPresent("createdBy", row::getCreatedBy)
            .map(createdDate).toPropertyWhenPresent("createdDate", row::getCreatedDate)
            .map(updatedBy).toPropertyWhenPresent("updatedBy", row::getUpdatedBy)
            .map(updatedDate).toPropertyWhenPresent("updatedDate", row::getUpdatedDate)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default Optional<EventEnrolment> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, eventEnrolment, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default List<EventEnrolment> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, eventEnrolment, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default List<EventEnrolment> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, eventEnrolment, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default Optional<EventEnrolment> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, eventEnrolment, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    static UpdateDSL<UpdateModel> updateAllColumns(EventEnrolment row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(eventID).equalTo(row::getEventID)
                .set(requesterLogin).equalTo(row::getRequesterLogin)
                .set(status).equalTo(row::getStatus)
                .set(reasonCode).equalTo(row::getReasonCode)
                .set(reasonOthers).equalTo(row::getReasonOthers)
                .set(justification).equalTo(row::getJustification)
                .set(attend).equalTo(row::getAttend)
                .set(submittedDate).equalTo(row::getSubmittedDate)
                .set(agreedTncID).equalTo(row::getAgreedTncID)
                .set(createdBy).equalTo(row::getCreatedBy)
                .set(createdDate).equalTo(row::getCreatedDate)
                .set(updatedBy).equalTo(row::getUpdatedBy)
                .set(updatedDate).equalTo(row::getUpdatedDate);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(EventEnrolment row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(eventID).equalToWhenPresent(row::getEventID)
                .set(requesterLogin).equalToWhenPresent(row::getRequesterLogin)
                .set(status).equalToWhenPresent(row::getStatus)
                .set(reasonCode).equalToWhenPresent(row::getReasonCode)
                .set(reasonOthers).equalToWhenPresent(row::getReasonOthers)
                .set(justification).equalToWhenPresent(row::getJustification)
                .set(attend).equalToWhenPresent(row::getAttend)
                .set(submittedDate).equalToWhenPresent(row::getSubmittedDate)
                .set(agreedTncID).equalToWhenPresent(row::getAgreedTncID)
                .set(createdBy).equalToWhenPresent(row::getCreatedBy)
                .set(createdDate).equalToWhenPresent(row::getCreatedDate)
                .set(updatedBy).equalToWhenPresent(row::getUpdatedBy)
                .set(updatedDate).equalToWhenPresent(row::getUpdatedDate);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default int updateByPrimaryKey(EventEnrolment row) {
        return update(c ->
            c.set(eventID).equalTo(row::getEventID)
            .set(requesterLogin).equalTo(row::getRequesterLogin)
            .set(status).equalTo(row::getStatus)
            .set(reasonCode).equalTo(row::getReasonCode)
            .set(reasonOthers).equalTo(row::getReasonOthers)
            .set(justification).equalTo(row::getJustification)
            .set(attend).equalTo(row::getAttend)
            .set(submittedDate).equalTo(row::getSubmittedDate)
            .set(agreedTncID).equalTo(row::getAgreedTncID)
            .set(createdBy).equalTo(row::getCreatedBy)
            .set(createdDate).equalTo(row::getCreatedDate)
            .set(updatedBy).equalTo(row::getUpdatedBy)
            .set(updatedDate).equalTo(row::getUpdatedDate)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: tblEMEventEnroll")
    default int updateByPrimaryKeySelective(EventEnrolment row) {
        return update(c ->
            c.set(eventID).equalToWhenPresent(row::getEventID)
            .set(requesterLogin).equalToWhenPresent(row::getRequesterLogin)
            .set(status).equalToWhenPresent(row::getStatus)
            .set(reasonCode).equalToWhenPresent(row::getReasonCode)
            .set(reasonOthers).equalToWhenPresent(row::getReasonOthers)
            .set(justification).equalToWhenPresent(row::getJustification)
            .set(attend).equalToWhenPresent(row::getAttend)
            .set(submittedDate).equalToWhenPresent(row::getSubmittedDate)
            .set(agreedTncID).equalToWhenPresent(row::getAgreedTncID)
            .set(createdBy).equalToWhenPresent(row::getCreatedBy)
            .set(createdDate).equalToWhenPresent(row::getCreatedDate)
            .set(updatedBy).equalToWhenPresent(row::getUpdatedBy)
            .set(updatedDate).equalToWhenPresent(row::getUpdatedDate)
            .where(ID, isEqualTo(row::getID))
        );
    }
}