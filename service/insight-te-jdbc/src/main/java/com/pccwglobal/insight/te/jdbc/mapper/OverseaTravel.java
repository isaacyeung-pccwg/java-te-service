package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.StringJoiner;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class OverseaTravel implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.OTRefNo")
    @Size(min = 0, max = 8 , message = "length must be between {min} and {max}")
    private String OTRefNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.MasterOT")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer masterOT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.ReqDate")
    @NotNull
    private Date reqDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.CreatedBy")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String createdBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Requester")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String requester;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Position")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String position;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Department")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String department;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.LocalCcy")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String localCcy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Class")
    @NotNull
    private String travelClass;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.DateFrm1")
    private String dateFrm1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.DateTo1")
    private String dateTo1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Dest1")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String dest1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.City1")
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String city1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Flight1")
    private BigDecimal flight1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Reason1")
    @NotNull
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String reason1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Contact1")
    @NotNull
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String contact1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.HotelCh1")
    private BigDecimal hotelCh1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.AirFare1")
    private BigDecimal airFare1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Entertainment1")
    private BigDecimal entertainment1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.InlandExp1")
    @NotNull
    private BigDecimal inlandExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.RecreatExp1")
    @NotNull
    private BigDecimal recreatExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.SelfMealExp1")
    @NotNull
    private BigDecimal selfMealExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp1")
    @NotNull
    private BigDecimal otherTrvlExp1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.DateFrm2")
    private String dateFrm2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.DateTo2")
    private String dateTo2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Dest2")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String dest2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.City2")
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String city2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Flight2")
    private BigDecimal flight2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Reason2")
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String reason2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Contact2")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String contact2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.HotelCh2")
    private BigDecimal hotelCh2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.AirFare2")
    private BigDecimal airFare2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Entertainment2")
    private BigDecimal entertainment2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.InlandExp2")
    @NotNull
    private BigDecimal inlandExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.RecreatExp2")
    @NotNull
    private BigDecimal recreatExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.SelfMealExp2")
    @NotNull
    private BigDecimal selfMealExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp2")
    @NotNull
    private BigDecimal otherTrvlExp2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.DateFrm3")
    private String dateFrm3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.DateTo3")
    private String dateTo3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Dest3")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String dest3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.City3")
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String city3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Flight3")
    private BigDecimal flight3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Reason3")
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String reason3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Contact3")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String contact3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.HotelCh3")
    private BigDecimal hotelCh3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.AirFare3")
    private BigDecimal airFare3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Entertainment3")
    private BigDecimal entertainment3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.InlandExp3")
    @NotNull
    private BigDecimal inlandExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.RecreatExp3")
    @NotNull
    private BigDecimal recreatExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.SelfMealExp3")
    @NotNull
    private BigDecimal selfMealExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp3")
    @NotNull
    private BigDecimal otherTrvlExp3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Balance")
    private BigDecimal balance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.CoverDuty")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String coverDuty;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.NoOfApprover")
    @NotNull
    private Short noOfApprover;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Approver1")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String approver1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Date1")
    @NotNull
    private String date1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status1")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String status1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Approver2")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String approver2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date2")
    @NotNull
    private String date2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status2")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String status2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Approver3")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String approver3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date3")
    @NotNull
    private String date3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status3")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String status3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.SalesApprover")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String salesApprover;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status4")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String status4;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date4")
    @NotNull
    private String date4;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.BUCFO")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String BUCFO;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status5")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String status5;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date5")
    @NotNull
    private String date5;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.CEO")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String CEO;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status6")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String status6;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date6")
    @NotNull
    private String date6;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.ProcessedBy")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String processedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.ProcessDate")
    @NotNull
    private String processDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.ProcessStatus")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String processStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.FormStatus")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String formStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Appr_1st_Esc")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer appr_1st_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Appr_n_Esc")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer appr_n_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Proc_1st_Esc")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer proc_1st_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Proc_n_Esc")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer proc_n_Esc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.JoinEvent")
    private Boolean joinEvent;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar1")
    private BigDecimal hotelStar1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar2")
    private BigDecimal hotelStar2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar3")
    private BigDecimal hotelStar3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApproval")
    private Boolean groupApproval;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupAppr")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String groupAppr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApprStatus")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String groupApprStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApprDate")
    private Date groupApprDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.AddRemark")
    private byte[] addRemark;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.OthrExpDesc")
    @NotNull
    private byte[] othrExpDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HoldReason")
    @NotNull
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String holdReason;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.757+08:00", comments="Source Table: tblOvTrvl")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.OTRefNo")
    public String getOTRefNo() {
        return OTRefNo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withOTRefNo(String OTRefNo) {
        this.setOTRefNo(OTRefNo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.OTRefNo")
    public void setOTRefNo(String OTRefNo) {
        this.OTRefNo = OTRefNo == null ? null : OTRefNo.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.MasterOT")
    public Integer getMasterOT() {
        return masterOT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withMasterOT(Integer masterOT) {
        this.setMasterOT(masterOT);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.MasterOT")
    public void setMasterOT(Integer masterOT) {
        this.masterOT = masterOT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.ReqDate")
    public Date getReqDate() {
        return reqDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withReqDate(Date reqDate) {
        this.setReqDate(reqDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.ReqDate")
    public void setReqDate(Date reqDate) {
        this.reqDate = reqDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.CreatedBy")
    public String getCreatedBy() {
        return createdBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withCreatedBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.CreatedBy")
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy == null ? null : createdBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Requester")
    public String getRequester() {
        return requester;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withRequester(String requester) {
        this.setRequester(requester);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Requester")
    public void setRequester(String requester) {
        this.requester = requester == null ? null : requester.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Position")
    public String getPosition() {
        return position;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withPosition(String position) {
        this.setPosition(position);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Position")
    public void setPosition(String position) {
        this.position = position == null ? null : position.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Department")
    public String getDepartment() {
        return department;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDepartment(String department) {
        this.setDepartment(department);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.Department")
    public void setDepartment(String department) {
        this.department = department == null ? null : department.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.LocalCcy")
    public String getLocalCcy() {
        return localCcy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withLocalCcy(String localCcy) {
        this.setLocalCcy(localCcy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source field: tblOvTrvl.LocalCcy")
    public void setLocalCcy(String localCcy) {
        this.localCcy = localCcy == null ? null : localCcy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Class")
    public String getTravelClass() {
        return travelClass;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withTravelClass(String travelClass) {
        this.setTravelClass(travelClass);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Class")
    public void setTravelClass(String travelClass) {
        this.travelClass = travelClass;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.DateFrm1")
    public String getDateFrm1() {
        return dateFrm1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDateFrm1(String dateFrm1) {
        this.setDateFrm1(dateFrm1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.DateFrm1")
    public void setDateFrm1(String dateFrm1) {
        this.dateFrm1 = dateFrm1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.DateTo1")
    public String getDateTo1() {
        return dateTo1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDateTo1(String dateTo1) {
        this.setDateTo1(dateTo1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.DateTo1")
    public void setDateTo1(String dateTo1) {
        this.dateTo1 = dateTo1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Dest1")
    public String getDest1() {
        return dest1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDest1(String dest1) {
        this.setDest1(dest1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Dest1")
    public void setDest1(String dest1) {
        this.dest1 = dest1 == null ? null : dest1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.City1")
    public String getCity1() {
        return city1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withCity1(String city1) {
        this.setCity1(city1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.City1")
    public void setCity1(String city1) {
        this.city1 = city1 == null ? null : city1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Flight1")
    public BigDecimal getFlight1() {
        return flight1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withFlight1(BigDecimal flight1) {
        this.setFlight1(flight1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Flight1")
    public void setFlight1(BigDecimal flight1) {
        this.flight1 = flight1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Reason1")
    public String getReason1() {
        return reason1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withReason1(String reason1) {
        this.setReason1(reason1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Reason1")
    public void setReason1(String reason1) {
        this.reason1 = reason1 == null ? null : reason1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Contact1")
    public String getContact1() {
        return contact1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withContact1(String contact1) {
        this.setContact1(contact1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.Contact1")
    public void setContact1(String contact1) {
        this.contact1 = contact1 == null ? null : contact1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.HotelCh1")
    public BigDecimal getHotelCh1() {
        return hotelCh1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withHotelCh1(BigDecimal hotelCh1) {
        this.setHotelCh1(hotelCh1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.HotelCh1")
    public void setHotelCh1(BigDecimal hotelCh1) {
        this.hotelCh1 = hotelCh1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.AirFare1")
    public BigDecimal getAirFare1() {
        return airFare1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withAirFare1(BigDecimal airFare1) {
        this.setAirFare1(airFare1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.751+08:00", comments="Source field: tblOvTrvl.AirFare1")
    public void setAirFare1(BigDecimal airFare1) {
        this.airFare1 = airFare1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Entertainment1")
    public BigDecimal getEntertainment1() {
        return entertainment1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withEntertainment1(BigDecimal entertainment1) {
        this.setEntertainment1(entertainment1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Entertainment1")
    public void setEntertainment1(BigDecimal entertainment1) {
        this.entertainment1 = entertainment1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.InlandExp1")
    public BigDecimal getInlandExp1() {
        return inlandExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withInlandExp1(BigDecimal inlandExp1) {
        this.setInlandExp1(inlandExp1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.InlandExp1")
    public void setInlandExp1(BigDecimal inlandExp1) {
        this.inlandExp1 = inlandExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.RecreatExp1")
    public BigDecimal getRecreatExp1() {
        return recreatExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withRecreatExp1(BigDecimal recreatExp1) {
        this.setRecreatExp1(recreatExp1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.RecreatExp1")
    public void setRecreatExp1(BigDecimal recreatExp1) {
        this.recreatExp1 = recreatExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.SelfMealExp1")
    public BigDecimal getSelfMealExp1() {
        return selfMealExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withSelfMealExp1(BigDecimal selfMealExp1) {
        this.setSelfMealExp1(selfMealExp1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.SelfMealExp1")
    public void setSelfMealExp1(BigDecimal selfMealExp1) {
        this.selfMealExp1 = selfMealExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp1")
    public BigDecimal getOtherTrvlExp1() {
        return otherTrvlExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withOtherTrvlExp1(BigDecimal otherTrvlExp1) {
        this.setOtherTrvlExp1(otherTrvlExp1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp1")
    public void setOtherTrvlExp1(BigDecimal otherTrvlExp1) {
        this.otherTrvlExp1 = otherTrvlExp1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.DateFrm2")
    public String getDateFrm2() {
        return dateFrm2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDateFrm2(String dateFrm2) {
        this.setDateFrm2(dateFrm2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.DateFrm2")
    public void setDateFrm2(String dateFrm2) {
        this.dateFrm2 = dateFrm2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.DateTo2")
    public String getDateTo2() {
        return dateTo2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDateTo2(String dateTo2) {
        this.setDateTo2(dateTo2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.DateTo2")
    public void setDateTo2(String dateTo2) {
        this.dateTo2 = dateTo2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Dest2")
    public String getDest2() {
        return dest2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDest2(String dest2) {
        this.setDest2(dest2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Dest2")
    public void setDest2(String dest2) {
        this.dest2 = dest2 == null ? null : dest2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.City2")
    public String getCity2() {
        return city2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withCity2(String city2) {
        this.setCity2(city2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.City2")
    public void setCity2(String city2) {
        this.city2 = city2 == null ? null : city2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Flight2")
    public BigDecimal getFlight2() {
        return flight2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withFlight2(BigDecimal flight2) {
        this.setFlight2(flight2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Flight2")
    public void setFlight2(BigDecimal flight2) {
        this.flight2 = flight2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Reason2")
    public String getReason2() {
        return reason2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withReason2(String reason2) {
        this.setReason2(reason2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.752+08:00", comments="Source field: tblOvTrvl.Reason2")
    public void setReason2(String reason2) {
        this.reason2 = reason2 == null ? null : reason2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Contact2")
    public String getContact2() {
        return contact2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withContact2(String contact2) {
        this.setContact2(contact2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Contact2")
    public void setContact2(String contact2) {
        this.contact2 = contact2 == null ? null : contact2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.HotelCh2")
    public BigDecimal getHotelCh2() {
        return hotelCh2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withHotelCh2(BigDecimal hotelCh2) {
        this.setHotelCh2(hotelCh2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.HotelCh2")
    public void setHotelCh2(BigDecimal hotelCh2) {
        this.hotelCh2 = hotelCh2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.AirFare2")
    public BigDecimal getAirFare2() {
        return airFare2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withAirFare2(BigDecimal airFare2) {
        this.setAirFare2(airFare2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.AirFare2")
    public void setAirFare2(BigDecimal airFare2) {
        this.airFare2 = airFare2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Entertainment2")
    public BigDecimal getEntertainment2() {
        return entertainment2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withEntertainment2(BigDecimal entertainment2) {
        this.setEntertainment2(entertainment2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Entertainment2")
    public void setEntertainment2(BigDecimal entertainment2) {
        this.entertainment2 = entertainment2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.InlandExp2")
    public BigDecimal getInlandExp2() {
        return inlandExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withInlandExp2(BigDecimal inlandExp2) {
        this.setInlandExp2(inlandExp2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.InlandExp2")
    public void setInlandExp2(BigDecimal inlandExp2) {
        this.inlandExp2 = inlandExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.RecreatExp2")
    public BigDecimal getRecreatExp2() {
        return recreatExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withRecreatExp2(BigDecimal recreatExp2) {
        this.setRecreatExp2(recreatExp2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.RecreatExp2")
    public void setRecreatExp2(BigDecimal recreatExp2) {
        this.recreatExp2 = recreatExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.SelfMealExp2")
    public BigDecimal getSelfMealExp2() {
        return selfMealExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withSelfMealExp2(BigDecimal selfMealExp2) {
        this.setSelfMealExp2(selfMealExp2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.SelfMealExp2")
    public void setSelfMealExp2(BigDecimal selfMealExp2) {
        this.selfMealExp2 = selfMealExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp2")
    public BigDecimal getOtherTrvlExp2() {
        return otherTrvlExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withOtherTrvlExp2(BigDecimal otherTrvlExp2) {
        this.setOtherTrvlExp2(otherTrvlExp2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp2")
    public void setOtherTrvlExp2(BigDecimal otherTrvlExp2) {
        this.otherTrvlExp2 = otherTrvlExp2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.DateFrm3")
    public String getDateFrm3() {
        return dateFrm3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDateFrm3(String dateFrm3) {
        this.setDateFrm3(dateFrm3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.DateFrm3")
    public void setDateFrm3(String dateFrm3) {
        this.dateFrm3 = dateFrm3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.DateTo3")
    public String getDateTo3() {
        return dateTo3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDateTo3(String dateTo3) {
        this.setDateTo3(dateTo3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.DateTo3")
    public void setDateTo3(String dateTo3) {
        this.dateTo3 = dateTo3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Dest3")
    public String getDest3() {
        return dest3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDest3(String dest3) {
        this.setDest3(dest3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Dest3")
    public void setDest3(String dest3) {
        this.dest3 = dest3 == null ? null : dest3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.City3")
    public String getCity3() {
        return city3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withCity3(String city3) {
        this.setCity3(city3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.City3")
    public void setCity3(String city3) {
        this.city3 = city3 == null ? null : city3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Flight3")
    public BigDecimal getFlight3() {
        return flight3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withFlight3(BigDecimal flight3) {
        this.setFlight3(flight3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Flight3")
    public void setFlight3(BigDecimal flight3) {
        this.flight3 = flight3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Reason3")
    public String getReason3() {
        return reason3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withReason3(String reason3) {
        this.setReason3(reason3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Reason3")
    public void setReason3(String reason3) {
        this.reason3 = reason3 == null ? null : reason3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Contact3")
    public String getContact3() {
        return contact3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withContact3(String contact3) {
        this.setContact3(contact3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Contact3")
    public void setContact3(String contact3) {
        this.contact3 = contact3 == null ? null : contact3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.HotelCh3")
    public BigDecimal getHotelCh3() {
        return hotelCh3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withHotelCh3(BigDecimal hotelCh3) {
        this.setHotelCh3(hotelCh3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.HotelCh3")
    public void setHotelCh3(BigDecimal hotelCh3) {
        this.hotelCh3 = hotelCh3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.AirFare3")
    public BigDecimal getAirFare3() {
        return airFare3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withAirFare3(BigDecimal airFare3) {
        this.setAirFare3(airFare3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.AirFare3")
    public void setAirFare3(BigDecimal airFare3) {
        this.airFare3 = airFare3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Entertainment3")
    public BigDecimal getEntertainment3() {
        return entertainment3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withEntertainment3(BigDecimal entertainment3) {
        this.setEntertainment3(entertainment3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Entertainment3")
    public void setEntertainment3(BigDecimal entertainment3) {
        this.entertainment3 = entertainment3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.InlandExp3")
    public BigDecimal getInlandExp3() {
        return inlandExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withInlandExp3(BigDecimal inlandExp3) {
        this.setInlandExp3(inlandExp3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.InlandExp3")
    public void setInlandExp3(BigDecimal inlandExp3) {
        this.inlandExp3 = inlandExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.RecreatExp3")
    public BigDecimal getRecreatExp3() {
        return recreatExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withRecreatExp3(BigDecimal recreatExp3) {
        this.setRecreatExp3(recreatExp3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.RecreatExp3")
    public void setRecreatExp3(BigDecimal recreatExp3) {
        this.recreatExp3 = recreatExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.SelfMealExp3")
    public BigDecimal getSelfMealExp3() {
        return selfMealExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withSelfMealExp3(BigDecimal selfMealExp3) {
        this.setSelfMealExp3(selfMealExp3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.SelfMealExp3")
    public void setSelfMealExp3(BigDecimal selfMealExp3) {
        this.selfMealExp3 = selfMealExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp3")
    public BigDecimal getOtherTrvlExp3() {
        return otherTrvlExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withOtherTrvlExp3(BigDecimal otherTrvlExp3) {
        this.setOtherTrvlExp3(otherTrvlExp3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.OtherTrvlExp3")
    public void setOtherTrvlExp3(BigDecimal otherTrvlExp3) {
        this.otherTrvlExp3 = otherTrvlExp3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Balance")
    public BigDecimal getBalance() {
        return balance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withBalance(BigDecimal balance) {
        this.setBalance(balance);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Balance")
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.CoverDuty")
    public String getCoverDuty() {
        return coverDuty;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withCoverDuty(String coverDuty) {
        this.setCoverDuty(coverDuty);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.CoverDuty")
    public void setCoverDuty(String coverDuty) {
        this.coverDuty = coverDuty == null ? null : coverDuty.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.NoOfApprover")
    public Short getNoOfApprover() {
        return noOfApprover;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withNoOfApprover(Short noOfApprover) {
        this.setNoOfApprover(noOfApprover);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.NoOfApprover")
    public void setNoOfApprover(Short noOfApprover) {
        this.noOfApprover = noOfApprover;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Approver1")
    public String getApprover1() {
        return approver1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withApprover1(String approver1) {
        this.setApprover1(approver1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.753+08:00", comments="Source field: tblOvTrvl.Approver1")
    public void setApprover1(String approver1) {
        this.approver1 = approver1 == null ? null : approver1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date1")
    public String getDate1() {
        return date1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDate1(String date1) {
        this.setDate1(date1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date1")
    public void setDate1(String date1) {
        this.date1 = date1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status1")
    public String getStatus1() {
        return status1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withStatus1(String status1) {
        this.setStatus1(status1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status1")
    public void setStatus1(String status1) {
        this.status1 = status1 == null ? null : status1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Approver2")
    public String getApprover2() {
        return approver2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withApprover2(String approver2) {
        this.setApprover2(approver2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Approver2")
    public void setApprover2(String approver2) {
        this.approver2 = approver2 == null ? null : approver2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date2")
    public String getDate2() {
        return date2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDate2(String date2) {
        this.setDate2(date2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date2")
    public void setDate2(String date2) {
        this.date2 = date2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status2")
    public String getStatus2() {
        return status2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withStatus2(String status2) {
        this.setStatus2(status2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status2")
    public void setStatus2(String status2) {
        this.status2 = status2 == null ? null : status2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Approver3")
    public String getApprover3() {
        return approver3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withApprover3(String approver3) {
        this.setApprover3(approver3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Approver3")
    public void setApprover3(String approver3) {
        this.approver3 = approver3 == null ? null : approver3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date3")
    public String getDate3() {
        return date3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDate3(String date3) {
        this.setDate3(date3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date3")
    public void setDate3(String date3) {
        this.date3 = date3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status3")
    public String getStatus3() {
        return status3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withStatus3(String status3) {
        this.setStatus3(status3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status3")
    public void setStatus3(String status3) {
        this.status3 = status3 == null ? null : status3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.SalesApprover")
    public String getSalesApprover() {
        return salesApprover;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withSalesApprover(String salesApprover) {
        this.setSalesApprover(salesApprover);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.SalesApprover")
    public void setSalesApprover(String salesApprover) {
        this.salesApprover = salesApprover == null ? null : salesApprover.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status4")
    public String getStatus4() {
        return status4;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withStatus4(String status4) {
        this.setStatus4(status4);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status4")
    public void setStatus4(String status4) {
        this.status4 = status4 == null ? null : status4.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date4")
    public String getDate4() {
        return date4;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDate4(String date4) {
        this.setDate4(date4);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date4")
    public void setDate4(String date4) {
        this.date4 = date4;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.BUCFO")
    public String getBUCFO() {
        return BUCFO;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withBUCFO(String BUCFO) {
        this.setBUCFO(BUCFO);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.BUCFO")
    public void setBUCFO(String BUCFO) {
        this.BUCFO = BUCFO == null ? null : BUCFO.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status5")
    public String getStatus5() {
        return status5;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withStatus5(String status5) {
        this.setStatus5(status5);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status5")
    public void setStatus5(String status5) {
        this.status5 = status5 == null ? null : status5.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date5")
    public String getDate5() {
        return date5;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDate5(String date5) {
        this.setDate5(date5);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date5")
    public void setDate5(String date5) {
        this.date5 = date5;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.CEO")
    public String getCEO() {
        return CEO;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withCEO(String CEO) {
        this.setCEO(CEO);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.CEO")
    public void setCEO(String CEO) {
        this.CEO = CEO == null ? null : CEO.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status6")
    public String getStatus6() {
        return status6;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withStatus6(String status6) {
        this.setStatus6(status6);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Status6")
    public void setStatus6(String status6) {
        this.status6 = status6 == null ? null : status6.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date6")
    public String getDate6() {
        return date6;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withDate6(String date6) {
        this.setDate6(date6);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.Date6")
    public void setDate6(String date6) {
        this.date6 = date6;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.ProcessedBy")
    public String getProcessedBy() {
        return processedBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withProcessedBy(String processedBy) {
        this.setProcessedBy(processedBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.ProcessedBy")
    public void setProcessedBy(String processedBy) {
        this.processedBy = processedBy == null ? null : processedBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.ProcessDate")
    public String getProcessDate() {
        return processDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withProcessDate(String processDate) {
        this.setProcessDate(processDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.755+08:00", comments="Source field: tblOvTrvl.ProcessDate")
    public void setProcessDate(String processDate) {
        this.processDate = processDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.ProcessStatus")
    public String getProcessStatus() {
        return processStatus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withProcessStatus(String processStatus) {
        this.setProcessStatus(processStatus);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.ProcessStatus")
    public void setProcessStatus(String processStatus) {
        this.processStatus = processStatus == null ? null : processStatus.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.FormStatus")
    public String getFormStatus() {
        return formStatus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withFormStatus(String formStatus) {
        this.setFormStatus(formStatus);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.FormStatus")
    public void setFormStatus(String formStatus) {
        this.formStatus = formStatus == null ? null : formStatus.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Appr_1st_Esc")
    public Integer getAppr_1st_Esc() {
        return appr_1st_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withAppr_1st_Esc(Integer appr_1st_Esc) {
        this.setAppr_1st_Esc(appr_1st_Esc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Appr_1st_Esc")
    public void setAppr_1st_Esc(Integer appr_1st_Esc) {
        this.appr_1st_Esc = appr_1st_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Appr_n_Esc")
    public Integer getAppr_n_Esc() {
        return appr_n_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withAppr_n_Esc(Integer appr_n_Esc) {
        this.setAppr_n_Esc(appr_n_Esc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Appr_n_Esc")
    public void setAppr_n_Esc(Integer appr_n_Esc) {
        this.appr_n_Esc = appr_n_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Proc_1st_Esc")
    public Integer getProc_1st_Esc() {
        return proc_1st_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withProc_1st_Esc(Integer proc_1st_Esc) {
        this.setProc_1st_Esc(proc_1st_Esc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Proc_1st_Esc")
    public void setProc_1st_Esc(Integer proc_1st_Esc) {
        this.proc_1st_Esc = proc_1st_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Proc_n_Esc")
    public Integer getProc_n_Esc() {
        return proc_n_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withProc_n_Esc(Integer proc_n_Esc) {
        this.setProc_n_Esc(proc_n_Esc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.Proc_n_Esc")
    public void setProc_n_Esc(Integer proc_n_Esc) {
        this.proc_n_Esc = proc_n_Esc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.JoinEvent")
    public Boolean getJoinEvent() {
        return joinEvent;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withJoinEvent(Boolean joinEvent) {
        this.setJoinEvent(joinEvent);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.JoinEvent")
    public void setJoinEvent(Boolean joinEvent) {
        this.joinEvent = joinEvent;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar1")
    public BigDecimal getHotelStar1() {
        return hotelStar1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withHotelStar1(BigDecimal hotelStar1) {
        this.setHotelStar1(hotelStar1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar1")
    public void setHotelStar1(BigDecimal hotelStar1) {
        this.hotelStar1 = hotelStar1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar2")
    public BigDecimal getHotelStar2() {
        return hotelStar2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withHotelStar2(BigDecimal hotelStar2) {
        this.setHotelStar2(hotelStar2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar2")
    public void setHotelStar2(BigDecimal hotelStar2) {
        this.hotelStar2 = hotelStar2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar3")
    public BigDecimal getHotelStar3() {
        return hotelStar3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withHotelStar3(BigDecimal hotelStar3) {
        this.setHotelStar3(hotelStar3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HotelStar3")
    public void setHotelStar3(BigDecimal hotelStar3) {
        this.hotelStar3 = hotelStar3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApproval")
    public Boolean getGroupApproval() {
        return groupApproval;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withGroupApproval(Boolean groupApproval) {
        this.setGroupApproval(groupApproval);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApproval")
    public void setGroupApproval(Boolean groupApproval) {
        this.groupApproval = groupApproval;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupAppr")
    public String getGroupAppr() {
        return groupAppr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withGroupAppr(String groupAppr) {
        this.setGroupAppr(groupAppr);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupAppr")
    public void setGroupAppr(String groupAppr) {
        this.groupAppr = groupAppr == null ? null : groupAppr.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApprStatus")
    public String getGroupApprStatus() {
        return groupApprStatus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withGroupApprStatus(String groupApprStatus) {
        this.setGroupApprStatus(groupApprStatus);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApprStatus")
    public void setGroupApprStatus(String groupApprStatus) {
        this.groupApprStatus = groupApprStatus == null ? null : groupApprStatus.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApprDate")
    public Date getGroupApprDate() {
        return groupApprDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withGroupApprDate(Date groupApprDate) {
        this.setGroupApprDate(groupApprDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.GroupApprDate")
    public void setGroupApprDate(Date groupApprDate) {
        this.groupApprDate = groupApprDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.AddRemark")
    public byte[] getAddRemark() {
        return addRemark;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withAddRemark(byte[] addRemark) {
        this.setAddRemark(addRemark);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.AddRemark")
    public void setAddRemark(byte[] addRemark) {
        this.addRemark = addRemark;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.OthrExpDesc")
    public byte[] getOthrExpDesc() {
        return othrExpDesc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withOthrExpDesc(byte[] othrExpDesc) {
        this.setOthrExpDesc(othrExpDesc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.OthrExpDesc")
    public void setOthrExpDesc(byte[] othrExpDesc) {
        this.othrExpDesc = othrExpDesc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HoldReason")
    public String getHoldReason() {
        return holdReason;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public OverseaTravel withHoldReason(String holdReason) {
        this.setHoldReason(holdReason);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source field: tblOvTrvl.HoldReason")
    public void setHoldReason(String holdReason) {
        this.holdReason = holdReason == null ? null : holdReason.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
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
        OverseaTravel other = (OverseaTravel) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getOTRefNo() == null ? other.getOTRefNo() == null : this.getOTRefNo().equals(other.getOTRefNo()))
            && (this.getMasterOT() == null ? other.getMasterOT() == null : this.getMasterOT().equals(other.getMasterOT()))
            && (this.getReqDate() == null ? other.getReqDate() == null : this.getReqDate().equals(other.getReqDate()))
            && (this.getCreatedBy() == null ? other.getCreatedBy() == null : this.getCreatedBy().equals(other.getCreatedBy()))
            && (this.getRequester() == null ? other.getRequester() == null : this.getRequester().equals(other.getRequester()))
            && (this.getPosition() == null ? other.getPosition() == null : this.getPosition().equals(other.getPosition()))
            && (this.getDepartment() == null ? other.getDepartment() == null : this.getDepartment().equals(other.getDepartment()))
            && (this.getLocalCcy() == null ? other.getLocalCcy() == null : this.getLocalCcy().equals(other.getLocalCcy()))
            && (this.getTravelClass() == null ? other.getTravelClass() == null : this.getTravelClass().equals(other.getTravelClass()))
            && (this.getDateFrm1() == null ? other.getDateFrm1() == null : this.getDateFrm1().equals(other.getDateFrm1()))
            && (this.getDateTo1() == null ? other.getDateTo1() == null : this.getDateTo1().equals(other.getDateTo1()))
            && (this.getDest1() == null ? other.getDest1() == null : this.getDest1().equals(other.getDest1()))
            && (this.getCity1() == null ? other.getCity1() == null : this.getCity1().equals(other.getCity1()))
            && (this.getFlight1() == null ? other.getFlight1() == null : this.getFlight1().equals(other.getFlight1()))
            && (this.getReason1() == null ? other.getReason1() == null : this.getReason1().equals(other.getReason1()))
            && (this.getContact1() == null ? other.getContact1() == null : this.getContact1().equals(other.getContact1()))
            && (this.getHotelCh1() == null ? other.getHotelCh1() == null : this.getHotelCh1().equals(other.getHotelCh1()))
            && (this.getAirFare1() == null ? other.getAirFare1() == null : this.getAirFare1().equals(other.getAirFare1()))
            && (this.getEntertainment1() == null ? other.getEntertainment1() == null : this.getEntertainment1().equals(other.getEntertainment1()))
            && (this.getInlandExp1() == null ? other.getInlandExp1() == null : this.getInlandExp1().equals(other.getInlandExp1()))
            && (this.getRecreatExp1() == null ? other.getRecreatExp1() == null : this.getRecreatExp1().equals(other.getRecreatExp1()))
            && (this.getSelfMealExp1() == null ? other.getSelfMealExp1() == null : this.getSelfMealExp1().equals(other.getSelfMealExp1()))
            && (this.getOtherTrvlExp1() == null ? other.getOtherTrvlExp1() == null : this.getOtherTrvlExp1().equals(other.getOtherTrvlExp1()))
            && (this.getDateFrm2() == null ? other.getDateFrm2() == null : this.getDateFrm2().equals(other.getDateFrm2()))
            && (this.getDateTo2() == null ? other.getDateTo2() == null : this.getDateTo2().equals(other.getDateTo2()))
            && (this.getDest2() == null ? other.getDest2() == null : this.getDest2().equals(other.getDest2()))
            && (this.getCity2() == null ? other.getCity2() == null : this.getCity2().equals(other.getCity2()))
            && (this.getFlight2() == null ? other.getFlight2() == null : this.getFlight2().equals(other.getFlight2()))
            && (this.getReason2() == null ? other.getReason2() == null : this.getReason2().equals(other.getReason2()))
            && (this.getContact2() == null ? other.getContact2() == null : this.getContact2().equals(other.getContact2()))
            && (this.getHotelCh2() == null ? other.getHotelCh2() == null : this.getHotelCh2().equals(other.getHotelCh2()))
            && (this.getAirFare2() == null ? other.getAirFare2() == null : this.getAirFare2().equals(other.getAirFare2()))
            && (this.getEntertainment2() == null ? other.getEntertainment2() == null : this.getEntertainment2().equals(other.getEntertainment2()))
            && (this.getInlandExp2() == null ? other.getInlandExp2() == null : this.getInlandExp2().equals(other.getInlandExp2()))
            && (this.getRecreatExp2() == null ? other.getRecreatExp2() == null : this.getRecreatExp2().equals(other.getRecreatExp2()))
            && (this.getSelfMealExp2() == null ? other.getSelfMealExp2() == null : this.getSelfMealExp2().equals(other.getSelfMealExp2()))
            && (this.getOtherTrvlExp2() == null ? other.getOtherTrvlExp2() == null : this.getOtherTrvlExp2().equals(other.getOtherTrvlExp2()))
            && (this.getDateFrm3() == null ? other.getDateFrm3() == null : this.getDateFrm3().equals(other.getDateFrm3()))
            && (this.getDateTo3() == null ? other.getDateTo3() == null : this.getDateTo3().equals(other.getDateTo3()))
            && (this.getDest3() == null ? other.getDest3() == null : this.getDest3().equals(other.getDest3()))
            && (this.getCity3() == null ? other.getCity3() == null : this.getCity3().equals(other.getCity3()))
            && (this.getFlight3() == null ? other.getFlight3() == null : this.getFlight3().equals(other.getFlight3()))
            && (this.getReason3() == null ? other.getReason3() == null : this.getReason3().equals(other.getReason3()))
            && (this.getContact3() == null ? other.getContact3() == null : this.getContact3().equals(other.getContact3()))
            && (this.getHotelCh3() == null ? other.getHotelCh3() == null : this.getHotelCh3().equals(other.getHotelCh3()))
            && (this.getAirFare3() == null ? other.getAirFare3() == null : this.getAirFare3().equals(other.getAirFare3()))
            && (this.getEntertainment3() == null ? other.getEntertainment3() == null : this.getEntertainment3().equals(other.getEntertainment3()))
            && (this.getInlandExp3() == null ? other.getInlandExp3() == null : this.getInlandExp3().equals(other.getInlandExp3()))
            && (this.getRecreatExp3() == null ? other.getRecreatExp3() == null : this.getRecreatExp3().equals(other.getRecreatExp3()))
            && (this.getSelfMealExp3() == null ? other.getSelfMealExp3() == null : this.getSelfMealExp3().equals(other.getSelfMealExp3()))
            && (this.getOtherTrvlExp3() == null ? other.getOtherTrvlExp3() == null : this.getOtherTrvlExp3().equals(other.getOtherTrvlExp3()))
            && (this.getBalance() == null ? other.getBalance() == null : this.getBalance().equals(other.getBalance()))
            && (this.getCoverDuty() == null ? other.getCoverDuty() == null : this.getCoverDuty().equals(other.getCoverDuty()))
            && (this.getNoOfApprover() == null ? other.getNoOfApprover() == null : this.getNoOfApprover().equals(other.getNoOfApprover()))
            && (this.getApprover1() == null ? other.getApprover1() == null : this.getApprover1().equals(other.getApprover1()))
            && (this.getDate1() == null ? other.getDate1() == null : this.getDate1().equals(other.getDate1()))
            && (this.getStatus1() == null ? other.getStatus1() == null : this.getStatus1().equals(other.getStatus1()))
            && (this.getApprover2() == null ? other.getApprover2() == null : this.getApprover2().equals(other.getApprover2()))
            && (this.getDate2() == null ? other.getDate2() == null : this.getDate2().equals(other.getDate2()))
            && (this.getStatus2() == null ? other.getStatus2() == null : this.getStatus2().equals(other.getStatus2()))
            && (this.getApprover3() == null ? other.getApprover3() == null : this.getApprover3().equals(other.getApprover3()))
            && (this.getDate3() == null ? other.getDate3() == null : this.getDate3().equals(other.getDate3()))
            && (this.getStatus3() == null ? other.getStatus3() == null : this.getStatus3().equals(other.getStatus3()))
            && (this.getSalesApprover() == null ? other.getSalesApprover() == null : this.getSalesApprover().equals(other.getSalesApprover()))
            && (this.getStatus4() == null ? other.getStatus4() == null : this.getStatus4().equals(other.getStatus4()))
            && (this.getDate4() == null ? other.getDate4() == null : this.getDate4().equals(other.getDate4()))
            && (this.getBUCFO() == null ? other.getBUCFO() == null : this.getBUCFO().equals(other.getBUCFO()))
            && (this.getStatus5() == null ? other.getStatus5() == null : this.getStatus5().equals(other.getStatus5()))
            && (this.getDate5() == null ? other.getDate5() == null : this.getDate5().equals(other.getDate5()))
            && (this.getCEO() == null ? other.getCEO() == null : this.getCEO().equals(other.getCEO()))
            && (this.getStatus6() == null ? other.getStatus6() == null : this.getStatus6().equals(other.getStatus6()))
            && (this.getDate6() == null ? other.getDate6() == null : this.getDate6().equals(other.getDate6()))
            && (this.getProcessedBy() == null ? other.getProcessedBy() == null : this.getProcessedBy().equals(other.getProcessedBy()))
            && (this.getProcessDate() == null ? other.getProcessDate() == null : this.getProcessDate().equals(other.getProcessDate()))
            && (this.getProcessStatus() == null ? other.getProcessStatus() == null : this.getProcessStatus().equals(other.getProcessStatus()))
            && (this.getFormStatus() == null ? other.getFormStatus() == null : this.getFormStatus().equals(other.getFormStatus()))
            && (this.getAppr_1st_Esc() == null ? other.getAppr_1st_Esc() == null : this.getAppr_1st_Esc().equals(other.getAppr_1st_Esc()))
            && (this.getAppr_n_Esc() == null ? other.getAppr_n_Esc() == null : this.getAppr_n_Esc().equals(other.getAppr_n_Esc()))
            && (this.getProc_1st_Esc() == null ? other.getProc_1st_Esc() == null : this.getProc_1st_Esc().equals(other.getProc_1st_Esc()))
            && (this.getProc_n_Esc() == null ? other.getProc_n_Esc() == null : this.getProc_n_Esc().equals(other.getProc_n_Esc()))
            && (this.getJoinEvent() == null ? other.getJoinEvent() == null : this.getJoinEvent().equals(other.getJoinEvent()))
            && (this.getHotelStar1() == null ? other.getHotelStar1() == null : this.getHotelStar1().equals(other.getHotelStar1()))
            && (this.getHotelStar2() == null ? other.getHotelStar2() == null : this.getHotelStar2().equals(other.getHotelStar2()))
            && (this.getHotelStar3() == null ? other.getHotelStar3() == null : this.getHotelStar3().equals(other.getHotelStar3()))
            && (this.getGroupApproval() == null ? other.getGroupApproval() == null : this.getGroupApproval().equals(other.getGroupApproval()))
            && (this.getGroupAppr() == null ? other.getGroupAppr() == null : this.getGroupAppr().equals(other.getGroupAppr()))
            && (this.getGroupApprStatus() == null ? other.getGroupApprStatus() == null : this.getGroupApprStatus().equals(other.getGroupApprStatus()))
            && (this.getGroupApprDate() == null ? other.getGroupApprDate() == null : this.getGroupApprDate().equals(other.getGroupApprDate()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.756+08:00", comments="Source Table: tblOvTrvl")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getOTRefNo() == null) ? 0 : getOTRefNo().hashCode());
        result = prime * result + ((getMasterOT() == null) ? 0 : getMasterOT().hashCode());
        result = prime * result + ((getReqDate() == null) ? 0 : getReqDate().hashCode());
        result = prime * result + ((getCreatedBy() == null) ? 0 : getCreatedBy().hashCode());
        result = prime * result + ((getRequester() == null) ? 0 : getRequester().hashCode());
        result = prime * result + ((getPosition() == null) ? 0 : getPosition().hashCode());
        result = prime * result + ((getDepartment() == null) ? 0 : getDepartment().hashCode());
        result = prime * result + ((getLocalCcy() == null) ? 0 : getLocalCcy().hashCode());
        result = prime * result + ((getTravelClass() == null) ? 0 : getTravelClass().hashCode());
        result = prime * result + ((getDateFrm1() == null) ? 0 : getDateFrm1().hashCode());
        result = prime * result + ((getDateTo1() == null) ? 0 : getDateTo1().hashCode());
        result = prime * result + ((getDest1() == null) ? 0 : getDest1().hashCode());
        result = prime * result + ((getCity1() == null) ? 0 : getCity1().hashCode());
        result = prime * result + ((getFlight1() == null) ? 0 : getFlight1().hashCode());
        result = prime * result + ((getReason1() == null) ? 0 : getReason1().hashCode());
        result = prime * result + ((getContact1() == null) ? 0 : getContact1().hashCode());
        result = prime * result + ((getHotelCh1() == null) ? 0 : getHotelCh1().hashCode());
        result = prime * result + ((getAirFare1() == null) ? 0 : getAirFare1().hashCode());
        result = prime * result + ((getEntertainment1() == null) ? 0 : getEntertainment1().hashCode());
        result = prime * result + ((getInlandExp1() == null) ? 0 : getInlandExp1().hashCode());
        result = prime * result + ((getRecreatExp1() == null) ? 0 : getRecreatExp1().hashCode());
        result = prime * result + ((getSelfMealExp1() == null) ? 0 : getSelfMealExp1().hashCode());
        result = prime * result + ((getOtherTrvlExp1() == null) ? 0 : getOtherTrvlExp1().hashCode());
        result = prime * result + ((getDateFrm2() == null) ? 0 : getDateFrm2().hashCode());
        result = prime * result + ((getDateTo2() == null) ? 0 : getDateTo2().hashCode());
        result = prime * result + ((getDest2() == null) ? 0 : getDest2().hashCode());
        result = prime * result + ((getCity2() == null) ? 0 : getCity2().hashCode());
        result = prime * result + ((getFlight2() == null) ? 0 : getFlight2().hashCode());
        result = prime * result + ((getReason2() == null) ? 0 : getReason2().hashCode());
        result = prime * result + ((getContact2() == null) ? 0 : getContact2().hashCode());
        result = prime * result + ((getHotelCh2() == null) ? 0 : getHotelCh2().hashCode());
        result = prime * result + ((getAirFare2() == null) ? 0 : getAirFare2().hashCode());
        result = prime * result + ((getEntertainment2() == null) ? 0 : getEntertainment2().hashCode());
        result = prime * result + ((getInlandExp2() == null) ? 0 : getInlandExp2().hashCode());
        result = prime * result + ((getRecreatExp2() == null) ? 0 : getRecreatExp2().hashCode());
        result = prime * result + ((getSelfMealExp2() == null) ? 0 : getSelfMealExp2().hashCode());
        result = prime * result + ((getOtherTrvlExp2() == null) ? 0 : getOtherTrvlExp2().hashCode());
        result = prime * result + ((getDateFrm3() == null) ? 0 : getDateFrm3().hashCode());
        result = prime * result + ((getDateTo3() == null) ? 0 : getDateTo3().hashCode());
        result = prime * result + ((getDest3() == null) ? 0 : getDest3().hashCode());
        result = prime * result + ((getCity3() == null) ? 0 : getCity3().hashCode());
        result = prime * result + ((getFlight3() == null) ? 0 : getFlight3().hashCode());
        result = prime * result + ((getReason3() == null) ? 0 : getReason3().hashCode());
        result = prime * result + ((getContact3() == null) ? 0 : getContact3().hashCode());
        result = prime * result + ((getHotelCh3() == null) ? 0 : getHotelCh3().hashCode());
        result = prime * result + ((getAirFare3() == null) ? 0 : getAirFare3().hashCode());
        result = prime * result + ((getEntertainment3() == null) ? 0 : getEntertainment3().hashCode());
        result = prime * result + ((getInlandExp3() == null) ? 0 : getInlandExp3().hashCode());
        result = prime * result + ((getRecreatExp3() == null) ? 0 : getRecreatExp3().hashCode());
        result = prime * result + ((getSelfMealExp3() == null) ? 0 : getSelfMealExp3().hashCode());
        result = prime * result + ((getOtherTrvlExp3() == null) ? 0 : getOtherTrvlExp3().hashCode());
        result = prime * result + ((getBalance() == null) ? 0 : getBalance().hashCode());
        result = prime * result + ((getCoverDuty() == null) ? 0 : getCoverDuty().hashCode());
        result = prime * result + ((getNoOfApprover() == null) ? 0 : getNoOfApprover().hashCode());
        result = prime * result + ((getApprover1() == null) ? 0 : getApprover1().hashCode());
        result = prime * result + ((getDate1() == null) ? 0 : getDate1().hashCode());
        result = prime * result + ((getStatus1() == null) ? 0 : getStatus1().hashCode());
        result = prime * result + ((getApprover2() == null) ? 0 : getApprover2().hashCode());
        result = prime * result + ((getDate2() == null) ? 0 : getDate2().hashCode());
        result = prime * result + ((getStatus2() == null) ? 0 : getStatus2().hashCode());
        result = prime * result + ((getApprover3() == null) ? 0 : getApprover3().hashCode());
        result = prime * result + ((getDate3() == null) ? 0 : getDate3().hashCode());
        result = prime * result + ((getStatus3() == null) ? 0 : getStatus3().hashCode());
        result = prime * result + ((getSalesApprover() == null) ? 0 : getSalesApprover().hashCode());
        result = prime * result + ((getStatus4() == null) ? 0 : getStatus4().hashCode());
        result = prime * result + ((getDate4() == null) ? 0 : getDate4().hashCode());
        result = prime * result + ((getBUCFO() == null) ? 0 : getBUCFO().hashCode());
        result = prime * result + ((getStatus5() == null) ? 0 : getStatus5().hashCode());
        result = prime * result + ((getDate5() == null) ? 0 : getDate5().hashCode());
        result = prime * result + ((getCEO() == null) ? 0 : getCEO().hashCode());
        result = prime * result + ((getStatus6() == null) ? 0 : getStatus6().hashCode());
        result = prime * result + ((getDate6() == null) ? 0 : getDate6().hashCode());
        result = prime * result + ((getProcessedBy() == null) ? 0 : getProcessedBy().hashCode());
        result = prime * result + ((getProcessDate() == null) ? 0 : getProcessDate().hashCode());
        result = prime * result + ((getProcessStatus() == null) ? 0 : getProcessStatus().hashCode());
        result = prime * result + ((getFormStatus() == null) ? 0 : getFormStatus().hashCode());
        result = prime * result + ((getAppr_1st_Esc() == null) ? 0 : getAppr_1st_Esc().hashCode());
        result = prime * result + ((getAppr_n_Esc() == null) ? 0 : getAppr_n_Esc().hashCode());
        result = prime * result + ((getProc_1st_Esc() == null) ? 0 : getProc_1st_Esc().hashCode());
        result = prime * result + ((getProc_n_Esc() == null) ? 0 : getProc_n_Esc().hashCode());
        result = prime * result + ((getJoinEvent() == null) ? 0 : getJoinEvent().hashCode());
        result = prime * result + ((getHotelStar1() == null) ? 0 : getHotelStar1().hashCode());
        result = prime * result + ((getHotelStar2() == null) ? 0 : getHotelStar2().hashCode());
        result = prime * result + ((getHotelStar3() == null) ? 0 : getHotelStar3().hashCode());
        result = prime * result + ((getGroupApproval() == null) ? 0 : getGroupApproval().hashCode());
        result = prime * result + ((getGroupAppr() == null) ? 0 : getGroupAppr().hashCode());
        result = prime * result + ((getGroupApprStatus() == null) ? 0 : getGroupApprStatus().hashCode());
        result = prime * result + ((getGroupApprDate() == null) ? 0 : getGroupApprDate().hashCode());
        return result;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", OverseaTravel.class.getSimpleName() + "[", "]")
                .add("ID=" + ID)
                .add("OTRefNo='" + OTRefNo + "'")
                .add("masterOT=" + masterOT)
                .add("reqDate=" + reqDate)
                .add("createdBy='" + createdBy + "'")
                .add("requester='" + requester + "'")
                .add("position='" + position + "'")
                .add("department='" + department + "'")
                .add("localCcy='" + localCcy + "'")
                .add("travelClass='" + travelClass + "'")
                .add("dateFrm1='" + dateFrm1 + "'")
                .add("dateTo1='" + dateTo1 + "'")
                .add("dest1='" + dest1 + "'")
                .add("city1='" + city1 + "'")
                .add("flight1=" + flight1)
                .add("reason1='" + reason1 + "'")
                .add("contact1='" + contact1 + "'")
                .add("hotelCh1=" + hotelCh1)
                .add("airFare1=" + airFare1)
                .add("entertainment1=" + entertainment1)
                .add("inlandExp1=" + inlandExp1)
                .add("recreatExp1=" + recreatExp1)
                .add("selfMealExp1=" + selfMealExp1)
                .add("otherTrvlExp1=" + otherTrvlExp1)
                .add("dateFrm2='" + dateFrm2 + "'")
                .add("dateTo2='" + dateTo2 + "'")
                .add("dest2='" + dest2 + "'")
                .add("city2='" + city2 + "'")
                .add("flight2=" + flight2)
                .add("reason2='" + reason2 + "'")
                .add("contact2='" + contact2 + "'")
                .add("hotelCh2=" + hotelCh2)
                .add("airFare2=" + airFare2)
                .add("entertainment2=" + entertainment2)
                .add("inlandExp2=" + inlandExp2)
                .add("recreatExp2=" + recreatExp2)
                .add("selfMealExp2=" + selfMealExp2)
                .add("otherTrvlExp2=" + otherTrvlExp2)
                .add("dateFrm3='" + dateFrm3 + "'")
                .add("dateTo3='" + dateTo3 + "'")
                .add("dest3='" + dest3 + "'")
                .add("city3='" + city3 + "'")
                .add("flight3=" + flight3)
                .add("reason3='" + reason3 + "'")
                .add("contact3='" + contact3 + "'")
                .add("hotelCh3=" + hotelCh3)
                .add("airFare3=" + airFare3)
                .add("entertainment3=" + entertainment3)
                .add("inlandExp3=" + inlandExp3)
                .add("recreatExp3=" + recreatExp3)
                .add("selfMealExp3=" + selfMealExp3)
                .add("otherTrvlExp3=" + otherTrvlExp3)
                .add("balance=" + balance)
                .add("coverDuty='" + coverDuty + "'")
                .add("noOfApprover=" + noOfApprover)
                .add("approver1='" + approver1 + "'")
                .add("date1='" + date1 + "'")
                .add("status1='" + status1 + "'")
                .add("approver2='" + approver2 + "'")
                .add("date2='" + date2 + "'")
                .add("status2='" + status2 + "'")
                .add("approver3='" + approver3 + "'")
                .add("date3='" + date3 + "'")
                .add("status3='" + status3 + "'")
                .add("salesApprover='" + salesApprover + "'")
                .add("status4='" + status4 + "'")
                .add("date4='" + date4 + "'")
                .add("BUCFO='" + BUCFO + "'")
                .add("status5='" + status5 + "'")
                .add("date5='" + date5 + "'")
                .add("CEO='" + CEO + "'")
                .add("status6='" + status6 + "'")
                .add("date6='" + date6 + "'")
                .add("processedBy='" + processedBy + "'")
                .add("processDate='" + processDate + "'")
                .add("processStatus='" + processStatus + "'")
                .add("formStatus='" + formStatus + "'")
                .add("appr_1st_Esc=" + appr_1st_Esc)
                .add("appr_n_Esc=" + appr_n_Esc)
                .add("proc_1st_Esc=" + proc_1st_Esc)
                .add("proc_n_Esc=" + proc_n_Esc)
                .add("joinEvent=" + joinEvent)
                .add("hotelStar1=" + hotelStar1)
                .add("hotelStar2=" + hotelStar2)
                .add("hotelStar3=" + hotelStar3)
                .add("groupApproval=" + groupApproval)
                .add("groupAppr='" + groupAppr + "'")
                .add("groupApprStatus='" + groupApprStatus + "'")
                .add("groupApprDate=" + groupApprDate)
                .add("addRemark=" + Arrays.toString(addRemark))
                .add("othrExpDesc=" + Arrays.toString(othrExpDesc))
                .add("holdReason='" + holdReason + "'")
                .toString();
    }
}