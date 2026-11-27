package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class SalesRegion implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ID")
    @NotNull
    @Size(min = 0, max = 4 , message = "length must be between {min} and {max}")
    private String ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.Description")
    @NotNull
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.OrderID")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer orderID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ServiceID")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer serviceID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ID")
    public String getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public SalesRegion withID(String ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ID")
    public void setID(String ID) {
        this.ID = ID == null ? null : ID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.Description")
    public String getDescription() {
        return description;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public SalesRegion withDescription(String description) {
        this.setDescription(description);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.Description")
    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.OrderID")
    public Integer getOrderID() {
        return orderID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public SalesRegion withOrderID(Integer orderID) {
        this.setOrderID(orderID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.OrderID")
    public void setOrderID(Integer orderID) {
        this.orderID = orderID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ServiceID")
    public Integer getServiceID() {
        return serviceID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public SalesRegion withServiceID(Integer serviceID) {
        this.setServiceID(serviceID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ServiceID")
    public void setServiceID(Integer serviceID) {
        this.serviceID = serviceID;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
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
        SalesRegion other = (SalesRegion) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getDescription() == null ? other.getDescription() == null : this.getDescription().equals(other.getDescription()))
            && (this.getOrderID() == null ? other.getOrderID() == null : this.getOrderID().equals(other.getOrderID()))
            && (this.getServiceID() == null ? other.getServiceID() == null : this.getServiceID().equals(other.getServiceID()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
        result = prime * result + ((getOrderID() == null) ? 0 : getOrderID().hashCode());
        result = prime * result + ((getServiceID() == null) ? 0 : getServiceID().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", description=").append(description);
        sb.append(", orderID=").append(orderID);
        sb.append(", serviceID=").append(serviceID);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}