package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.StaffRegionDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.StaffRegion;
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
public interface StaffRegionMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    BasicColumn[] selectList = BasicColumn.columnList(ID, regionName, regionParent, active, type, sequence, regionMain, regionLegal);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=String.class)
    int insert(InsertStatementProvider<StaffRegion> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="StaffRegionResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.VARCHAR, id=true),
        @Result(column="RegionName", property="regionName", jdbcType=JdbcType.VARCHAR),
        @Result(column="RegionParent", property="regionParent", jdbcType=JdbcType.VARCHAR),
        @Result(column="Active", property="active", jdbcType=JdbcType.INTEGER),
        @Result(column="Type", property="type", jdbcType=JdbcType.VARCHAR),
        @Result(column="Sequence", property="sequence", jdbcType=JdbcType.INTEGER),
        @Result(column="RegionMain", property="regionMain", jdbcType=JdbcType.VARCHAR),
        @Result(column="RegionLegal", property="regionLegal", jdbcType=JdbcType.VARCHAR)
    })
    List<StaffRegion> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("StaffRegionResult")
    Optional<StaffRegion> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, staffRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, staffRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    default int deleteByPrimaryKey(String ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    default int insert(StaffRegion row) {
        return MyBatis3Utils.insert(this::insert, row, staffRegion, c ->
            c.map(regionName).toProperty("regionName")
            .map(regionParent).toProperty("regionParent")
            .map(active).toProperty("active")
            .map(type).toProperty("type")
            .map(sequence).toProperty("sequence")
            .map(regionMain).toProperty("regionMain")
            .map(regionLegal).toProperty("regionLegal")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    default int insertSelective(StaffRegion row) {
        return MyBatis3Utils.insert(this::insert, row, staffRegion, c ->
            c.map(regionName).toPropertyWhenPresent("regionName", row::getRegionName)
            .map(regionParent).toPropertyWhenPresent("regionParent", row::getRegionParent)
            .map(active).toPropertyWhenPresent("active", row::getActive)
            .map(type).toPropertyWhenPresent("type", row::getType)
            .map(sequence).toPropertyWhenPresent("sequence", row::getSequence)
            .map(regionMain).toPropertyWhenPresent("regionMain", row::getRegionMain)
            .map(regionLegal).toPropertyWhenPresent("regionLegal", row::getRegionLegal)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    default Optional<StaffRegion> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, staffRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    default List<StaffRegion> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, staffRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    default List<StaffRegion> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, staffRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    default Optional<StaffRegion> selectByPrimaryKey(String ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, staffRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    static UpdateDSL<UpdateModel> updateAllColumns(StaffRegion row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(regionName).equalTo(row::getRegionName)
                .set(regionParent).equalTo(row::getRegionParent)
                .set(active).equalTo(row::getActive)
                .set(type).equalTo(row::getType)
                .set(sequence).equalTo(row::getSequence)
                .set(regionMain).equalTo(row::getRegionMain)
                .set(regionLegal).equalTo(row::getRegionLegal);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(StaffRegion row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(regionName).equalToWhenPresent(row::getRegionName)
                .set(regionParent).equalToWhenPresent(row::getRegionParent)
                .set(active).equalToWhenPresent(row::getActive)
                .set(type).equalToWhenPresent(row::getType)
                .set(sequence).equalToWhenPresent(row::getSequence)
                .set(regionMain).equalToWhenPresent(row::getRegionMain)
                .set(regionLegal).equalToWhenPresent(row::getRegionLegal);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    default int updateByPrimaryKey(StaffRegion row) {
        return update(c ->
            c.set(regionName).equalTo(row::getRegionName)
            .set(regionParent).equalTo(row::getRegionParent)
            .set(active).equalTo(row::getActive)
            .set(type).equalTo(row::getType)
            .set(sequence).equalTo(row::getSequence)
            .set(regionMain).equalTo(row::getRegionMain)
            .set(regionLegal).equalTo(row::getRegionLegal)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblStaffRegion")
    default int updateByPrimaryKeySelective(StaffRegion row) {
        return update(c ->
            c.set(regionName).equalToWhenPresent(row::getRegionName)
            .set(regionParent).equalToWhenPresent(row::getRegionParent)
            .set(active).equalToWhenPresent(row::getActive)
            .set(type).equalToWhenPresent(row::getType)
            .set(sequence).equalToWhenPresent(row::getSequence)
            .set(regionMain).equalToWhenPresent(row::getRegionMain)
            .set(regionLegal).equalToWhenPresent(row::getRegionLegal)
            .where(ID, isEqualTo(row::getID))
        );
    }
}