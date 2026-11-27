package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class Title implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.ID")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.TitleName")
    @NotNull
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String titleName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.ID")
    public String getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    public Title withID(String ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.ID")
    public void setID(String ID) {
        this.ID = ID == null ? null : ID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.TitleName")
    public String getTitleName() {
        return titleName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    public Title withTitleName(String titleName) {
        this.setTitleName(titleName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.TitleName")
    public void setTitleName(String titleName) {
        this.titleName = titleName == null ? null : titleName.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Title other = (Title) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getTitleName() == null ? other.getTitleName() == null : this.getTitleName().equals(other.getTitleName()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getTitleName() == null) ? 0 : getTitleName().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", titleName=").append(titleName);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}