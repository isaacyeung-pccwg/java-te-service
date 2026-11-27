package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.TEJustificationDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.TEJustification;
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
public interface TEJustificationMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    BasicColumn[] selectList = BasicColumn.columnList(ID, TEID, type, createBy, createDate, updateBy, updateDate, justification);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<TEJustification> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="TEJustificationResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="TEID", property="TEID", jdbcType=JdbcType.INTEGER),
        @Result(column="Type", property="type", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateBy", property="createBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateDate", property="createDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="UpdateBy", property="updateBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="UpdateDate", property="updateDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="Justification", property="justification", jdbcType=JdbcType.LONGVARCHAR)
    })
    List<TEJustification> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("TEJustificationResult")
    Optional<TEJustification> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, TEJustification, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, TEJustification, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default int insert(TEJustification row) {
        return MyBatis3Utils.insert(this::insert, row, TEJustification, c ->
            c.map(TEID).toProperty("TEID")
            .map(type).toProperty("type")
            .map(createBy).toProperty("createBy")
            .map(createDate).toProperty("createDate")
            .map(updateBy).toProperty("updateBy")
            .map(updateDate).toProperty("updateDate")
            .map(justification).toProperty("justification")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default int insertSelective(TEJustification row) {
        return MyBatis3Utils.insert(this::insert, row, TEJustification, c ->
            c.map(TEID).toPropertyWhenPresent("TEID", row::getTEID)
            .map(type).toPropertyWhenPresent("type", row::getType)
            .map(createBy).toPropertyWhenPresent("createBy", row::getCreateBy)
            .map(createDate).toPropertyWhenPresent("createDate", row::getCreateDate)
            .map(updateBy).toPropertyWhenPresent("updateBy", row::getUpdateBy)
            .map(updateDate).toPropertyWhenPresent("updateDate", row::getUpdateDate)
            .map(justification).toPropertyWhenPresent("justification", row::getJustification)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default Optional<TEJustification> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, TEJustification, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default List<TEJustification> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, TEJustification, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default List<TEJustification> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, TEJustification, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default Optional<TEJustification> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, TEJustification, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    static UpdateDSL<UpdateModel> updateAllColumns(TEJustification row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(TEID).equalTo(row::getTEID)
                .set(type).equalTo(row::getType)
                .set(createBy).equalTo(row::getCreateBy)
                .set(createDate).equalTo(row::getCreateDate)
                .set(updateBy).equalTo(row::getUpdateBy)
                .set(updateDate).equalTo(row::getUpdateDate)
                .set(justification).equalTo(row::getJustification);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(TEJustification row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(TEID).equalToWhenPresent(row::getTEID)
                .set(type).equalToWhenPresent(row::getType)
                .set(createBy).equalToWhenPresent(row::getCreateBy)
                .set(createDate).equalToWhenPresent(row::getCreateDate)
                .set(updateBy).equalToWhenPresent(row::getUpdateBy)
                .set(updateDate).equalToWhenPresent(row::getUpdateDate)
                .set(justification).equalToWhenPresent(row::getJustification);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default int updateByPrimaryKey(TEJustification row) {
        return update(c ->
            c.set(TEID).equalTo(row::getTEID)
            .set(type).equalTo(row::getType)
            .set(createBy).equalTo(row::getCreateBy)
            .set(createDate).equalTo(row::getCreateDate)
            .set(updateBy).equalTo(row::getUpdateBy)
            .set(updateDate).equalTo(row::getUpdateDate)
            .set(justification).equalTo(row::getJustification)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEJustification")
    default int updateByPrimaryKeySelective(TEJustification row) {
        return update(c ->
            c.set(TEID).equalToWhenPresent(row::getTEID)
            .set(type).equalToWhenPresent(row::getType)
            .set(createBy).equalToWhenPresent(row::getCreateBy)
            .set(createDate).equalToWhenPresent(row::getCreateDate)
            .set(updateBy).equalToWhenPresent(row::getUpdateBy)
            .set(updateDate).equalToWhenPresent(row::getUpdateDate)
            .set(justification).equalToWhenPresent(row::getJustification)
            .where(ID, isEqualTo(row::getID))
        );
    }
}