package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.EventManagementEventDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.EventManagementEvent;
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
public interface EventManagementEventMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    BasicColumn[] selectList = BasicColumn.columnList(ID, name, type, status, countryID, city, address, shortDesc, startDate, endDate, publishedDate, enrollDeadlineDate, URL, requireCEOAppr, requireEventAppr, SMTApprDeadlineDate, enableEnroll, category, isInternal, createdBy, createdDate, updatedBy, updatedDate, detailedDesc);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<EventManagementEvent> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="EventManagementEventResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="Name", property="name", jdbcType=JdbcType.VARCHAR),
        @Result(column="Type", property="type", jdbcType=JdbcType.VARCHAR),
        @Result(column="Status", property="status", jdbcType=JdbcType.VARCHAR),
        @Result(column="CountryID", property="countryID", jdbcType=JdbcType.VARCHAR),
        @Result(column="City", property="city", jdbcType=JdbcType.VARCHAR),
        @Result(column="Address", property="address", jdbcType=JdbcType.VARCHAR),
        @Result(column="ShortDesc", property="shortDesc", jdbcType=JdbcType.VARCHAR),
        @Result(column="StartDate", property="startDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="EndDate", property="endDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="PublishedDate", property="publishedDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="EnrollDeadlineDate", property="enrollDeadlineDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="URL", property="URL", jdbcType=JdbcType.VARCHAR),
        @Result(column="RequireCEOAppr", property="requireCEOAppr", jdbcType=JdbcType.BIT),
        @Result(column="RequireEventAppr", property="requireEventAppr", jdbcType=JdbcType.BIT),
        @Result(column="SMTApprDeadlineDate", property="SMTApprDeadlineDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="EnableEnroll", property="enableEnroll", jdbcType=JdbcType.BIT),
        @Result(column="Category", property="category", jdbcType=JdbcType.VARCHAR),
        @Result(column="IsInternal", property="isInternal", jdbcType=JdbcType.BIT),
        @Result(column="CreatedBy", property="createdBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreatedDate", property="createdDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="UpdatedBy", property="updatedBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="UpdatedDate", property="updatedDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="DetailedDesc", property="detailedDesc", jdbcType=JdbcType.LONGVARCHAR)
    })
    List<EventManagementEvent> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("EventManagementEventResult")
    Optional<EventManagementEvent> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, eventManagementEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, eventManagementEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default int insert(EventManagementEvent row) {
        return MyBatis3Utils.insert(this::insert, row, eventManagementEvent, c ->
            c.map(name).toProperty("name")
            .map(type).toProperty("type")
            .map(status).toProperty("status")
            .map(countryID).toProperty("countryID")
            .map(city).toProperty("city")
            .map(address).toProperty("address")
            .map(shortDesc).toProperty("shortDesc")
            .map(startDate).toProperty("startDate")
            .map(endDate).toProperty("endDate")
            .map(publishedDate).toProperty("publishedDate")
            .map(enrollDeadlineDate).toProperty("enrollDeadlineDate")
            .map(URL).toProperty("URL")
            .map(requireCEOAppr).toProperty("requireCEOAppr")
            .map(requireEventAppr).toProperty("requireEventAppr")
            .map(SMTApprDeadlineDate).toProperty("SMTApprDeadlineDate")
            .map(enableEnroll).toProperty("enableEnroll")
            .map(category).toProperty("category")
            .map(isInternal).toProperty("isInternal")
            .map(createdBy).toProperty("createdBy")
            .map(createdDate).toProperty("createdDate")
            .map(updatedBy).toProperty("updatedBy")
            .map(updatedDate).toProperty("updatedDate")
            .map(detailedDesc).toProperty("detailedDesc")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default int insertSelective(EventManagementEvent row) {
        return MyBatis3Utils.insert(this::insert, row, eventManagementEvent, c ->
            c.map(name).toPropertyWhenPresent("name", row::getName)
            .map(type).toPropertyWhenPresent("type", row::getType)
            .map(status).toPropertyWhenPresent("status", row::getStatus)
            .map(countryID).toPropertyWhenPresent("countryID", row::getCountryID)
            .map(city).toPropertyWhenPresent("city", row::getCity)
            .map(address).toPropertyWhenPresent("address", row::getAddress)
            .map(shortDesc).toPropertyWhenPresent("shortDesc", row::getShortDesc)
            .map(startDate).toPropertyWhenPresent("startDate", row::getStartDate)
            .map(endDate).toPropertyWhenPresent("endDate", row::getEndDate)
            .map(publishedDate).toPropertyWhenPresent("publishedDate", row::getPublishedDate)
            .map(enrollDeadlineDate).toPropertyWhenPresent("enrollDeadlineDate", row::getEnrollDeadlineDate)
            .map(URL).toPropertyWhenPresent("URL", row::getURL)
            .map(requireCEOAppr).toPropertyWhenPresent("requireCEOAppr", row::getRequireCEOAppr)
            .map(requireEventAppr).toPropertyWhenPresent("requireEventAppr", row::getRequireEventAppr)
            .map(SMTApprDeadlineDate).toPropertyWhenPresent("SMTApprDeadlineDate", row::getSMTApprDeadlineDate)
            .map(enableEnroll).toPropertyWhenPresent("enableEnroll", row::getEnableEnroll)
            .map(category).toPropertyWhenPresent("category", row::getCategory)
            .map(isInternal).toPropertyWhenPresent("isInternal", row::getIsInternal)
            .map(createdBy).toPropertyWhenPresent("createdBy", row::getCreatedBy)
            .map(createdDate).toPropertyWhenPresent("createdDate", row::getCreatedDate)
            .map(updatedBy).toPropertyWhenPresent("updatedBy", row::getUpdatedBy)
            .map(updatedDate).toPropertyWhenPresent("updatedDate", row::getUpdatedDate)
            .map(detailedDesc).toPropertyWhenPresent("detailedDesc", row::getDetailedDesc)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default Optional<EventManagementEvent> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, eventManagementEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default List<EventManagementEvent> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, eventManagementEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default List<EventManagementEvent> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, eventManagementEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default Optional<EventManagementEvent> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, eventManagementEvent, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    static UpdateDSL<UpdateModel> updateAllColumns(EventManagementEvent row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(name).equalTo(row::getName)
                .set(type).equalTo(row::getType)
                .set(status).equalTo(row::getStatus)
                .set(countryID).equalTo(row::getCountryID)
                .set(city).equalTo(row::getCity)
                .set(address).equalTo(row::getAddress)
                .set(shortDesc).equalTo(row::getShortDesc)
                .set(startDate).equalTo(row::getStartDate)
                .set(endDate).equalTo(row::getEndDate)
                .set(publishedDate).equalTo(row::getPublishedDate)
                .set(enrollDeadlineDate).equalTo(row::getEnrollDeadlineDate)
                .set(URL).equalTo(row::getURL)
                .set(requireCEOAppr).equalTo(row::getRequireCEOAppr)
                .set(requireEventAppr).equalTo(row::getRequireEventAppr)
                .set(SMTApprDeadlineDate).equalTo(row::getSMTApprDeadlineDate)
                .set(enableEnroll).equalTo(row::getEnableEnroll)
                .set(category).equalTo(row::getCategory)
                .set(isInternal).equalTo(row::getIsInternal)
                .set(createdBy).equalTo(row::getCreatedBy)
                .set(createdDate).equalTo(row::getCreatedDate)
                .set(updatedBy).equalTo(row::getUpdatedBy)
                .set(updatedDate).equalTo(row::getUpdatedDate)
                .set(detailedDesc).equalTo(row::getDetailedDesc);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblEMEvent")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(EventManagementEvent row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(name).equalToWhenPresent(row::getName)
                .set(type).equalToWhenPresent(row::getType)
                .set(status).equalToWhenPresent(row::getStatus)
                .set(countryID).equalToWhenPresent(row::getCountryID)
                .set(city).equalToWhenPresent(row::getCity)
                .set(address).equalToWhenPresent(row::getAddress)
                .set(shortDesc).equalToWhenPresent(row::getShortDesc)
                .set(startDate).equalToWhenPresent(row::getStartDate)
                .set(endDate).equalToWhenPresent(row::getEndDate)
                .set(publishedDate).equalToWhenPresent(row::getPublishedDate)
                .set(enrollDeadlineDate).equalToWhenPresent(row::getEnrollDeadlineDate)
                .set(URL).equalToWhenPresent(row::getURL)
                .set(requireCEOAppr).equalToWhenPresent(row::getRequireCEOAppr)
                .set(requireEventAppr).equalToWhenPresent(row::getRequireEventAppr)
                .set(SMTApprDeadlineDate).equalToWhenPresent(row::getSMTApprDeadlineDate)
                .set(enableEnroll).equalToWhenPresent(row::getEnableEnroll)
                .set(category).equalToWhenPresent(row::getCategory)
                .set(isInternal).equalToWhenPresent(row::getIsInternal)
                .set(createdBy).equalToWhenPresent(row::getCreatedBy)
                .set(createdDate).equalToWhenPresent(row::getCreatedDate)
                .set(updatedBy).equalToWhenPresent(row::getUpdatedBy)
                .set(updatedDate).equalToWhenPresent(row::getUpdatedDate)
                .set(detailedDesc).equalToWhenPresent(row::getDetailedDesc);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblEMEvent")
    default int updateByPrimaryKey(EventManagementEvent row) {
        return update(c ->
            c.set(name).equalTo(row::getName)
            .set(type).equalTo(row::getType)
            .set(status).equalTo(row::getStatus)
            .set(countryID).equalTo(row::getCountryID)
            .set(city).equalTo(row::getCity)
            .set(address).equalTo(row::getAddress)
            .set(shortDesc).equalTo(row::getShortDesc)
            .set(startDate).equalTo(row::getStartDate)
            .set(endDate).equalTo(row::getEndDate)
            .set(publishedDate).equalTo(row::getPublishedDate)
            .set(enrollDeadlineDate).equalTo(row::getEnrollDeadlineDate)
            .set(URL).equalTo(row::getURL)
            .set(requireCEOAppr).equalTo(row::getRequireCEOAppr)
            .set(requireEventAppr).equalTo(row::getRequireEventAppr)
            .set(SMTApprDeadlineDate).equalTo(row::getSMTApprDeadlineDate)
            .set(enableEnroll).equalTo(row::getEnableEnroll)
            .set(category).equalTo(row::getCategory)
            .set(isInternal).equalTo(row::getIsInternal)
            .set(createdBy).equalTo(row::getCreatedBy)
            .set(createdDate).equalTo(row::getCreatedDate)
            .set(updatedBy).equalTo(row::getUpdatedBy)
            .set(updatedDate).equalTo(row::getUpdatedDate)
            .set(detailedDesc).equalTo(row::getDetailedDesc)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblEMEvent")
    default int updateByPrimaryKeySelective(EventManagementEvent row) {
        return update(c ->
            c.set(name).equalToWhenPresent(row::getName)
            .set(type).equalToWhenPresent(row::getType)
            .set(status).equalToWhenPresent(row::getStatus)
            .set(countryID).equalToWhenPresent(row::getCountryID)
            .set(city).equalToWhenPresent(row::getCity)
            .set(address).equalToWhenPresent(row::getAddress)
            .set(shortDesc).equalToWhenPresent(row::getShortDesc)
            .set(startDate).equalToWhenPresent(row::getStartDate)
            .set(endDate).equalToWhenPresent(row::getEndDate)
            .set(publishedDate).equalToWhenPresent(row::getPublishedDate)
            .set(enrollDeadlineDate).equalToWhenPresent(row::getEnrollDeadlineDate)
            .set(URL).equalToWhenPresent(row::getURL)
            .set(requireCEOAppr).equalToWhenPresent(row::getRequireCEOAppr)
            .set(requireEventAppr).equalToWhenPresent(row::getRequireEventAppr)
            .set(SMTApprDeadlineDate).equalToWhenPresent(row::getSMTApprDeadlineDate)
            .set(enableEnroll).equalToWhenPresent(row::getEnableEnroll)
            .set(category).equalToWhenPresent(row::getCategory)
            .set(isInternal).equalToWhenPresent(row::getIsInternal)
            .set(createdBy).equalToWhenPresent(row::getCreatedBy)
            .set(createdDate).equalToWhenPresent(row::getCreatedDate)
            .set(updatedBy).equalToWhenPresent(row::getUpdatedBy)
            .set(updatedDate).equalToWhenPresent(row::getUpdatedDate)
            .set(detailedDesc).equalToWhenPresent(row::getDetailedDesc)
            .where(ID, isEqualTo(row::getID))
        );
    }
}