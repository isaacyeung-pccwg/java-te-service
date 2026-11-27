package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.TitleDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.Title;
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
public interface TitleMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<Title>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    BasicColumn[] selectList = BasicColumn.columnList(ID, titleName);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="TitleResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.CHAR, id=true),
        @Result(column="TitleName", property="titleName", jdbcType=JdbcType.CHAR)
    })
    List<Title> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("TitleResult")
    Optional<Title> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, title, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, title, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    default int deleteByPrimaryKey(String ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default int insert(Title row) {
        return MyBatis3Utils.insert(this::insert, row, title, c ->
            c.map(ID).toProperty("ID")
            .map(titleName).toProperty("titleName")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default int insertMultiple(Collection<Title> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, title, c ->
            c.map(ID).toProperty("ID")
            .map(titleName).toProperty("titleName")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default int insertSelective(Title row) {
        return MyBatis3Utils.insert(this::insert, row, title, c ->
            c.map(ID).toPropertyWhenPresent("ID", row::getID)
            .map(titleName).toPropertyWhenPresent("titleName", row::getTitleName)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default Optional<Title> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, title, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default List<Title> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, title, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default List<Title> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, title, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default Optional<Title> selectByPrimaryKey(String ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, title, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    static UpdateDSL<UpdateModel> updateAllColumns(Title row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalTo(row::getID)
                .set(titleName).equalTo(row::getTitleName);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(Title row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalToWhenPresent(row::getID)
                .set(titleName).equalToWhenPresent(row::getTitleName);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default int updateByPrimaryKey(Title row) {
        return update(c ->
            c.set(titleName).equalTo(row::getTitleName)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblTitle")
    default int updateByPrimaryKeySelective(Title row) {
        return update(c ->
            c.set(titleName).equalToWhenPresent(row::getTitleName)
            .where(ID, isEqualTo(row::getID))
        );
    }
}