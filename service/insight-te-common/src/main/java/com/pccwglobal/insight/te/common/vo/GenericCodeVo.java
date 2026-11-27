package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

public class GenericCodeVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer ID;

  @Size(min = 0, max = 10, message = "length must be between {min} and {max}")
  private String codeType;

  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String codeCat;

  @Size(min = 0, max = 10, message = "length must be between {min} and {max}")
  private String filterCode;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer sequence;

  @Size(min = 0, max = 100, message = "length must be between {min} and {max}")
  private String codeValue;

  @Size(min = 0, max = 255, message = "length must be between {min} and {max}")
  private String description;

  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer activeFlag;

  @Size(min = 0, max = 10, message = "length must be between {min} and {max}")
  private String codeSubcat;

  public GenericCodeVo withID(Integer ID) {
    this.setID(ID);
    return this;
  }

  public Integer getID() {
    return ID;
  }

  public GenericCodeVo withCodeType(String codeType) {
    this.setCodeType(codeType);
    return this;
  }

  public void setID(Integer ID) {
    this.ID = ID;
  }

  public GenericCodeVo withCodeCat(String codeCat) {
    this.setCodeCat(codeCat);
    return this;
  }

  public GenericCodeVo withFilterCode(String filterCode) {
    this.setFilterCode(filterCode);
    return this;
  }

  public String getCodeType() {
    return codeType;
  }

  public GenericCodeVo withSequence(Integer sequence) {
    this.setSequence(sequence);
    return this;
  }

  public void setCodeType(String codeType) {
    this.codeType = codeType == null ? null : codeType.trim();
  }

  public GenericCodeVo withCodeValue(String codeValue) {
    this.setCodeValue(codeValue);
    return this;
  }

  public GenericCodeVo withDescription(String description) {
    this.setDescription(description);
    return this;
  }

  public String getCodeCat() {
    return codeCat;
  }

  public GenericCodeVo withActiveFlag(Integer activeFlag) {
    this.setActiveFlag(activeFlag);
    return this;
  }

  public void setCodeCat(String codeCat) {
    this.codeCat = codeCat == null ? null : codeCat.trim();
  }

  public GenericCodeVo withCodeSubcat(String codeSubcat) {
    this.setCodeSubcat(codeSubcat);
    return this;
  }

  public String getFilterCode() {
    return filterCode;
  }

  public void setFilterCode(String filterCode) {
    this.filterCode = filterCode == null ? null : filterCode.trim();
  }

  public Integer getSequence() {
    return sequence;
  }

  public void setSequence(Integer sequence) {
    this.sequence = sequence;
  }

  public String getCodeValue() {
    return codeValue;
  }

  public void setCodeValue(String codeValue) {
    this.codeValue = codeValue == null ? null : codeValue.trim();
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description == null ? null : description.trim();
  }

  public Integer getActiveFlag() {
    return activeFlag;
  }

  public void setActiveFlag(Integer activeFlag) {
    this.activeFlag = activeFlag;
  }

  public String getCodeSubcat() {
    return codeSubcat;
  }

  public void setCodeSubcat(String codeSubcat) {
    this.codeSubcat = codeSubcat == null ? null : codeSubcat.trim();
  }

  @Override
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
    GenericCodeVo other = (GenericCodeVo) that;
    return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
        && (this.getCodeType() == null
            ? other.getCodeType() == null
            : this.getCodeType().equals(other.getCodeType()))
        && (this.getCodeCat() == null
            ? other.getCodeCat() == null
            : this.getCodeCat().equals(other.getCodeCat()))
        && (this.getFilterCode() == null
            ? other.getFilterCode() == null
            : this.getFilterCode().equals(other.getFilterCode()))
        && (this.getSequence() == null
            ? other.getSequence() == null
            : this.getSequence().equals(other.getSequence()))
        && (this.getCodeValue() == null
            ? other.getCodeValue() == null
            : this.getCodeValue().equals(other.getCodeValue()))
        && (this.getDescription() == null
            ? other.getDescription() == null
            : this.getDescription().equals(other.getDescription()))
        && (this.getActiveFlag() == null
            ? other.getActiveFlag() == null
            : this.getActiveFlag().equals(other.getActiveFlag()))
        && (this.getCodeSubcat() == null
            ? other.getCodeSubcat() == null
            : this.getCodeSubcat().equals(other.getCodeSubcat()));
  }

  @Override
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
