package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.CompanyEntityDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.CompanyEntity;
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
public interface CompanyEntityMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<CompanyEntity>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    BasicColumn[] selectList = BasicColumn.columnList(coCode, coName, active, hvStaff, ACCode, signedCo);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="CompanyEntityResult", value = {
        @Result(column="CoCode", property="coCode", jdbcType=JdbcType.CHAR, id=true),
        @Result(column="CoName", property="coName", jdbcType=JdbcType.VARCHAR),
        @Result(column="Active", property="active", jdbcType=JdbcType.INTEGER),
        @Result(column="HvStaff", property="hvStaff", jdbcType=JdbcType.INTEGER),
        @Result(column="ACCode", property="ACCode", jdbcType=JdbcType.CHAR),
        @Result(column="SignedCo", property="signedCo", jdbcType=JdbcType.INTEGER)
    })
    List<CompanyEntity> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("CompanyEntityResult")
    Optional<CompanyEntity> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, companyEntity, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, companyEntity, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    default int deleteByPrimaryKey(String coCode_) {
        return delete(c -> 
            c.where(coCode, isEqualTo(coCode_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    default int insert(CompanyEntity row) {
        return MyBatis3Utils.insert(this::insert, row, companyEntity, c ->
            c.map(coCode).toProperty("coCode")
            .map(coName).toProperty("coName")
            .map(active).toProperty("active")
            .map(hvStaff).toProperty("hvStaff")
            .map(ACCode).toProperty("ACCode")
            .map(signedCo).toProperty("signedCo")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    default int insertMultiple(Collection<CompanyEntity> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, companyEntity, c ->
            c.map(coCode).toProperty("coCode")
            .map(coName).toProperty("coName")
            .map(active).toProperty("active")
            .map(hvStaff).toProperty("hvStaff")
            .map(ACCode).toProperty("ACCode")
            .map(signedCo).toProperty("signedCo")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default int insertSelective(CompanyEntity row) {
        return MyBatis3Utils.insert(this::insert, row, companyEntity, c ->
            c.map(coCode).toPropertyWhenPresent("coCode", row::getCoCode)
            .map(coName).toPropertyWhenPresent("coName", row::getCoName)
            .map(active).toPropertyWhenPresent("active", row::getActive)
            .map(hvStaff).toPropertyWhenPresent("hvStaff", row::getHvStaff)
            .map(ACCode).toPropertyWhenPresent("ACCode", row::getACCode)
            .map(signedCo).toPropertyWhenPresent("signedCo", row::getSignedCo)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default Optional<CompanyEntity> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, companyEntity, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default List<CompanyEntity> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, companyEntity, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default List<CompanyEntity> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, companyEntity, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default Optional<CompanyEntity> selectByPrimaryKey(String coCode_) {
        return selectOne(c ->
            c.where(coCode, isEqualTo(coCode_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, companyEntity, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    static UpdateDSL<UpdateModel> updateAllColumns(CompanyEntity row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(coCode).equalTo(row::getCoCode)
                .set(coName).equalTo(row::getCoName)
                .set(active).equalTo(row::getActive)
                .set(hvStaff).equalTo(row::getHvStaff)
                .set(ACCode).equalTo(row::getACCode)
                .set(signedCo).equalTo(row::getSignedCo);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(CompanyEntity row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(coCode).equalToWhenPresent(row::getCoCode)
                .set(coName).equalToWhenPresent(row::getCoName)
                .set(active).equalToWhenPresent(row::getActive)
                .set(hvStaff).equalToWhenPresent(row::getHvStaff)
                .set(ACCode).equalToWhenPresent(row::getACCode)
                .set(signedCo).equalToWhenPresent(row::getSignedCo);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default int updateByPrimaryKey(CompanyEntity row) {
        return update(c ->
            c.set(coName).equalTo(row::getCoName)
            .set(active).equalTo(row::getActive)
            .set(hvStaff).equalTo(row::getHvStaff)
            .set(ACCode).equalTo(row::getACCode)
            .set(signedCo).equalTo(row::getSignedCo)
            .where(coCode, isEqualTo(row::getCoCode))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.742+08:00", comments="Source Table: tblCo_Entities")
    default int updateByPrimaryKeySelective(CompanyEntity row) {
        return update(c ->
            c.set(coName).equalToWhenPresent(row::getCoName)
            .set(active).equalToWhenPresent(row::getActive)
            .set(hvStaff).equalToWhenPresent(row::getHvStaff)
            .set(ACCode).equalToWhenPresent(row::getACCode)
            .set(signedCo).equalToWhenPresent(row::getSignedCo)
            .where(coCode, isEqualTo(row::getCoCode))
        );
    }
}