package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class GroupDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    public static final Group group = new Group();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source field: tblGroups.ID")
    public static final SqlColumn<String> ID = group.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source field: tblGroups.GroupsDescription")
    public static final SqlColumn<String> groupsDescription = group.groupsDescription;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source field: tblGroups.Label")
    public static final SqlColumn<Integer> label = group.label;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source field: tblGroups.budget_significance")
    public static final SqlColumn<Boolean> budget_significance = group.budget_significance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source field: tblGroups.region_significance")
    public static final SqlColumn<Boolean> region_significance = group.region_significance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source field: tblGroups.read_write")
    public static final SqlColumn<Byte> read_write = group.read_write;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source field: tblGroups.GroupsDescriptionDetail")
    public static final SqlColumn<String> groupsDescriptionDetail = group.groupsDescriptionDetail;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    public static final class Group extends AliasableSqlTable<Group> {
        public final SqlColumn<String> ID = column("ID", JDBCType.VARCHAR);

        public final SqlColumn<String> groupsDescription = column("GroupsDescription", JDBCType.VARCHAR);

        public final SqlColumn<Integer> label = column("Label", JDBCType.INTEGER);

        public final SqlColumn<Boolean> budget_significance = column("budget_significance", JDBCType.BIT);

        public final SqlColumn<Boolean> region_significance = column("region_significance", JDBCType.BIT);

        public final SqlColumn<Byte> read_write = column("read_write", JDBCType.TINYINT);

        public final SqlColumn<String> groupsDescriptionDetail = column("GroupsDescriptionDetail", JDBCType.VARCHAR);

        public Group() {
            super("tblGroups", Group::new);
        }
    }
}