package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.GenericCodeDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.GenericCode;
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
public interface GenericCodeMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    BasicColumn[] selectList = BasicColumn.columnList(ID, codeType, codeCat, filterCode, sequence, codeValue, description, activeFlag, codeSubcat);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<GenericCode> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="GenericCodeResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="CodeType", property="codeType", jdbcType=JdbcType.VARCHAR),
        @Result(column="CodeCat", property="codeCat", jdbcType=JdbcType.VARCHAR),
        @Result(column="FilterCode", property="filterCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="Sequence", property="sequence", jdbcType=JdbcType.INTEGER),
        @Result(column="CodeValue", property="codeValue", jdbcType=JdbcType.VARCHAR),
        @Result(column="Description", property="description", jdbcType=JdbcType.VARCHAR),
        @Result(column="ActiveFlag", property="activeFlag", jdbcType=JdbcType.INTEGER),
        @Result(column="CodeSubcat", property="codeSubcat", jdbcType=JdbcType.VARCHAR)
    })
    List<GenericCode> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("GenericCodeResult")
    Optional<GenericCode> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, genericCode, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, genericCode, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default int insert(GenericCode row) {
        return MyBatis3Utils.insert(this::insert, row, genericCode, c ->
            c.map(codeType).toProperty("codeType")
            .map(codeCat).toProperty("codeCat")
            .map(filterCode).toProperty("filterCode")
            .map(sequence).toProperty("sequence")
            .map(codeValue).toProperty("codeValue")
            .map(description).toProperty("description")
            .map(activeFlag).toProperty("activeFlag")
            .map(codeSubcat).toProperty("codeSubcat")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default int insertSelective(GenericCode row) {
        return MyBatis3Utils.insert(this::insert, row, genericCode, c ->
            c.map(codeType).toPropertyWhenPresent("codeType", row::getCodeType)
            .map(codeCat).toPropertyWhenPresent("codeCat", row::getCodeCat)
            .map(filterCode).toPropertyWhenPresent("filterCode", row::getFilterCode)
            .map(sequence).toPropertyWhenPresent("sequence", row::getSequence)
            .map(codeValue).toPropertyWhenPresent("codeValue", row::getCodeValue)
            .map(description).toPropertyWhenPresent("description", row::getDescription)
            .map(activeFlag).toPropertyWhenPresent("activeFlag", row::getActiveFlag)
            .map(codeSubcat).toPropertyWhenPresent("codeSubcat", row::getCodeSubcat)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default Optional<GenericCode> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, genericCode, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default List<GenericCode> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, genericCode, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default List<GenericCode> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, genericCode, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default Optional<GenericCode> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, genericCode, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    static UpdateDSL<UpdateModel> updateAllColumns(GenericCode row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(codeType).equalTo(row::getCodeType)
                .set(codeCat).equalTo(row::getCodeCat)
                .set(filterCode).equalTo(row::getFilterCode)
                .set(sequence).equalTo(row::getSequence)
                .set(codeValue).equalTo(row::getCodeValue)
                .set(description).equalTo(row::getDescription)
                .set(activeFlag).equalTo(row::getActiveFlag)
                .set(codeSubcat).equalTo(row::getCodeSubcat);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(GenericCode row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(codeType).equalToWhenPresent(row::getCodeType)
                .set(codeCat).equalToWhenPresent(row::getCodeCat)
                .set(filterCode).equalToWhenPresent(row::getFilterCode)
                .set(sequence).equalToWhenPresent(row::getSequence)
                .set(codeValue).equalToWhenPresent(row::getCodeValue)
                .set(description).equalToWhenPresent(row::getDescription)
                .set(activeFlag).equalToWhenPresent(row::getActiveFlag)
                .set(codeSubcat).equalToWhenPresent(row::getCodeSubcat);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default int updateByPrimaryKey(GenericCode row) {
        return update(c ->
            c.set(codeType).equalTo(row::getCodeType)
            .set(codeCat).equalTo(row::getCodeCat)
            .set(filterCode).equalTo(row::getFilterCode)
            .set(sequence).equalTo(row::getSequence)
            .set(codeValue).equalTo(row::getCodeValue)
            .set(description).equalTo(row::getDescription)
            .set(activeFlag).equalTo(row::getActiveFlag)
            .set(codeSubcat).equalTo(row::getCodeSubcat)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    default int updateByPrimaryKeySelective(GenericCode row) {
        return update(c ->
            c.set(codeType).equalToWhenPresent(row::getCodeType)
            .set(codeCat).equalToWhenPresent(row::getCodeCat)
            .set(filterCode).equalToWhenPresent(row::getFilterCode)
            .set(sequence).equalToWhenPresent(row::getSequence)
            .set(codeValue).equalToWhenPresent(row::getCodeValue)
            .set(description).equalToWhenPresent(row::getDescription)
            .set(activeFlag).equalToWhenPresent(row::getActiveFlag)
            .set(codeSubcat).equalToWhenPresent(row::getCodeSubcat)
            .where(ID, isEqualTo(row::getID))
        );
    }
}