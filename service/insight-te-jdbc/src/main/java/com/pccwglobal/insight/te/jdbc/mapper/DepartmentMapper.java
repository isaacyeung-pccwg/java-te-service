package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.DepartmentDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.Department;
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
public interface DepartmentMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<Department>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    BasicColumn[] selectList = BasicColumn.columnList(ID, deptname, active, module);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="DepartmentResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.CHAR, id=true),
        @Result(column="deptname", property="deptname", jdbcType=JdbcType.CHAR),
        @Result(column="Active", property="active", jdbcType=JdbcType.INTEGER),
        @Result(column="module", property="module", jdbcType=JdbcType.VARCHAR)
    })
    List<Department> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("DepartmentResult")
    Optional<Department> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, department, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, department, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    default int deleteByPrimaryKey(String ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    default int insert(Department row) {
        return MyBatis3Utils.insert(this::insert, row, department, c ->
            c.map(ID).toProperty("ID")
            .map(deptname).toProperty("deptname")
            .map(active).toProperty("active")
            .map(module).toProperty("module")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    default int insertMultiple(Collection<Department> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, department, c ->
            c.map(ID).toProperty("ID")
            .map(deptname).toProperty("deptname")
            .map(active).toProperty("active")
            .map(module).toProperty("module")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    default int insertSelective(Department row) {
        return MyBatis3Utils.insert(this::insert, row, department, c ->
            c.map(ID).toPropertyWhenPresent("ID", row::getID)
            .map(deptname).toPropertyWhenPresent("deptname", row::getDeptname)
            .map(active).toPropertyWhenPresent("active", row::getActive)
            .map(module).toPropertyWhenPresent("module", row::getModule)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    default Optional<Department> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, department, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    default List<Department> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, department, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    default List<Department> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, department, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    default Optional<Department> selectByPrimaryKey(String ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, department, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    static UpdateDSL<UpdateModel> updateAllColumns(Department row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalTo(row::getID)
                .set(deptname).equalTo(row::getDeptname)
                .set(active).equalTo(row::getActive)
                .set(module).equalTo(row::getModule);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(Department row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalToWhenPresent(row::getID)
                .set(deptname).equalToWhenPresent(row::getDeptname)
                .set(active).equalToWhenPresent(row::getActive)
                .set(module).equalToWhenPresent(row::getModule);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    default int updateByPrimaryKey(Department row) {
        return update(c ->
            c.set(deptname).equalTo(row::getDeptname)
            .set(active).equalTo(row::getActive)
            .set(module).equalTo(row::getModule)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblDepartment")
    default int updateByPrimaryKeySelective(Department row) {
        return update(c ->
            c.set(deptname).equalToWhenPresent(row::getDeptname)
            .set(active).equalToWhenPresent(row::getActive)
            .set(module).equalToWhenPresent(row::getModule)
            .where(ID, isEqualTo(row::getID))
        );
    }
}