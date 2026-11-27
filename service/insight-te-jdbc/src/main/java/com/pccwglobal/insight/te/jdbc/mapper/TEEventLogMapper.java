package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.TEEventLogDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.TEEventLog;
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
public interface TEEventLogMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    BasicColumn[] selectList = BasicColumn.columnList(ID, referenceID, logDate, logUser, docType, action, attachment, filter1, hidden, originalFile, description);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<TEEventLog> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="TEEventLogResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="ReferenceID", property="referenceID", jdbcType=JdbcType.INTEGER),
        @Result(column="LogDate", property="logDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="LogUser", property="logUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="DocType", property="docType", jdbcType=JdbcType.VARCHAR),
        @Result(column="Action", property="action", jdbcType=JdbcType.VARCHAR),
        @Result(column="Attachment", property="attachment", jdbcType=JdbcType.VARCHAR),
        @Result(column="Filter1", property="filter1", jdbcType=JdbcType.VARCHAR),
        @Result(column="Hidden", property="hidden", jdbcType=JdbcType.BIT),
        @Result(column="OriginalFile", property="originalFile", jdbcType=JdbcType.VARCHAR),
        @Result(column="Description", property="description", jdbcType=JdbcType.LONGVARCHAR)
    })
    List<TEEventLog> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("TEEventLogResult")
    Optional<TEEventLog> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, TEEventLog, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, TEEventLog, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default int insert(TEEventLog row) {
        return MyBatis3Utils.insert(this::insert, row, TEEventLog, c ->
            c.map(referenceID).toProperty("referenceID")
            .map(logDate).toProperty("logDate")
            .map(logUser).toProperty("logUser")
            .map(docType).toProperty("docType")
            .map(action).toProperty("action")
            .map(attachment).toProperty("attachment")
            .map(filter1).toProperty("filter1")
            .map(hidden).toProperty("hidden")
            .map(originalFile).toProperty("originalFile")
            .map(description).toProperty("description")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default int insertSelective(TEEventLog row) {
        return MyBatis3Utils.insert(this::insert, row, TEEventLog, c ->
            c.map(referenceID).toPropertyWhenPresent("referenceID", row::getReferenceID)
            .map(logDate).toPropertyWhenPresent("logDate", row::getLogDate)
            .map(logUser).toPropertyWhenPresent("logUser", row::getLogUser)
            .map(docType).toPropertyWhenPresent("docType", row::getDocType)
            .map(action).toPropertyWhenPresent("action", row::getAction)
            .map(attachment).toPropertyWhenPresent("attachment", row::getAttachment)
            .map(filter1).toPropertyWhenPresent("filter1", row::getFilter1)
            .map(hidden).toPropertyWhenPresent("hidden", row::getHidden)
            .map(originalFile).toPropertyWhenPresent("originalFile", row::getOriginalFile)
            .map(description).toPropertyWhenPresent("description", row::getDescription)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default Optional<TEEventLog> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, TEEventLog, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default List<TEEventLog> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, TEEventLog, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default List<TEEventLog> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, TEEventLog, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default Optional<TEEventLog> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, TEEventLog, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    static UpdateDSL<UpdateModel> updateAllColumns(TEEventLog row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(referenceID).equalTo(row::getReferenceID)
                .set(logDate).equalTo(row::getLogDate)
                .set(logUser).equalTo(row::getLogUser)
                .set(docType).equalTo(row::getDocType)
                .set(action).equalTo(row::getAction)
                .set(attachment).equalTo(row::getAttachment)
                .set(filter1).equalTo(row::getFilter1)
                .set(hidden).equalTo(row::getHidden)
                .set(originalFile).equalTo(row::getOriginalFile)
                .set(description).equalTo(row::getDescription);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(TEEventLog row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(referenceID).equalToWhenPresent(row::getReferenceID)
                .set(logDate).equalToWhenPresent(row::getLogDate)
                .set(logUser).equalToWhenPresent(row::getLogUser)
                .set(docType).equalToWhenPresent(row::getDocType)
                .set(action).equalToWhenPresent(row::getAction)
                .set(attachment).equalToWhenPresent(row::getAttachment)
                .set(filter1).equalToWhenPresent(row::getFilter1)
                .set(hidden).equalToWhenPresent(row::getHidden)
                .set(originalFile).equalToWhenPresent(row::getOriginalFile)
                .set(description).equalToWhenPresent(row::getDescription);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default int updateByPrimaryKey(TEEventLog row) {
        return update(c ->
            c.set(referenceID).equalTo(row::getReferenceID)
            .set(logDate).equalTo(row::getLogDate)
            .set(logUser).equalTo(row::getLogUser)
            .set(docType).equalTo(row::getDocType)
            .set(action).equalTo(row::getAction)
            .set(attachment).equalTo(row::getAttachment)
            .set(filter1).equalTo(row::getFilter1)
            .set(hidden).equalTo(row::getHidden)
            .set(originalFile).equalTo(row::getOriginalFile)
            .set(description).equalTo(row::getDescription)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source Table: tblTEEventLog")
    default int updateByPrimaryKeySelective(TEEventLog row) {
        return update(c ->
            c.set(referenceID).equalToWhenPresent(row::getReferenceID)
            .set(logDate).equalToWhenPresent(row::getLogDate)
            .set(logUser).equalToWhenPresent(row::getLogUser)
            .set(docType).equalToWhenPresent(row::getDocType)
            .set(action).equalToWhenPresent(row::getAction)
            .set(attachment).equalToWhenPresent(row::getAttachment)
            .set(filter1).equalToWhenPresent(row::getFilter1)
            .set(hidden).equalToWhenPresent(row::getHidden)
            .set(originalFile).equalToWhenPresent(row::getOriginalFile)
            .set(description).equalToWhenPresent(row::getDescription)
            .where(ID, isEqualTo(row::getID))
        );
    }
}