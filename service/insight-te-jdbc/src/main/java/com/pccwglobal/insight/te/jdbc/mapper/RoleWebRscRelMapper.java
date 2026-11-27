package com.pccwglobal.insight.te.jdbc.mapper;

import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;
import static com.pccwglobal.insight.te.jdbc.mapper.RoleWebRscRelDynamicSqlSupport.*;
import com.pccwglobal.insight.te.jdbc.mapper.RoleWebRscRel;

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
public interface RoleWebRscRelMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblRoleWebRscRel")
    BasicColumn[] selectList = BasicColumn.columnList(webResourceID, roleID, state);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblRoleWebRscRel")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.webResourceID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<RoleWebRscRel> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblRoleWebRscRel")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="RoleWebRscRelResult", value = {
        @Result(column="WEB_RESOURCE_ID", property="webResourceID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="ROLE_ID", property="roleID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="STATE", property="state", jdbcType=JdbcType.INTEGER),

    })
    List<RoleWebRscRel> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblRoleWebRscRel")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("RoleWebRscRelResult")
    Optional<RoleWebRscRel> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblRoleWebRscRel")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, roleWebRscRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblRoleWebRscRel")
    default Optional<RoleWebRscRel> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, roleWebRscRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblRoleWebRscRel")
    default List<RoleWebRscRel> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, roleWebRscRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblRoleWebRscRel")
    default List<RoleWebRscRel> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, roleWebRscRel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.735+08:00", comments="Source Table: tblRoleWebRscRel")
    default Optional<RoleWebRscRel> selectByPrimaryKey(Integer webResourceID_, Integer roleID_) {
        return selectOne(c ->
            c.where(webResourceID, isEqualTo(webResourceID_)).and(roleID, isEqualTo(roleID_))
        );    
    }


}