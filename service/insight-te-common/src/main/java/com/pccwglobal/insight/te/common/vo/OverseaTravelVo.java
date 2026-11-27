package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class OverseaTravelVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.ID")
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer ID;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.OTRefNo")
  @Size(min = 0, max = 8, message = "length must be between {min} and {max}")
  private String OTRefNo;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.MasterOT")
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer masterOT;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.ReqDate")
  @NotNull
  private Date reqDate;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.CreatedBy")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String createdBy;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Requester")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String requester;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Position")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String position;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Department")
  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String department;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.LocalCcy")
  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String localCcy;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Class")
  @NotNull
  private String travelClass;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.DateFrm1")
  private Date dateFrm1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.DateTo1")
  private Date dateTo1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Dest1")
  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String dest1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.City1")
  @Size(min = 0, max = 80, message = "length must be between {min} and {max}")
  private String city1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Flight1")
  private BigDecimal flight1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Reason1")
  @NotNull
  @Size(min = 0, max = 80, message = "length must be between {min} and {max}")
  private String reason1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Contact1")
  @NotNull
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String contact1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.HotelCh1")
  private BigDecimal hotelCh1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.AirFare1")
  private BigDecimal airFare1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.Entertainment1")
  private BigDecimal entertainment1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.InlandExp1")
  @NotNull
  private BigDecimal inlandExp1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp1")
  @NotNull
  private BigDecimal recreatExp1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp1")
  @NotNull
  private BigDecimal selfMealExp1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp1")
  @NotNull
  private BigDecimal otherTrvlExp1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.DateFrm2")
  private Date dateFrm2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.DateTo2")
  private Date dateTo2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.Dest2")
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String dest2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.City2")
  @Size(min = 0, max = 80, message = "length must be between {min} and {max}")
  private String city2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.Flight2")
  private BigDecimal flight2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Reason2")
  @Size(min = 0, max = 80, message = "length must be between {min} and {max}")
  private String reason2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Contact2")
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String contact2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.HotelCh2")
  private BigDecimal hotelCh2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.AirFare2")
  private BigDecimal airFare2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Entertainment2")
  private BigDecimal entertainment2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.InlandExp2")
  @NotNull
  private BigDecimal inlandExp2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp2")
  @NotNull
  private BigDecimal recreatExp2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp2")
  @NotNull
  private BigDecimal selfMealExp2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp2")
  @NotNull
  private BigDecimal otherTrvlExp2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.DateFrm3")
  private Date dateFrm3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.DateTo3")
  private Date dateTo3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.Dest3")
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String dest3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.City3")
  @Size(min = 0, max = 80, message = "length must be between {min} and {max}")
  private String city3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.Flight3")
  private BigDecimal flight3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Reason3")
  @Size(min = 0, max = 80, message = "length must be between {min} and {max}")
  private String reason3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Contact3")
  @Size(min = 0, max = 50, message = "length must be between {min} and {max}")
  private String contact3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.HotelCh3")
  private BigDecimal hotelCh3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.AirFare3")
  private BigDecimal airFare3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Entertainment3")
  private BigDecimal entertainment3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.InlandExp3")
  @NotNull
  private BigDecimal inlandExp3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp3")
  @NotNull
  private BigDecimal recreatExp3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp3")
  @NotNull
  private BigDecimal selfMealExp3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp3")
  @NotNull
  private BigDecimal otherTrvlExp3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Balance")
  private BigDecimal balance;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.CoverDuty")
  @NotNull
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String coverDuty;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.NoOfApprover")
  @NotNull
  private Short noOfApprover;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Approver1")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String approver1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Date1")
  @NotNull
  private Date date1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status1")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String status1;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Approver2")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String approver2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Date2")
  @NotNull
  private Date date2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status2")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String status2;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Approver3")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String approver3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Date3")
  @NotNull
  private Date date3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status3")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String status3;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.SalesApprover")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String salesApprover;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status4")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String status4;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Date4")
  @NotNull
  private Date date4;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.BUCFO")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String BUCFO;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status5")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String status5;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Date5")
  @NotNull
  private Date date5;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.CEO")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String CEO;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status6")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String status6;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Date6")
  @NotNull
  private Date date6;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessedBy")
  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String processedBy;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessDate")
  @NotNull
  private Date processDate;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessStatus")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String processStatus;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.FormStatus")
  @NotNull
  @Size(min = 0, max = 1, message = "length must be between {min} and {max}")
  private String formStatus;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Appr_1st_Esc")
  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer appr_1st_Esc;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Appr_n_Esc")
  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer appr_n_Esc;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Proc_1st_Esc")
  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer proc_1st_Esc;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.Proc_n_Esc")
  @NotNull
  @Max(value = 2147483647, message = "maximum cannot be higher than {value}")
  @Min(value = -2147483648, message = "minimum cannot be lower than {value}")
  private Integer proc_n_Esc;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.JoinEvent")
  private Boolean joinEvent;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.AddRemark")
  private String addRemark;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.OthrExpDesc")
  @NotNull
  private String othrExpDesc;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.HoldReason")
  @NotNull
  @Size(min = 0, max = 65535, message = "length must be between {min} and {max}")
  private String holdReason;

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.ID")
  public Integer getID() {
    return ID;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.ID")
  public void setID(Integer ID) {
    this.ID = ID;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withID(Integer ID) {
    this.setID(ID);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.OTRefNo")
  public String getOTRefNo() {
    return OTRefNo;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.OTRefNo")
  public void setOTRefNo(String OTRefNo) {
    this.OTRefNo = OTRefNo == null ? null : OTRefNo.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withOTRefNo(String OTRefNo) {
    this.setOTRefNo(OTRefNo);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.MasterOT")
  public Integer getMasterOT() {
    return masterOT;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.MasterOT")
  public void setMasterOT(Integer masterOT) {
    this.masterOT = masterOT;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withMasterOT(Integer masterOT) {
    this.setMasterOT(masterOT);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.ReqDate")
  public Date getReqDate() {
    return reqDate;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.ReqDate")
  public void setReqDate(Date reqDate) {
    this.reqDate = reqDate;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withReqDate(Date reqDate) {
    this.setReqDate(reqDate);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.844+10:00",
      comments = "Source field: tblOvTrvl.CreatedBy")
  public String getCreatedBy() {
    return createdBy;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.CreatedBy")
  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy == null ? null : createdBy.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withCreatedBy(String createdBy) {
    this.setCreatedBy(createdBy);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Requester")
  public String getRequester() {
    return requester;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Requester")
  public void setRequester(String requester) {
    this.requester = requester == null ? null : requester.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withRequester(String requester) {
    this.setRequester(requester);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Position")
  public String getPosition() {
    return position;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Position")
  public void setPosition(String position) {
    this.position = position == null ? null : position.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withPosition(String position) {
    this.setPosition(position);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Department")
  public String getDepartment() {
    return department;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Department")
  public void setDepartment(String department) {
    this.department = department == null ? null : department.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDepartment(String department) {
    this.setDepartment(department);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.LocalCcy")
  public String getLocalCcy() {
    return localCcy;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.LocalCcy")
  public void setLocalCcy(String localCcy) {
    this.localCcy = localCcy == null ? null : localCcy.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withLocalCcy(String localCcy) {
    this.setLocalCcy(localCcy);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Class")
  public String getTravelClass() {
    return travelClass;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.Class")
  public void setTravelClass(String travelClass) {
    this.travelClass = travelClass;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withTravelClass(String travelClass) {
    this.setTravelClass(travelClass);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.DateFrm1")
  public Date getDateFrm1() {
    return dateFrm1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source field: tblOvTrvl.DateFrm1")
  public void setDateFrm1(Date dateFrm1) {
    this.dateFrm1 = dateFrm1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.845+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDateFrm1(Date dateFrm1) {
    this.setDateFrm1(dateFrm1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.DateTo1")
  public Date getDateTo1() {
    return dateTo1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.DateTo1")
  public void setDateTo1(Date dateTo1) {
    this.dateTo1 = dateTo1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDateTo1(Date dateTo1) {
    this.setDateTo1(dateTo1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Dest1")
  public String getDest1() {
    return dest1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Dest1")
  public void setDest1(String dest1) {
    this.dest1 = dest1 == null ? null : dest1.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDest1(String dest1) {
    this.setDest1(dest1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.City1")
  public String getCity1() {
    return city1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.City1")
  public void setCity1(String city1) {
    this.city1 = city1 == null ? null : city1.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withCity1(String city1) {
    this.setCity1(city1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Flight1")
  public BigDecimal getFlight1() {
    return flight1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Flight1")
  public void setFlight1(BigDecimal flight1) {
    this.flight1 = flight1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withFlight1(BigDecimal flight1) {
    this.setFlight1(flight1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Reason1")
  public String getReason1() {
    return reason1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Reason1")
  public void setReason1(String reason1) {
    this.reason1 = reason1 == null ? null : reason1.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withReason1(String reason1) {
    this.setReason1(reason1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Contact1")
  public String getContact1() {
    return contact1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source field: tblOvTrvl.Contact1")
  public void setContact1(String contact1) {
    this.contact1 = contact1 == null ? null : contact1.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.846+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withContact1(String contact1) {
    this.setContact1(contact1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.HotelCh1")
  public BigDecimal getHotelCh1() {
    return hotelCh1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.HotelCh1")
  public void setHotelCh1(BigDecimal hotelCh1) {
    this.hotelCh1 = hotelCh1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withHotelCh1(BigDecimal hotelCh1) {
    this.setHotelCh1(hotelCh1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.AirFare1")
  public BigDecimal getAirFare1() {
    return airFare1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.AirFare1")
  public void setAirFare1(BigDecimal airFare1) {
    this.airFare1 = airFare1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withAirFare1(BigDecimal airFare1) {
    this.setAirFare1(airFare1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.Entertainment1")
  public BigDecimal getEntertainment1() {
    return entertainment1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.Entertainment1")
  public void setEntertainment1(BigDecimal entertainment1) {
    this.entertainment1 = entertainment1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withEntertainment1(BigDecimal entertainment1) {
    this.setEntertainment1(entertainment1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.InlandExp1")
  public BigDecimal getInlandExp1() {
    return inlandExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.InlandExp1")
  public void setInlandExp1(BigDecimal inlandExp1) {
    this.inlandExp1 = inlandExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withInlandExp1(BigDecimal inlandExp1) {
    this.setInlandExp1(inlandExp1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp1")
  public BigDecimal getRecreatExp1() {
    return recreatExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp1")
  public void setRecreatExp1(BigDecimal recreatExp1) {
    this.recreatExp1 = recreatExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.847+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withRecreatExp1(BigDecimal recreatExp1) {
    this.setRecreatExp1(recreatExp1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp1")
  public BigDecimal getSelfMealExp1() {
    return selfMealExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp1")
  public void setSelfMealExp1(BigDecimal selfMealExp1) {
    this.selfMealExp1 = selfMealExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withSelfMealExp1(BigDecimal selfMealExp1) {
    this.setSelfMealExp1(selfMealExp1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp1")
  public BigDecimal getOtherTrvlExp1() {
    return otherTrvlExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp1")
  public void setOtherTrvlExp1(BigDecimal otherTrvlExp1) {
    this.otherTrvlExp1 = otherTrvlExp1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withOtherTrvlExp1(BigDecimal otherTrvlExp1) {
    this.setOtherTrvlExp1(otherTrvlExp1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.DateFrm2")
  public Date getDateFrm2() {
    return dateFrm2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.DateFrm2")
  public void setDateFrm2(Date dateFrm2) {
    this.dateFrm2 = dateFrm2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDateFrm2(Date dateFrm2) {
    this.setDateFrm2(dateFrm2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.DateTo2")
  public Date getDateTo2() {
    return dateTo2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.DateTo2")
  public void setDateTo2(Date dateTo2) {
    this.dateTo2 = dateTo2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDateTo2(Date dateTo2) {
    this.setDateTo2(dateTo2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.Dest2")
  public String getDest2() {
    return dest2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.Dest2")
  public void setDest2(String dest2) {
    this.dest2 = dest2 == null ? null : dest2.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDest2(String dest2) {
    this.setDest2(dest2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.City2")
  public String getCity2() {
    return city2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.City2")
  public void setCity2(String city2) {
    this.city2 = city2 == null ? null : city2.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withCity2(String city2) {
    this.setCity2(city2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.Flight2")
  public BigDecimal getFlight2() {
    return flight2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source field: tblOvTrvl.Flight2")
  public void setFlight2(BigDecimal flight2) {
    this.flight2 = flight2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.848+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withFlight2(BigDecimal flight2) {
    this.setFlight2(flight2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Reason2")
  public String getReason2() {
    return reason2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Reason2")
  public void setReason2(String reason2) {
    this.reason2 = reason2 == null ? null : reason2.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withReason2(String reason2) {
    this.setReason2(reason2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Contact2")
  public String getContact2() {
    return contact2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Contact2")
  public void setContact2(String contact2) {
    this.contact2 = contact2 == null ? null : contact2.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withContact2(String contact2) {
    this.setContact2(contact2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.HotelCh2")
  public BigDecimal getHotelCh2() {
    return hotelCh2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.HotelCh2")
  public void setHotelCh2(BigDecimal hotelCh2) {
    this.hotelCh2 = hotelCh2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withHotelCh2(BigDecimal hotelCh2) {
    this.setHotelCh2(hotelCh2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.AirFare2")
  public BigDecimal getAirFare2() {
    return airFare2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.AirFare2")
  public void setAirFare2(BigDecimal airFare2) {
    this.airFare2 = airFare2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withAirFare2(BigDecimal airFare2) {
    this.setAirFare2(airFare2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Entertainment2")
  public BigDecimal getEntertainment2() {
    return entertainment2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.Entertainment2")
  public void setEntertainment2(BigDecimal entertainment2) {
    this.entertainment2 = entertainment2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withEntertainment2(BigDecimal entertainment2) {
    this.setEntertainment2(entertainment2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.InlandExp2")
  public BigDecimal getInlandExp2() {
    return inlandExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.InlandExp2")
  public void setInlandExp2(BigDecimal inlandExp2) {
    this.inlandExp2 = inlandExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withInlandExp2(BigDecimal inlandExp2) {
    this.setInlandExp2(inlandExp2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp2")
  public BigDecimal getRecreatExp2() {
    return recreatExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp2")
  public void setRecreatExp2(BigDecimal recreatExp2) {
    this.recreatExp2 = recreatExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.849+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withRecreatExp2(BigDecimal recreatExp2) {
    this.setRecreatExp2(recreatExp2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp2")
  public BigDecimal getSelfMealExp2() {
    return selfMealExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp2")
  public void setSelfMealExp2(BigDecimal selfMealExp2) {
    this.selfMealExp2 = selfMealExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withSelfMealExp2(BigDecimal selfMealExp2) {
    this.setSelfMealExp2(selfMealExp2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp2")
  public BigDecimal getOtherTrvlExp2() {
    return otherTrvlExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp2")
  public void setOtherTrvlExp2(BigDecimal otherTrvlExp2) {
    this.otherTrvlExp2 = otherTrvlExp2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withOtherTrvlExp2(BigDecimal otherTrvlExp2) {
    this.setOtherTrvlExp2(otherTrvlExp2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.DateFrm3")
  public Date getDateFrm3() {
    return dateFrm3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.DateFrm3")
  public void setDateFrm3(Date dateFrm3) {
    this.dateFrm3 = dateFrm3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDateFrm3(Date dateFrm3) {
    this.setDateFrm3(dateFrm3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.DateTo3")
  public Date getDateTo3() {
    return dateTo3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.DateTo3")
  public void setDateTo3(Date dateTo3) {
    this.dateTo3 = dateTo3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDateTo3(Date dateTo3) {
    this.setDateTo3(dateTo3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.Dest3")
  public String getDest3() {
    return dest3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.Dest3")
  public void setDest3(String dest3) {
    this.dest3 = dest3 == null ? null : dest3.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDest3(String dest3) {
    this.setDest3(dest3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.City3")
  public String getCity3() {
    return city3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.City3")
  public void setCity3(String city3) {
    this.city3 = city3 == null ? null : city3.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withCity3(String city3) {
    this.setCity3(city3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.Flight3")
  public BigDecimal getFlight3() {
    return flight3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.85+10:00",
      comments = "Source field: tblOvTrvl.Flight3")
  public void setFlight3(BigDecimal flight3) {
    this.flight3 = flight3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withFlight3(BigDecimal flight3) {
    this.setFlight3(flight3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Reason3")
  public String getReason3() {
    return reason3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Reason3")
  public void setReason3(String reason3) {
    this.reason3 = reason3 == null ? null : reason3.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withReason3(String reason3) {
    this.setReason3(reason3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Contact3")
  public String getContact3() {
    return contact3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Contact3")
  public void setContact3(String contact3) {
    this.contact3 = contact3 == null ? null : contact3.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withContact3(String contact3) {
    this.setContact3(contact3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.HotelCh3")
  public BigDecimal getHotelCh3() {
    return hotelCh3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.HotelCh3")
  public void setHotelCh3(BigDecimal hotelCh3) {
    this.hotelCh3 = hotelCh3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withHotelCh3(BigDecimal hotelCh3) {
    this.setHotelCh3(hotelCh3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.AirFare3")
  public BigDecimal getAirFare3() {
    return airFare3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.AirFare3")
  public void setAirFare3(BigDecimal airFare3) {
    this.airFare3 = airFare3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withAirFare3(BigDecimal airFare3) {
    this.setAirFare3(airFare3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Entertainment3")
  public BigDecimal getEntertainment3() {
    return entertainment3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.Entertainment3")
  public void setEntertainment3(BigDecimal entertainment3) {
    this.entertainment3 = entertainment3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withEntertainment3(BigDecimal entertainment3) {
    this.setEntertainment3(entertainment3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.InlandExp3")
  public BigDecimal getInlandExp3() {
    return inlandExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.InlandExp3")
  public void setInlandExp3(BigDecimal inlandExp3) {
    this.inlandExp3 = inlandExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withInlandExp3(BigDecimal inlandExp3) {
    this.setInlandExp3(inlandExp3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp3")
  public BigDecimal getRecreatExp3() {
    return recreatExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source field: tblOvTrvl.RecreatExp3")
  public void setRecreatExp3(BigDecimal recreatExp3) {
    this.recreatExp3 = recreatExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.851+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withRecreatExp3(BigDecimal recreatExp3) {
    this.setRecreatExp3(recreatExp3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp3")
  public BigDecimal getSelfMealExp3() {
    return selfMealExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.SelfMealExp3")
  public void setSelfMealExp3(BigDecimal selfMealExp3) {
    this.selfMealExp3 = selfMealExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withSelfMealExp3(BigDecimal selfMealExp3) {
    this.setSelfMealExp3(selfMealExp3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp3")
  public BigDecimal getOtherTrvlExp3() {
    return otherTrvlExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.OtherTrvlExp3")
  public void setOtherTrvlExp3(BigDecimal otherTrvlExp3) {
    this.otherTrvlExp3 = otherTrvlExp3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withOtherTrvlExp3(BigDecimal otherTrvlExp3) {
    this.setOtherTrvlExp3(otherTrvlExp3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Balance")
  public BigDecimal getBalance() {
    return balance;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Balance")
  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withBalance(BigDecimal balance) {
    this.setBalance(balance);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.CoverDuty")
  public String getCoverDuty() {
    return coverDuty;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.CoverDuty")
  public void setCoverDuty(String coverDuty) {
    this.coverDuty = coverDuty == null ? null : coverDuty.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withCoverDuty(String coverDuty) {
    this.setCoverDuty(coverDuty);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.NoOfApprover")
  public Short getNoOfApprover() {
    return noOfApprover;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.NoOfApprover")
  public void setNoOfApprover(Short noOfApprover) {
    this.noOfApprover = noOfApprover;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withNoOfApprover(Short noOfApprover) {
    this.setNoOfApprover(noOfApprover);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Approver1")
  public String getApprover1() {
    return approver1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Approver1")
  public void setApprover1(String approver1) {
    this.approver1 = approver1 == null ? null : approver1.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withApprover1(String approver1) {
    this.setApprover1(approver1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Date1")
  public Date getDate1() {
    return date1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source field: tblOvTrvl.Date1")
  public void setDate1(Date date1) {
    this.date1 = date1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.852+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDate1(Date date1) {
    this.setDate1(date1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status1")
  public String getStatus1() {
    return status1;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status1")
  public void setStatus1(String status1) {
    this.status1 = status1 == null ? null : status1.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withStatus1(String status1) {
    this.setStatus1(status1);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Approver2")
  public String getApprover2() {
    return approver2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Approver2")
  public void setApprover2(String approver2) {
    this.approver2 = approver2 == null ? null : approver2.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withApprover2(String approver2) {
    this.setApprover2(approver2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Date2")
  public Date getDate2() {
    return date2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Date2")
  public void setDate2(Date date2) {
    this.date2 = date2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDate2(Date date2) {
    this.setDate2(date2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status2")
  public String getStatus2() {
    return status2;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status2")
  public void setStatus2(String status2) {
    this.status2 = status2 == null ? null : status2.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withStatus2(String status2) {
    this.setStatus2(status2);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Approver3")
  public String getApprover3() {
    return approver3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Approver3")
  public void setApprover3(String approver3) {
    this.approver3 = approver3 == null ? null : approver3.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withApprover3(String approver3) {
    this.setApprover3(approver3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Date3")
  public Date getDate3() {
    return date3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Date3")
  public void setDate3(Date date3) {
    this.date3 = date3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDate3(Date date3) {
    this.setDate3(date3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status3")
  public String getStatus3() {
    return status3;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source field: tblOvTrvl.Status3")
  public void setStatus3(String status3) {
    this.status3 = status3 == null ? null : status3.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.853+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withStatus3(String status3) {
    this.setStatus3(status3);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.SalesApprover")
  public String getSalesApprover() {
    return salesApprover;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.SalesApprover")
  public void setSalesApprover(String salesApprover) {
    this.salesApprover = salesApprover == null ? null : salesApprover.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withSalesApprover(String salesApprover) {
    this.setSalesApprover(salesApprover);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status4")
  public String getStatus4() {
    return status4;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status4")
  public void setStatus4(String status4) {
    this.status4 = status4 == null ? null : status4.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withStatus4(String status4) {
    this.setStatus4(status4);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Date4")
  public Date getDate4() {
    return date4;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Date4")
  public void setDate4(Date date4) {
    this.date4 = date4;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDate4(Date date4) {
    this.setDate4(date4);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.BUCFO")
  public String getBUCFO() {
    return BUCFO;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.BUCFO")
  public void setBUCFO(String BUCFO) {
    this.BUCFO = BUCFO == null ? null : BUCFO.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withBUCFO(String BUCFO) {
    this.setBUCFO(BUCFO);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status5")
  public String getStatus5() {
    return status5;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status5")
  public void setStatus5(String status5) {
    this.status5 = status5 == null ? null : status5.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withStatus5(String status5) {
    this.setStatus5(status5);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Date5")
  public Date getDate5() {
    return date5;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Date5")
  public void setDate5(Date date5) {
    this.date5 = date5;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDate5(Date date5) {
    this.setDate5(date5);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.CEO")
  public String getCEO() {
    return CEO;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.CEO")
  public void setCEO(String CEO) {
    this.CEO = CEO == null ? null : CEO.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withCEO(String CEO) {
    this.setCEO(CEO);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status6")
  public String getStatus6() {
    return status6;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.854+10:00",
      comments = "Source field: tblOvTrvl.Status6")
  public void setStatus6(String status6) {
    this.status6 = status6 == null ? null : status6.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withStatus6(String status6) {
    this.setStatus6(status6);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Date6")
  public Date getDate6() {
    return date6;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Date6")
  public void setDate6(Date date6) {
    this.date6 = date6;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withDate6(Date date6) {
    this.setDate6(date6);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessedBy")
  public String getProcessedBy() {
    return processedBy;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessedBy")
  public void setProcessedBy(String processedBy) {
    this.processedBy = processedBy == null ? null : processedBy.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withProcessedBy(String processedBy) {
    this.setProcessedBy(processedBy);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessDate")
  public Date getProcessDate() {
    return processDate;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessDate")
  public void setProcessDate(Date processDate) {
    this.processDate = processDate;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withProcessDate(Date processDate) {
    this.setProcessDate(processDate);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessStatus")
  public String getProcessStatus() {
    return processStatus;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.ProcessStatus")
  public void setProcessStatus(String processStatus) {
    this.processStatus = processStatus == null ? null : processStatus.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withProcessStatus(String processStatus) {
    this.setProcessStatus(processStatus);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.FormStatus")
  public String getFormStatus() {
    return formStatus;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.FormStatus")
  public void setFormStatus(String formStatus) {
    this.formStatus = formStatus == null ? null : formStatus.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withFormStatus(String formStatus) {
    this.setFormStatus(formStatus);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Appr_1st_Esc")
  public Integer getAppr_1st_Esc() {
    return appr_1st_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Appr_1st_Esc")
  public void setAppr_1st_Esc(Integer appr_1st_Esc) {
    this.appr_1st_Esc = appr_1st_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withAppr_1st_Esc(Integer appr_1st_Esc) {
    this.setAppr_1st_Esc(appr_1st_Esc);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Appr_n_Esc")
  public Integer getAppr_n_Esc() {
    return appr_n_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Appr_n_Esc")
  public void setAppr_n_Esc(Integer appr_n_Esc) {
    this.appr_n_Esc = appr_n_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withAppr_n_Esc(Integer appr_n_Esc) {
    this.setAppr_n_Esc(appr_n_Esc);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.855+10:00",
      comments = "Source field: tblOvTrvl.Proc_1st_Esc")
  public Integer getProc_1st_Esc() {
    return proc_1st_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.Proc_1st_Esc")
  public void setProc_1st_Esc(Integer proc_1st_Esc) {
    this.proc_1st_Esc = proc_1st_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withProc_1st_Esc(Integer proc_1st_Esc) {
    this.setProc_1st_Esc(proc_1st_Esc);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.Proc_n_Esc")
  public Integer getProc_n_Esc() {
    return proc_n_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.Proc_n_Esc")
  public void setProc_n_Esc(Integer proc_n_Esc) {
    this.proc_n_Esc = proc_n_Esc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withProc_n_Esc(Integer proc_n_Esc) {
    this.setProc_n_Esc(proc_n_Esc);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.JoinEvent")
  public Boolean getJoinEvent() {
    return joinEvent;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.JoinEvent")
  public void setJoinEvent(Boolean joinEvent) {
    this.joinEvent = joinEvent;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withJoinEvent(Boolean joinEvent) {
    this.setJoinEvent(joinEvent);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.AddRemark")
  public String getAddRemark() {
    return addRemark;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.AddRemark")
  public void setAddRemark(String addRemark) {
    this.addRemark = addRemark;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withAddRemark(String addRemark) {
    this.setAddRemark(addRemark);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.OthrExpDesc")
  public String getOthrExpDesc() {
    return othrExpDesc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.OthrExpDesc")
  public void setOthrExpDesc(String othrExpDesc) {
    this.othrExpDesc = othrExpDesc;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withOthrExpDesc(String othrExpDesc) {
    this.setOthrExpDesc(othrExpDesc);
    return this;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.HoldReason")
  public String getHoldReason() {
    return holdReason;
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source field: tblOvTrvl.HoldReason")
  public void setHoldReason(String holdReason) {
    this.holdReason = holdReason == null ? null : holdReason.trim();
  }

  @Generated(
      value = "org.mybatis.generator.api.MyBatisGenerator",
      date = "2019-11-26T15:58:03.856+10:00",
      comments = "Source Table: tblOvTrvl")
  public OverseaTravelVo withHoldReason(String holdReason) {
    this.setHoldReason(holdReason);
    return this;
  }
}
