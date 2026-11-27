package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

public class GenericCode implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeType")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String codeType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeCat")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String codeCat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.FilterCode")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String filterCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.Sequence")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer sequence;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeValue")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String codeValue;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.Description")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.ActiveFlag")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer activeFlag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeSubcat")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String codeSubcat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeType")
    public String getCodeType() {
        return codeType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withCodeType(String codeType) {
        this.setCodeType(codeType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeType")
    public void setCodeType(String codeType) {
        this.codeType = codeType == null ? null : codeType.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeCat")
    public String getCodeCat() {
        return codeCat;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withCodeCat(String codeCat) {
        this.setCodeCat(codeCat);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeCat")
    public void setCodeCat(String codeCat) {
        this.codeCat = codeCat == null ? null : codeCat.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.FilterCode")
    public String getFilterCode() {
        return filterCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withFilterCode(String filterCode) {
        this.setFilterCode(filterCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.FilterCode")
    public void setFilterCode(String filterCode) {
        this.filterCode = filterCode == null ? null : filterCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.Sequence")
    public Integer getSequence() {
        return sequence;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withSequence(Integer sequence) {
        this.setSequence(sequence);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.Sequence")
    public void setSequence(Integer sequence) {
        this.sequence = sequence;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeValue")
    public String getCodeValue() {
        return codeValue;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withCodeValue(String codeValue) {
        this.setCodeValue(codeValue);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeValue")
    public void setCodeValue(String codeValue) {
        this.codeValue = codeValue == null ? null : codeValue.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.Description")
    public String getDescription() {
        return description;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withDescription(String description) {
        this.setDescription(description);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.Description")
    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.ActiveFlag")
    public Integer getActiveFlag() {
        return activeFlag;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withActiveFlag(Integer activeFlag) {
        this.setActiveFlag(activeFlag);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.ActiveFlag")
    public void setActiveFlag(Integer activeFlag) {
        this.activeFlag = activeFlag;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeSubcat")
    public String getCodeSubcat() {
        return codeSubcat;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public GenericCode withCodeSubcat(String codeSubcat) {
        this.setCodeSubcat(codeSubcat);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source field: tblGenericCode.CodeSubcat")
    public void setCodeSubcat(String codeSubcat) {
        this.codeSubcat = codeSubcat == null ? null : codeSubcat.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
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
        GenericCode other = (GenericCode) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getCodeType() == null ? other.getCodeType() == null : this.getCodeType().equals(other.getCodeType()))
            && (this.getCodeCat() == null ? other.getCodeCat() == null : this.getCodeCat().equals(other.getCodeCat()))
            && (this.getFilterCode() == null ? other.getFilterCode() == null : this.getFilterCode().equals(other.getFilterCode()))
            && (this.getSequence() == null ? other.getSequence() == null : this.getSequence().equals(other.getSequence()))
            && (this.getCodeValue() == null ? other.getCodeValue() == null : this.getCodeValue().equals(other.getCodeValue()))
            && (this.getDescription() == null ? other.getDescription() == null : this.getDescription().equals(other.getDescription()))
            && (this.getActiveFlag() == null ? other.getActiveFlag() == null : this.getActiveFlag().equals(other.getActiveFlag()))
            && (this.getCodeSubcat() == null ? other.getCodeSubcat() == null : this.getCodeSubcat().equals(other.getCodeSubcat()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getCodeType() == null) ? 0 : getCodeType().hashCode());
        result = prime * result + ((getCodeCat() == null) ? 0 : getCodeCat().hashCode());
        result = prime * result + ((getFilterCode() == null) ? 0 : getFilterCode().hashCode());
        result = prime * result + ((getSequence() == null) ? 0 : getSequence().hashCode());
        result = prime * result + ((getCodeValue() == null) ? 0 : getCodeValue().hashCode());
        result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
        result = prime * result + ((getActiveFlag() == null) ? 0 : getActiveFlag().hashCode());
        result = prime * result + ((getCodeSubcat() == null) ? 0 : getCodeSubcat().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", codeType=").append(codeType);
        sb.append(", codeCat=").append(codeCat);
        sb.append(", filterCode=").append(filterCode);
        sb.append(", sequence=").append(sequence);
        sb.append(", codeValue=").append(codeValue);
        sb.append(", description=").append(description);
        sb.append(", activeFlag=").append(activeFlag);
        sb.append(", codeSubcat=").append(codeSubcat);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}