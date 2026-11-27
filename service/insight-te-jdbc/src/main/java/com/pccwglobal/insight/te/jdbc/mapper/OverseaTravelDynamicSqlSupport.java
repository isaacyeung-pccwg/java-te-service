package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class OverseaTravelDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source Table: tblOvTrvl")
    public static final OverseaTravel overseaTravel = new OverseaTravel();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.ID")
    public static final SqlColumn<Integer> ID = overseaTravel.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.OTRefNo")
    public static final SqlColumn<String> OTRefNo = overseaTravel.OTRefNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.MasterOT")
    public static final SqlColumn<Integer> masterOT = overseaTravel.masterOT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.ReqDate")
    public static final SqlColumn<Date> reqDate = overseaTravel.reqDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.CreatedBy")
    public static final SqlColumn<String> createdBy = overseaTravel.createdBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Requester")
    public static final SqlColumn<String> requester = overseaTravel.requester;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Position")
    public static final SqlColumn<String> position = overseaTravel.position;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Department")
    public static final SqlColumn<String> department = overseaTravel.department;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.LocalCcy")
    public static final SqlColumn<String> localCcy = overseaTravel.localCcy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Class")
    public static final SqlColumn<String> travelClass = overseaTravel.travelClass;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.DateFrm1")
    public static final SqlColumn<String> dateFrm1 = overseaTravel.dateFrm1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.DateTo1")
    public static final SqlColumn<String> dateTo1 = overseaTravel.dateTo1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Dest1")
    public static final SqlColumn<String> dest1 = overseaTravel.dest1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.City1")
    public static final SqlColumn<String> city1 = overseaTravel.city1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Flight1")
    public static final SqlColumn<BigDecimal> flight1 = overseaTravel.flight1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Reason1")
    public static final SqlColumn<String> reason1 = overseaTravel.reason1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Contact1")
    public static final SqlColumn<String> contact1 = overseaTravel.contact1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.HotelCh1")
    public static final SqlColumn<BigDecimal> hotelCh1 = overseaTravel.hotelCh1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.AirFare1")
    public static final SqlColumn<BigDecimal> airFare1 = overseaTravel.airFare1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Entertainment1")
    public static final SqlColumn<BigDecimal> entertainment1 = overseaTravel.entertainment1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.InlandExp1")
    public static final SqlColumn<BigDecimal> inlandExp1 = overseaTravel.inlandExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.RecreatExp1")
    public static final SqlColumn<BigDecimal> recreatExp1 = overseaTravel.recreatExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.SelfMealExp1")
    public static final SqlColumn<BigDecimal> selfMealExp1 = overseaTravel.selfMealExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp1")
    public static final SqlColumn<BigDecimal> otherTrvlExp1 = overseaTravel.otherTrvlExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.DateFrm2")
    public static final SqlColumn<String> dateFrm2 = overseaTravel.dateFrm2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.DateTo2")
    public static final SqlColumn<String> dateTo2 = overseaTravel.dateTo2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Dest2")
    public static final SqlColumn<String> dest2 = overseaTravel.dest2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.City2")
    public static final SqlColumn<String> city2 = overseaTravel.city2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Flight2")
    public static final SqlColumn<BigDecimal> flight2 = overseaTravel.flight2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Reason2")
    public static final SqlColumn<String> reason2 = overseaTravel.reason2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Contact2")
    public static final SqlColumn<String> contact2 = overseaTravel.contact2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.HotelCh2")
    public static final SqlColumn<BigDecimal> hotelCh2 = overseaTravel.hotelCh2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.AirFare2")
    public static final SqlColumn<BigDecimal> airFare2 = overseaTravel.airFare2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Entertainment2")
    public static final SqlColumn<BigDecimal> entertainment2 = overseaTravel.entertainment2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.InlandExp2")
    public static final SqlColumn<BigDecimal> inlandExp2 = overseaTravel.inlandExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.RecreatExp2")
    public static final SqlColumn<BigDecimal> recreatExp2 = overseaTravel.recreatExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.SelfMealExp2")
    public static final SqlColumn<BigDecimal> selfMealExp2 = overseaTravel.selfMealExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp2")
    public static final SqlColumn<BigDecimal> otherTrvlExp2 = overseaTravel.otherTrvlExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.DateFrm3")
    public static final SqlColumn<String> dateFrm3 = overseaTravel.dateFrm3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.DateTo3")
    public static final SqlColumn<String> dateTo3 = overseaTravel.dateTo3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Dest3")
    public static final SqlColumn<String> dest3 = overseaTravel.dest3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.City3")
    public static final SqlColumn<String> city3 = overseaTravel.city3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Flight3")
    public static final SqlColumn<BigDecimal> flight3 = overseaTravel.flight3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Reason3")
    public static final SqlColumn<String> reason3 = overseaTravel.reason3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Contact3")
    public static final SqlColumn<String> contact3 = overseaTravel.contact3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.HotelCh3")
    public static final SqlColumn<BigDecimal> hotelCh3 = overseaTravel.hotelCh3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.AirFare3")
    public static final SqlColumn<BigDecimal> airFare3 = overseaTravel.airFare3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Entertainment3")
    public static final SqlColumn<BigDecimal> entertainment3 = overseaTravel.entertainment3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.InlandExp3")
    public static final SqlColumn<BigDecimal> inlandExp3 = overseaTravel.inlandExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.RecreatExp3")
    public static final SqlColumn<BigDecimal> recreatExp3 = overseaTravel.recreatExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.SelfMealExp3")
    public static final SqlColumn<BigDecimal> selfMealExp3 = overseaTravel.selfMealExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp3")
    public static final SqlColumn<BigDecimal> otherTrvlExp3 = overseaTravel.otherTrvlExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Balance")
    public static final SqlColumn<BigDecimal> balance = overseaTravel.balance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.CoverDuty")
    public static final SqlColumn<String> coverDuty = overseaTravel.coverDuty;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.NoOfApprover")
    public static final SqlColumn<Short> noOfApprover = overseaTravel.noOfApprover;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Approver1")
    public static final SqlColumn<String> approver1 = overseaTravel.approver1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Date1")
    public static final SqlColumn<String> date1 = overseaTravel.date1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Status1")
    public static final SqlColumn<String> status1 = overseaTravel.status1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Approver2")
    public static final SqlColumn<String> approver2 = overseaTravel.approver2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Date2")
    public static final SqlColumn<String> date2 = overseaTravel.date2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Status2")
    public static final SqlColumn<String> status2 = overseaTravel.status2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Approver3")
    public static final SqlColumn<String> approver3 = overseaTravel.approver3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Date3")
    public static final SqlColumn<String> date3 = overseaTravel.date3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Status3")
    public static final SqlColumn<String> status3 = overseaTravel.status3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.SalesApprover")
    public static final SqlColumn<String> salesApprover = overseaTravel.salesApprover;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Status4")
    public static final SqlColumn<String> status4 = overseaTravel.status4;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Date4")
    public static final SqlColumn<String> date4 = overseaTravel.date4;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.BUCFO")
    public static final SqlColumn<String> BUCFO = overseaTravel.BUCFO;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Status5")
    public static final SqlColumn<String> status5 = overseaTravel.status5;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Date5")
    public static final SqlColumn<String> date5 = overseaTravel.date5;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.CEO")
    public static final SqlColumn<String> CEO = overseaTravel.CEO;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Status6")
    public static final SqlColumn<String> status6 = overseaTravel.status6;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Date6")
    public static final SqlColumn<String> date6 = overseaTravel.date6;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.ProcessedBy")
    public static final SqlColumn<String> processedBy = overseaTravel.processedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.ProcessDate")
    public static final SqlColumn<String> processDate = overseaTravel.processDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.ProcessStatus")
    public static final SqlColumn<String> processStatus = overseaTravel.processStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.FormStatus")
    public static final SqlColumn<String> formStatus = overseaTravel.formStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Appr_1st_Esc")
    public static final SqlColumn<Integer> appr_1st_Esc = overseaTravel.appr_1st_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Appr_n_Esc")
    public static final SqlColumn<Integer> appr_n_Esc = overseaTravel.appr_n_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Proc_1st_Esc")
    public static final SqlColumn<Integer> proc_1st_Esc = overseaTravel.proc_1st_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.Proc_n_Esc")
    public static final SqlColumn<Integer> proc_n_Esc = overseaTravel.proc_n_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.JoinEvent")
    public static final SqlColumn<Boolean> joinEvent = overseaTravel.joinEvent;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source field: tblOvTrvl.HotelStar1")
    public static final SqlColumn<BigDecimal> hotelStar1 = overseaTravel.hotelStar1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.HotelStar2")
    public static final SqlColumn<BigDecimal> hotelStar2 = overseaTravel.hotelStar2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.HotelStar3")
    public static final SqlColumn<BigDecimal> hotelStar3 = overseaTravel.hotelStar3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.GroupApproval")
    public static final SqlColumn<Boolean> groupApproval = overseaTravel.groupApproval;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.GroupAppr")
    public static final SqlColumn<String> groupAppr = overseaTravel.groupAppr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.GroupApprStatus")
    public static final SqlColumn<String> groupApprStatus = overseaTravel.groupApprStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.GroupApprDate")
    public static final SqlColumn<Date> groupApprDate = overseaTravel.groupApprDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.AddRemark")
    public static final SqlColumn<byte[]> addRemark = overseaTravel.addRemark;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.OthrExpDesc")
    public static final SqlColumn<byte[]> othrExpDesc = overseaTravel.othrExpDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source field: tblOvTrvl.HoldReason")
    public static final SqlColumn<String> holdReason = overseaTravel.holdReason;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source Table: tblOvTrvl")
    public static final class OverseaTravel extends AliasableSqlTable<OverseaTravel> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> OTRefNo = column("OTRefNo", JDBCType.VARCHAR);

        public final SqlColumn<Integer> masterOT = column("MasterOT", JDBCType.INTEGER);

        public final SqlColumn<Date> reqDate = column("ReqDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> createdBy = column("CreatedBy", JDBCType.VARCHAR);

        public final SqlColumn<String> requester = column("Requester", JDBCType.VARCHAR);

        public final SqlColumn<String> position = column("Position", JDBCType.VARCHAR);

        public final SqlColumn<String> department = column("Department", JDBCType.CHAR);

        public final SqlColumn<String> localCcy = column("LocalCcy", JDBCType.CHAR);

        public final SqlColumn<String> travelClass = column("Class", JDBCType.VARCHAR);

        public final SqlColumn<String> dateFrm1 = column("DateFrm1", JDBCType.DATE);

        public final SqlColumn<String> dateTo1 = column("DateTo1", JDBCType.DATE);

        public final SqlColumn<String> dest1 = column("Dest1", JDBCType.CHAR);

        public final SqlColumn<String> city1 = column("City1", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> flight1 = column("Flight1", JDBCType.DECIMAL);

        public final SqlColumn<String> reason1 = column("Reason1", JDBCType.VARCHAR);

        public final SqlColumn<String> contact1 = column("Contact1", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> hotelCh1 = column("HotelCh1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> airFare1 = column("AirFare1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> entertainment1 = column("Entertainment1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> inlandExp1 = column("InlandExp1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> recreatExp1 = column("RecreatExp1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> selfMealExp1 = column("SelfMealExp1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> otherTrvlExp1 = column("OtherTrvlExp1", JDBCType.DECIMAL);

        public final SqlColumn<String> dateFrm2 = column("DateFrm2", JDBCType.DATE);

        public final SqlColumn<String> dateTo2 = column("DateTo2", JDBCType.DATE);

        public final SqlColumn<String> dest2 = column("Dest2", JDBCType.CHAR);

        public final SqlColumn<String> city2 = column("City2", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> flight2 = column("Flight2", JDBCType.DECIMAL);

        public final SqlColumn<String> reason2 = column("Reason2", JDBCType.VARCHAR);

        public final SqlColumn<String> contact2 = column("Contact2", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> hotelCh2 = column("HotelCh2", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> airFare2 = column("AirFare2", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> entertainment2 = column("Entertainment2", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> inlandExp2 = column("InlandExp2", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> recreatExp2 = column("RecreatExp2", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> selfMealExp2 = column("SelfMealExp2", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> otherTrvlExp2 = column("OtherTrvlExp2", JDBCType.DECIMAL);

        public final SqlColumn<String> dateFrm3 = column("DateFrm3", JDBCType.DATE);

        public final SqlColumn<String> dateTo3 = column("DateTo3", JDBCType.DATE);

        public final SqlColumn<String> dest3 = column("Dest3", JDBCType.CHAR);

        public final SqlColumn<String> city3 = column("City3", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> flight3 = column("Flight3", JDBCType.DECIMAL);

        public final SqlColumn<String> reason3 = column("Reason3", JDBCType.VARCHAR);

        public final SqlColumn<String> contact3 = column("Contact3", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> hotelCh3 = column("HotelCh3", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> airFare3 = column("AirFare3", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> entertainment3 = column("Entertainment3", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> inlandExp3 = column("InlandExp3", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> recreatExp3 = column("RecreatExp3", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> selfMealExp3 = column("SelfMealExp3", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> otherTrvlExp3 = column("OtherTrvlExp3", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> balance = column("Balance", JDBCType.DECIMAL);

        public final SqlColumn<String> coverDuty = column("CoverDuty", JDBCType.VARCHAR);

        public final SqlColumn<Short> noOfApprover = column("NoOfApprover", JDBCType.SMALLINT);

        public final SqlColumn<String> approver1 = column("Approver1", JDBCType.VARCHAR);

        public final SqlColumn<String> date1 = column("Date1", JDBCType.TIMESTAMP);

        public final SqlColumn<String> status1 = column("Status1", JDBCType.CHAR);

        public final SqlColumn<String> approver2 = column("Approver2", JDBCType.VARCHAR);

        public final SqlColumn<String> date2 = column("Date2", JDBCType.TIMESTAMP);

        public final SqlColumn<String> status2 = column("Status2", JDBCType.CHAR);

        public final SqlColumn<String> approver3 = column("Approver3", JDBCType.VARCHAR);

        public final SqlColumn<String> date3 = column("Date3", JDBCType.TIMESTAMP);

        public final SqlColumn<String> status3 = column("Status3", JDBCType.CHAR);

        public final SqlColumn<String> salesApprover = column("SalesApprover", JDBCType.VARCHAR);

        public final SqlColumn<String> status4 = column("Status4", JDBCType.CHAR);

        public final SqlColumn<String> date4 = column("Date4", JDBCType.TIMESTAMP);

        public final SqlColumn<String> BUCFO = column("BUCFO", JDBCType.VARCHAR);

        public final SqlColumn<String> status5 = column("Status5", JDBCType.CHAR);

        public final SqlColumn<String> date5 = column("Date5", JDBCType.TIMESTAMP);

        public final SqlColumn<String> CEO = column("CEO", JDBCType.VARCHAR);

        public final SqlColumn<String> status6 = column("Status6", JDBCType.CHAR);

        public final SqlColumn<String> date6 = column("Date6", JDBCType.TIMESTAMP);

        public final SqlColumn<String> processedBy = column("ProcessedBy", JDBCType.VARCHAR);

        public final SqlColumn<String> processDate = column("ProcessDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> processStatus = column("ProcessStatus", JDBCType.CHAR);

        public final SqlColumn<String> formStatus = column("FormStatus", JDBCType.CHAR);

        public final SqlColumn<Integer> appr_1st_Esc = column("Appr_1st_Esc", JDBCType.INTEGER);

        public final SqlColumn<Integer> appr_n_Esc = column("Appr_n_Esc", JDBCType.INTEGER);

        public final SqlColumn<Integer> proc_1st_Esc = column("Proc_1st_Esc", JDBCType.INTEGER);

        public final SqlColumn<Integer> proc_n_Esc = column("Proc_n_Esc", JDBCType.INTEGER);

        public final SqlColumn<Boolean> joinEvent = column("JoinEvent", JDBCType.BIT);

        public final SqlColumn<BigDecimal> hotelStar1 = column("HotelStar1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> hotelStar2 = column("HotelStar2", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> hotelStar3 = column("HotelStar3", JDBCType.DECIMAL);

        public final SqlColumn<Boolean> groupApproval = column("GroupApproval", JDBCType.BIT);

        public final SqlColumn<String> groupAppr = column("GroupAppr", JDBCType.VARCHAR);

        public final SqlColumn<String> groupApprStatus = column("GroupApprStatus", JDBCType.CHAR);

        public final SqlColumn<Date> groupApprDate = column("GroupApprDate", JDBCType.TIMESTAMP);

        public final SqlColumn<byte[]> addRemark = column("AddRemark", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> othrExpDesc = column("OthrExpDesc", JDBCType.LONGVARBINARY);

        public final SqlColumn<String> holdReason = column("HoldReason", JDBCType.LONGVARCHAR);

        public OverseaTravel() {
            super("tblOvTrvl", OverseaTravel::new);
        }
    }
}