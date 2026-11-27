package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.JoinEventDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.JoinEvent;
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
public interface JoinEventMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    BasicColumn[] selectList = BasicColumn.columnList(ID, TEID, travelPlan, eventID, eventName, joinReasonCode, createBy, createDate, updateBy, updateDate, joinReasonText);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<JoinEvent> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="JoinEventResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="TEID", property="TEID", jdbcType=JdbcType.INTEGER),
        @Result(column="TravelPlan", property="travelPlan", jdbcType=JdbcType.INTEGER),
        @Result(column="EventID", property="eventID", jdbcType=JdbcType.INTEGER),
        @Result(column="EventName", property="eventName", jdbcType=JdbcType.VARCHAR),
        @Result(column="JoinReasonCode", property="joinReasonCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateBy", property="createBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateDate", property="createDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="UpdateBy", property="updateBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="UpdateDate", property="updateDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="JoinReasonText", property="joinReasonText", jdbcType=JdbcType.LONGVARCHAR)
    })
    List<JoinEvent> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("JoinEventResult")
    Optional<JoinEvent> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, joinEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, joinEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default int insert(JoinEvent row) {
        return MyBatis3Utils.insert(this::insert, row, joinEvent, c ->
            c.map(TEID).toProperty("TEID")
            .map(travelPlan).toProperty("travelPlan")
            .map(eventID).toProperty("eventID")
            .map(eventName).toProperty("eventName")
            .map(joinReasonCode).toProperty("joinReasonCode")
            .map(createBy).toProperty("createBy")
            .map(createDate).toProperty("createDate")
            .map(updateBy).toProperty("updateBy")
            .map(updateDate).toProperty("updateDate")
            .map(joinReasonText).toProperty("joinReasonText")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default int insertSelective(JoinEvent row) {
        return MyBatis3Utils.insert(this::insert, row, joinEvent, c ->
            c.map(TEID).toPropertyWhenPresent("TEID", row::getTEID)
            .map(travelPlan).toPropertyWhenPresent("travelPlan", row::getTravelPlan)
            .map(eventID).toPropertyWhenPresent("eventID", row::getEventID)
            .map(eventName).toPropertyWhenPresent("eventName", row::getEventName)
            .map(joinReasonCode).toPropertyWhenPresent("joinReasonCode", row::getJoinReasonCode)
            .map(createBy).toPropertyWhenPresent("createBy", row::getCreateBy)
            .map(createDate).toPropertyWhenPresent("createDate", row::getCreateDate)
            .map(updateBy).toPropertyWhenPresent("updateBy", row::getUpdateBy)
            .map(updateDate).toPropertyWhenPresent("updateDate", row::getUpdateDate)
            .map(joinReasonText).toPropertyWhenPresent("joinReasonText", row::getJoinReasonText)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default Optional<JoinEvent> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, joinEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default List<JoinEvent> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, joinEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default List<JoinEvent> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, joinEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default Optional<JoinEvent> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, joinEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    static UpdateDSL<UpdateModel> updateAllColumns(JoinEvent row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(TEID).equalTo(row::getTEID)
                .set(travelPlan).equalTo(row::getTravelPlan)
                .set(eventID).equalTo(row::getEventID)
                .set(eventName).equalTo(row::getEventName)
                .set(joinReasonCode).equalTo(row::getJoinReasonCode)
                .set(createBy).equalTo(row::getCreateBy)
                .set(createDate).equalTo(row::getCreateDate)
                .set(updateBy).equalTo(row::getUpdateBy)
                .set(updateDate).equalTo(row::getUpdateDate)
                .set(joinReasonText).equalTo(row::getJoinReasonText);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(JoinEvent row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(TEID).equalToWhenPresent(row::getTEID)
                .set(travelPlan).equalToWhenPresent(row::getTravelPlan)
                .set(eventID).equalToWhenPresent(row::getEventID)
                .set(eventName).equalToWhenPresent(row::getEventName)
                .set(joinReasonCode).equalToWhenPresent(row::getJoinReasonCode)
                .set(createBy).equalToWhenPresent(row::getCreateBy)
                .set(createDate).equalToWhenPresent(row::getCreateDate)
                .set(updateBy).equalToWhenPresent(row::getUpdateBy)
                .set(updateDate).equalToWhenPresent(row::getUpdateDate)
                .set(joinReasonText).equalToWhenPresent(row::getJoinReasonText);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default int updateByPrimaryKey(JoinEvent row) {
        return update(c ->
            c.set(TEID).equalTo(row::getTEID)
            .set(travelPlan).equalTo(row::getTravelPlan)
            .set(eventID).equalTo(row::getEventID)
            .set(eventName).equalTo(row::getEventName)
            .set(joinReasonCode).equalTo(row::getJoinReasonCode)
            .set(createBy).equalTo(row::getCreateBy)
            .set(createDate).equalTo(row::getCreateDate)
            .set(updateBy).equalTo(row::getUpdateBy)
            .set(updateDate).equalTo(row::getUpdateDate)
            .set(joinReasonText).equalTo(row::getJoinReasonText)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblTEJoinEvent")
    default int updateByPrimaryKeySelective(JoinEvent row) {
        return update(c ->
            c.set(TEID).equalToWhenPresent(row::getTEID)
            .set(travelPlan).equalToWhenPresent(row::getTravelPlan)
            .set(eventID).equalToWhenPresent(row::getEventID)
            .set(eventName).equalToWhenPresent(row::getEventName)
            .set(joinReasonCode).equalToWhenPresent(row::getJoinReasonCode)
            .set(createBy).equalToWhenPresent(row::getCreateBy)
            .set(createDate).equalToWhenPresent(row::getCreateDate)
            .set(updateBy).equalToWhenPresent(row::getUpdateBy)
            .set(updateDate).equalToWhenPresent(row::getUpdateDate)
            .set(joinReasonText).equalToWhenPresent(row::getJoinReasonText)
            .where(ID, isEqualTo(row::getID))
        );
    }
}