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

public class StaffInfo implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.LoginName")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String loginName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameFirst")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String staffNameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameLast")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String staffNameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNickname")
    @NotNull
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String staffNickname;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameChinese")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String staffNameChinese;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.ManNo")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String manNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Title")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String title;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateJoined")
    private Date dateJoined;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateQuit")
    private Date dateQuit;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.MaritalStatus")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String maritalStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.PlaceBorn")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String placeBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateBorn")
    private Date dateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Sex")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Nationality")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.HomeAddress")
    @Size(min = 0, max = 250 , message = "length must be between {min} and {max}")
    private String homeAddress;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.OverseaAddress")
    @Size(min = 0, max = 250 , message = "length must be between {min} and {max}")
    private String overseaAddress;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.PhoneHome")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String phoneHome;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.PhoneMobile")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String phoneMobile;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNameFirst")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String spouseNameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNameLast")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String spouseNameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseDateBorn")
    private Date spouseDateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNationality")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String spouseNationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpousePhoneNumber")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String spousePhoneNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1NameFirst")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String child1NameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1NameLast")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String child1NameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1DateBorn")
    private Date child1DateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1Sex")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String child1Sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1Nationality")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String child1Nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2NameFirst")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String child2NameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2NameLast")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String child2NameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2DateBorn")
    private Date child2DateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2Sex")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String child2Sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2Nationality")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String child2Nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3NameFirst")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String child3NameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3NameLast")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String child3NameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3DateBorn")
    private Date child3DateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3Sex")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String child3Sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3Nationality")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String child3Nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameFirst")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String emgNameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameLast")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String emgNameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameChinese")
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String emgNameChinese;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgRelationship")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String emgRelationship;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgPhoneHome")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String emgPhoneHome;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgPhoneMobile")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String emgPhoneMobile;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Grade")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String grade;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LeaveEntitled")
    private BigDecimal leaveEntitled;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LeaveBalance")
    private BigDecimal leaveBalance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LastYrBalance")
    @NotNull
    private BigDecimal lastYrBalance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.floaterleave")
    @NotNull
    private BigDecimal floaterleave;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.MedicalClass")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String medicalClass;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.DateJoinedFund")
    private Date dateJoinedFund;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.OfficeLocation")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String officeLocation;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.WorkPhone")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String workPhone;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Department")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String department;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Password2")
    @NotNull
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String password2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Email")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String email;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Original_Email")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String original_Email;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffACCode")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String staffACCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffCode")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String staffCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CostCentre")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String costCentre;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Type")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.SubRegionID")
    @NotNull
    @Size(min = 0, max = 4 , message = "length must be between {min} and {max}")
    private String subRegionID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LegalEntityID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer legalEntityID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastPwdChange")
    @NotNull
    private Date lastPwdChange;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.AdminChangePWD")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer adminChangePWD;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastEmailAlert")
    @NotNull
    private Date lastEmailAlert;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Disabled")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer disabled;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LoginFail")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer loginFail;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LoginSuccess")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer loginSuccess;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.PrintTime")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer printTime;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IsStaff")
    @NotNull
    @Size(min = 0, max = 5 , message = "length must be between {min} and {max}")
    private String isStaff;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Remedy_Flag")
    @NotNull
    @Size(min = 0, max = 4 , message = "length must be between {min} and {max}")
    private String remedy_Flag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IsTSS")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer isTSS;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.TSS_Team")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String TSS_Team;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.AreaOfRes")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String areaOfRes;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CCC")
    @NotNull
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String CCC;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Company")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String company;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.ldap")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ldap;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.VendorID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer vendorID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.PayCurr")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String payCurr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Fax")
    @NotNull
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String fax;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IpPhone")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String ipPhone;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffNo")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String staffNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Position")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String position;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.NonRegular")
    @NotNull
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String nonRegular;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CreateUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CreateDate")
    private Date createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastUpdUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastUpdDate")
    private Date lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.ReqQueueMDM")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String reqQueueMDM;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.QueueMDMErr")
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String queueMDMErr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.UserType")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer userType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountOwner")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String accountOwner;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.HkidNumber")
    private byte[] hkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PassportNumber")
    private byte[] passportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SpouseHkidNumber")
    private byte[] spouseHkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child1HkidNumber")
    private byte[] child1HkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child1PassportNumber")
    private byte[] child1PassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child2HkidNumber")
    private byte[] child2HkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child2PassportNumber")
    private byte[] child2PassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child3HkidNumber")
    private byte[] child3HkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child3PassportNumber")
    private byte[] child3PassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BankName")
    private byte[] bankName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BankBranch")
    private byte[] bankBranch;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountName")
    private byte[] accountName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountType")
    private byte[] accountType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountNumber")
    private byte[] accountNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountCurrency")
    private byte[] accountCurrency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BasicSalary")
    private byte[] basicSalary;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.HousingAllowance")
    private byte[] housingAllowance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.YearEndBonus")
    private byte[] yearEndBonus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AnnualTotal")
    private byte[] annualTotal;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SalaryCurrency")
    private byte[] salaryCurrency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.GratuityBonus")
    private byte[] gratuityBonus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.ProvidentFund")
    private byte[] providentFund;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SpousePassportNumber")
    private byte[] spousePassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AnnualTotalUS")
    private byte[] annualTotalUS;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Password")
    @NotNull
    private byte[] password;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory1")
    @NotNull
    private byte[] passwordHistory1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory2")
    @NotNull
    private byte[] passwordHistory2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory3")
    @NotNull
    private byte[] passwordHistory3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory4")
    @NotNull
    private byte[] passwordHistory4;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory5")
    @NotNull
    private byte[] passwordHistory5;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PaymentAC")
    private byte[] paymentAC;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.LoginName")
    public String getLoginName() {
        return loginName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLoginName(String loginName) {
        this.setLoginName(loginName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.LoginName")
    public void setLoginName(String loginName) {
        this.loginName = loginName == null ? null : loginName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameFirst")
    public String getStaffNameFirst() {
        return staffNameFirst;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withStaffNameFirst(String staffNameFirst) {
        this.setStaffNameFirst(staffNameFirst);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameFirst")
    public void setStaffNameFirst(String staffNameFirst) {
        this.staffNameFirst = staffNameFirst == null ? null : staffNameFirst.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameLast")
    public String getStaffNameLast() {
        return staffNameLast;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withStaffNameLast(String staffNameLast) {
        this.setStaffNameLast(staffNameLast);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameLast")
    public void setStaffNameLast(String staffNameLast) {
        this.staffNameLast = staffNameLast == null ? null : staffNameLast.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNickname")
    public String getStaffNickname() {
        return staffNickname;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withStaffNickname(String staffNickname) {
        this.setStaffNickname(staffNickname);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNickname")
    public void setStaffNickname(String staffNickname) {
        this.staffNickname = staffNickname == null ? null : staffNickname.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameChinese")
    public String getStaffNameChinese() {
        return staffNameChinese;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withStaffNameChinese(String staffNameChinese) {
        this.setStaffNameChinese(staffNameChinese);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.StaffNameChinese")
    public void setStaffNameChinese(String staffNameChinese) {
        this.staffNameChinese = staffNameChinese == null ? null : staffNameChinese.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.ManNo")
    public String getManNo() {
        return manNo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withManNo(String manNo) {
        this.setManNo(manNo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.ManNo")
    public void setManNo(String manNo) {
        this.manNo = manNo == null ? null : manNo.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Title")
    public String getTitle() {
        return title;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withTitle(String title) {
        this.setTitle(title);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Title")
    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateJoined")
    public Date getDateJoined() {
        return dateJoined;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withDateJoined(Date dateJoined) {
        this.setDateJoined(dateJoined);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateJoined")
    public void setDateJoined(Date dateJoined) {
        this.dateJoined = dateJoined;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateQuit")
    public Date getDateQuit() {
        return dateQuit;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withDateQuit(Date dateQuit) {
        this.setDateQuit(dateQuit);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateQuit")
    public void setDateQuit(Date dateQuit) {
        this.dateQuit = dateQuit;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.MaritalStatus")
    public String getMaritalStatus() {
        return maritalStatus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withMaritalStatus(String maritalStatus) {
        this.setMaritalStatus(maritalStatus);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.MaritalStatus")
    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus == null ? null : maritalStatus.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.PlaceBorn")
    public String getPlaceBorn() {
        return placeBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPlaceBorn(String placeBorn) {
        this.setPlaceBorn(placeBorn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.PlaceBorn")
    public void setPlaceBorn(String placeBorn) {
        this.placeBorn = placeBorn == null ? null : placeBorn.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateBorn")
    public Date getDateBorn() {
        return dateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withDateBorn(Date dateBorn) {
        this.setDateBorn(dateBorn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.DateBorn")
    public void setDateBorn(Date dateBorn) {
        this.dateBorn = dateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Sex")
    public String getSex() {
        return sex;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSex(String sex) {
        this.setSex(sex);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Sex")
    public void setSex(String sex) {
        this.sex = sex == null ? null : sex.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Nationality")
    public String getNationality() {
        return nationality;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withNationality(String nationality) {
        this.setNationality(nationality);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.Nationality")
    public void setNationality(String nationality) {
        this.nationality = nationality == null ? null : nationality.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.HomeAddress")
    public String getHomeAddress() {
        return homeAddress;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withHomeAddress(String homeAddress) {
        this.setHomeAddress(homeAddress);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.HomeAddress")
    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress == null ? null : homeAddress.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source field: tblStaffInfo.OverseaAddress")
    public String getOverseaAddress() {
        return overseaAddress;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withOverseaAddress(String overseaAddress) {
        this.setOverseaAddress(overseaAddress);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.OverseaAddress")
    public void setOverseaAddress(String overseaAddress) {
        this.overseaAddress = overseaAddress == null ? null : overseaAddress.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.PhoneHome")
    public String getPhoneHome() {
        return phoneHome;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPhoneHome(String phoneHome) {
        this.setPhoneHome(phoneHome);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.PhoneHome")
    public void setPhoneHome(String phoneHome) {
        this.phoneHome = phoneHome == null ? null : phoneHome.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.PhoneMobile")
    public String getPhoneMobile() {
        return phoneMobile;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPhoneMobile(String phoneMobile) {
        this.setPhoneMobile(phoneMobile);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.PhoneMobile")
    public void setPhoneMobile(String phoneMobile) {
        this.phoneMobile = phoneMobile == null ? null : phoneMobile.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNameFirst")
    public String getSpouseNameFirst() {
        return spouseNameFirst;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSpouseNameFirst(String spouseNameFirst) {
        this.setSpouseNameFirst(spouseNameFirst);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNameFirst")
    public void setSpouseNameFirst(String spouseNameFirst) {
        this.spouseNameFirst = spouseNameFirst == null ? null : spouseNameFirst.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNameLast")
    public String getSpouseNameLast() {
        return spouseNameLast;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSpouseNameLast(String spouseNameLast) {
        this.setSpouseNameLast(spouseNameLast);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNameLast")
    public void setSpouseNameLast(String spouseNameLast) {
        this.spouseNameLast = spouseNameLast == null ? null : spouseNameLast.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseDateBorn")
    public Date getSpouseDateBorn() {
        return spouseDateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSpouseDateBorn(Date spouseDateBorn) {
        this.setSpouseDateBorn(spouseDateBorn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseDateBorn")
    public void setSpouseDateBorn(Date spouseDateBorn) {
        this.spouseDateBorn = spouseDateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNationality")
    public String getSpouseNationality() {
        return spouseNationality;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSpouseNationality(String spouseNationality) {
        this.setSpouseNationality(spouseNationality);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpouseNationality")
    public void setSpouseNationality(String spouseNationality) {
        this.spouseNationality = spouseNationality == null ? null : spouseNationality.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpousePhoneNumber")
    public String getSpousePhoneNumber() {
        return spousePhoneNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSpousePhoneNumber(String spousePhoneNumber) {
        this.setSpousePhoneNumber(spousePhoneNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.SpousePhoneNumber")
    public void setSpousePhoneNumber(String spousePhoneNumber) {
        this.spousePhoneNumber = spousePhoneNumber == null ? null : spousePhoneNumber.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1NameFirst")
    public String getChild1NameFirst() {
        return child1NameFirst;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild1NameFirst(String child1NameFirst) {
        this.setChild1NameFirst(child1NameFirst);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1NameFirst")
    public void setChild1NameFirst(String child1NameFirst) {
        this.child1NameFirst = child1NameFirst == null ? null : child1NameFirst.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1NameLast")
    public String getChild1NameLast() {
        return child1NameLast;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild1NameLast(String child1NameLast) {
        this.setChild1NameLast(child1NameLast);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1NameLast")
    public void setChild1NameLast(String child1NameLast) {
        this.child1NameLast = child1NameLast == null ? null : child1NameLast.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1DateBorn")
    public Date getChild1DateBorn() {
        return child1DateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild1DateBorn(Date child1DateBorn) {
        this.setChild1DateBorn(child1DateBorn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1DateBorn")
    public void setChild1DateBorn(Date child1DateBorn) {
        this.child1DateBorn = child1DateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1Sex")
    public String getChild1Sex() {
        return child1Sex;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild1Sex(String child1Sex) {
        this.setChild1Sex(child1Sex);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1Sex")
    public void setChild1Sex(String child1Sex) {
        this.child1Sex = child1Sex == null ? null : child1Sex.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1Nationality")
    public String getChild1Nationality() {
        return child1Nationality;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild1Nationality(String child1Nationality) {
        this.setChild1Nationality(child1Nationality);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child1Nationality")
    public void setChild1Nationality(String child1Nationality) {
        this.child1Nationality = child1Nationality == null ? null : child1Nationality.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2NameFirst")
    public String getChild2NameFirst() {
        return child2NameFirst;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild2NameFirst(String child2NameFirst) {
        this.setChild2NameFirst(child2NameFirst);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2NameFirst")
    public void setChild2NameFirst(String child2NameFirst) {
        this.child2NameFirst = child2NameFirst == null ? null : child2NameFirst.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2NameLast")
    public String getChild2NameLast() {
        return child2NameLast;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild2NameLast(String child2NameLast) {
        this.setChild2NameLast(child2NameLast);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2NameLast")
    public void setChild2NameLast(String child2NameLast) {
        this.child2NameLast = child2NameLast == null ? null : child2NameLast.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2DateBorn")
    public Date getChild2DateBorn() {
        return child2DateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild2DateBorn(Date child2DateBorn) {
        this.setChild2DateBorn(child2DateBorn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2DateBorn")
    public void setChild2DateBorn(Date child2DateBorn) {
        this.child2DateBorn = child2DateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2Sex")
    public String getChild2Sex() {
        return child2Sex;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild2Sex(String child2Sex) {
        this.setChild2Sex(child2Sex);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2Sex")
    public void setChild2Sex(String child2Sex) {
        this.child2Sex = child2Sex == null ? null : child2Sex.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2Nationality")
    public String getChild2Nationality() {
        return child2Nationality;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild2Nationality(String child2Nationality) {
        this.setChild2Nationality(child2Nationality);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child2Nationality")
    public void setChild2Nationality(String child2Nationality) {
        this.child2Nationality = child2Nationality == null ? null : child2Nationality.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3NameFirst")
    public String getChild3NameFirst() {
        return child3NameFirst;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild3NameFirst(String child3NameFirst) {
        this.setChild3NameFirst(child3NameFirst);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3NameFirst")
    public void setChild3NameFirst(String child3NameFirst) {
        this.child3NameFirst = child3NameFirst == null ? null : child3NameFirst.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3NameLast")
    public String getChild3NameLast() {
        return child3NameLast;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild3NameLast(String child3NameLast) {
        this.setChild3NameLast(child3NameLast);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3NameLast")
    public void setChild3NameLast(String child3NameLast) {
        this.child3NameLast = child3NameLast == null ? null : child3NameLast.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3DateBorn")
    public Date getChild3DateBorn() {
        return child3DateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild3DateBorn(Date child3DateBorn) {
        this.setChild3DateBorn(child3DateBorn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3DateBorn")
    public void setChild3DateBorn(Date child3DateBorn) {
        this.child3DateBorn = child3DateBorn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3Sex")
    public String getChild3Sex() {
        return child3Sex;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild3Sex(String child3Sex) {
        this.setChild3Sex(child3Sex);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3Sex")
    public void setChild3Sex(String child3Sex) {
        this.child3Sex = child3Sex == null ? null : child3Sex.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3Nationality")
    public String getChild3Nationality() {
        return child3Nationality;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild3Nationality(String child3Nationality) {
        this.setChild3Nationality(child3Nationality);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Child3Nationality")
    public void setChild3Nationality(String child3Nationality) {
        this.child3Nationality = child3Nationality == null ? null : child3Nationality.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameFirst")
    public String getEmgNameFirst() {
        return emgNameFirst;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withEmgNameFirst(String emgNameFirst) {
        this.setEmgNameFirst(emgNameFirst);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameFirst")
    public void setEmgNameFirst(String emgNameFirst) {
        this.emgNameFirst = emgNameFirst == null ? null : emgNameFirst.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameLast")
    public String getEmgNameLast() {
        return emgNameLast;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withEmgNameLast(String emgNameLast) {
        this.setEmgNameLast(emgNameLast);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameLast")
    public void setEmgNameLast(String emgNameLast) {
        this.emgNameLast = emgNameLast == null ? null : emgNameLast.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameChinese")
    public String getEmgNameChinese() {
        return emgNameChinese;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withEmgNameChinese(String emgNameChinese) {
        this.setEmgNameChinese(emgNameChinese);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgNameChinese")
    public void setEmgNameChinese(String emgNameChinese) {
        this.emgNameChinese = emgNameChinese == null ? null : emgNameChinese.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgRelationship")
    public String getEmgRelationship() {
        return emgRelationship;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withEmgRelationship(String emgRelationship) {
        this.setEmgRelationship(emgRelationship);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgRelationship")
    public void setEmgRelationship(String emgRelationship) {
        this.emgRelationship = emgRelationship == null ? null : emgRelationship.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgPhoneHome")
    public String getEmgPhoneHome() {
        return emgPhoneHome;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withEmgPhoneHome(String emgPhoneHome) {
        this.setEmgPhoneHome(emgPhoneHome);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgPhoneHome")
    public void setEmgPhoneHome(String emgPhoneHome) {
        this.emgPhoneHome = emgPhoneHome == null ? null : emgPhoneHome.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgPhoneMobile")
    public String getEmgPhoneMobile() {
        return emgPhoneMobile;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withEmgPhoneMobile(String emgPhoneMobile) {
        this.setEmgPhoneMobile(emgPhoneMobile);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.EmgPhoneMobile")
    public void setEmgPhoneMobile(String emgPhoneMobile) {
        this.emgPhoneMobile = emgPhoneMobile == null ? null : emgPhoneMobile.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Grade")
    public String getGrade() {
        return grade;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withGrade(String grade) {
        this.setGrade(grade);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.Grade")
    public void setGrade(String grade) {
        this.grade = grade == null ? null : grade.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LeaveEntitled")
    public BigDecimal getLeaveEntitled() {
        return leaveEntitled;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLeaveEntitled(BigDecimal leaveEntitled) {
        this.setLeaveEntitled(leaveEntitled);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LeaveEntitled")
    public void setLeaveEntitled(BigDecimal leaveEntitled) {
        this.leaveEntitled = leaveEntitled;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LeaveBalance")
    public BigDecimal getLeaveBalance() {
        return leaveBalance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLeaveBalance(BigDecimal leaveBalance) {
        this.setLeaveBalance(leaveBalance);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LeaveBalance")
    public void setLeaveBalance(BigDecimal leaveBalance) {
        this.leaveBalance = leaveBalance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LastYrBalance")
    public BigDecimal getLastYrBalance() {
        return lastYrBalance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLastYrBalance(BigDecimal lastYrBalance) {
        this.setLastYrBalance(lastYrBalance);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.LastYrBalance")
    public void setLastYrBalance(BigDecimal lastYrBalance) {
        this.lastYrBalance = lastYrBalance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.floaterleave")
    public BigDecimal getFloaterleave() {
        return floaterleave;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withFloaterleave(BigDecimal floaterleave) {
        this.setFloaterleave(floaterleave);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.floaterleave")
    public void setFloaterleave(BigDecimal floaterleave) {
        this.floaterleave = floaterleave;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.MedicalClass")
    public String getMedicalClass() {
        return medicalClass;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withMedicalClass(String medicalClass) {
        this.setMedicalClass(medicalClass);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.MedicalClass")
    public void setMedicalClass(String medicalClass) {
        this.medicalClass = medicalClass == null ? null : medicalClass.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.DateJoinedFund")
    public Date getDateJoinedFund() {
        return dateJoinedFund;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withDateJoinedFund(Date dateJoinedFund) {
        this.setDateJoinedFund(dateJoinedFund);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.DateJoinedFund")
    public void setDateJoinedFund(Date dateJoinedFund) {
        this.dateJoinedFund = dateJoinedFund;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.OfficeLocation")
    public String getOfficeLocation() {
        return officeLocation;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withOfficeLocation(String officeLocation) {
        this.setOfficeLocation(officeLocation);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.764+08:00", comments="Source field: tblStaffInfo.OfficeLocation")
    public void setOfficeLocation(String officeLocation) {
        this.officeLocation = officeLocation == null ? null : officeLocation.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.WorkPhone")
    public String getWorkPhone() {
        return workPhone;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withWorkPhone(String workPhone) {
        this.setWorkPhone(workPhone);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.WorkPhone")
    public void setWorkPhone(String workPhone) {
        this.workPhone = workPhone == null ? null : workPhone.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Department")
    public String getDepartment() {
        return department;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withDepartment(String department) {
        this.setDepartment(department);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Department")
    public void setDepartment(String department) {
        this.department = department == null ? null : department.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Password2")
    public String getPassword2() {
        return password2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPassword2(String password2) {
        this.setPassword2(password2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Password2")
    public void setPassword2(String password2) {
        this.password2 = password2 == null ? null : password2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Email")
    public String getEmail() {
        return email;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withEmail(String email) {
        this.setEmail(email);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Email")
    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Original_Email")
    public String getOriginal_Email() {
        return original_Email;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withOriginal_Email(String original_Email) {
        this.setOriginal_Email(original_Email);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Original_Email")
    public void setOriginal_Email(String original_Email) {
        this.original_Email = original_Email == null ? null : original_Email.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffACCode")
    public String getStaffACCode() {
        return staffACCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withStaffACCode(String staffACCode) {
        this.setStaffACCode(staffACCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffACCode")
    public void setStaffACCode(String staffACCode) {
        this.staffACCode = staffACCode == null ? null : staffACCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffCode")
    public String getStaffCode() {
        return staffCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withStaffCode(String staffCode) {
        this.setStaffCode(staffCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffCode")
    public void setStaffCode(String staffCode) {
        this.staffCode = staffCode == null ? null : staffCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CostCentre")
    public String getCostCentre() {
        return costCentre;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withCostCentre(String costCentre) {
        this.setCostCentre(costCentre);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CostCentre")
    public void setCostCentre(String costCentre) {
        this.costCentre = costCentre == null ? null : costCentre.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Type")
    public String getType() {
        return type;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withType(String type) {
        this.setType(type);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Type")
    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.SubRegionID")
    public String getSubRegionID() {
        return subRegionID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSubRegionID(String subRegionID) {
        this.setSubRegionID(subRegionID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.SubRegionID")
    public void setSubRegionID(String subRegionID) {
        this.subRegionID = subRegionID == null ? null : subRegionID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LegalEntityID")
    public Integer getLegalEntityID() {
        return legalEntityID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLegalEntityID(Integer legalEntityID) {
        this.setLegalEntityID(legalEntityID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LegalEntityID")
    public void setLegalEntityID(Integer legalEntityID) {
        this.legalEntityID = legalEntityID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastPwdChange")
    public Date getLastPwdChange() {
        return lastPwdChange;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLastPwdChange(Date lastPwdChange) {
        this.setLastPwdChange(lastPwdChange);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastPwdChange")
    public void setLastPwdChange(Date lastPwdChange) {
        this.lastPwdChange = lastPwdChange;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.AdminChangePWD")
    public Integer getAdminChangePWD() {
        return adminChangePWD;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAdminChangePWD(Integer adminChangePWD) {
        this.setAdminChangePWD(adminChangePWD);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.AdminChangePWD")
    public void setAdminChangePWD(Integer adminChangePWD) {
        this.adminChangePWD = adminChangePWD;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastEmailAlert")
    public Date getLastEmailAlert() {
        return lastEmailAlert;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLastEmailAlert(Date lastEmailAlert) {
        this.setLastEmailAlert(lastEmailAlert);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastEmailAlert")
    public void setLastEmailAlert(Date lastEmailAlert) {
        this.lastEmailAlert = lastEmailAlert;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Disabled")
    public Integer getDisabled() {
        return disabled;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withDisabled(Integer disabled) {
        this.setDisabled(disabled);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Disabled")
    public void setDisabled(Integer disabled) {
        this.disabled = disabled;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LoginFail")
    public Integer getLoginFail() {
        return loginFail;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLoginFail(Integer loginFail) {
        this.setLoginFail(loginFail);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LoginFail")
    public void setLoginFail(Integer loginFail) {
        this.loginFail = loginFail;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LoginSuccess")
    public Integer getLoginSuccess() {
        return loginSuccess;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLoginSuccess(Integer loginSuccess) {
        this.setLoginSuccess(loginSuccess);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LoginSuccess")
    public void setLoginSuccess(Integer loginSuccess) {
        this.loginSuccess = loginSuccess;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.PrintTime")
    public Integer getPrintTime() {
        return printTime;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPrintTime(Integer printTime) {
        this.setPrintTime(printTime);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.PrintTime")
    public void setPrintTime(Integer printTime) {
        this.printTime = printTime;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IsStaff")
    public String getIsStaff() {
        return isStaff;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withIsStaff(String isStaff) {
        this.setIsStaff(isStaff);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IsStaff")
    public void setIsStaff(String isStaff) {
        this.isStaff = isStaff == null ? null : isStaff.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Remedy_Flag")
    public String getRemedy_Flag() {
        return remedy_Flag;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withRemedy_Flag(String remedy_Flag) {
        this.setRemedy_Flag(remedy_Flag);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Remedy_Flag")
    public void setRemedy_Flag(String remedy_Flag) {
        this.remedy_Flag = remedy_Flag == null ? null : remedy_Flag.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IsTSS")
    public Integer getIsTSS() {
        return isTSS;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withIsTSS(Integer isTSS) {
        this.setIsTSS(isTSS);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IsTSS")
    public void setIsTSS(Integer isTSS) {
        this.isTSS = isTSS;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.TSS_Team")
    public String getTSS_Team() {
        return TSS_Team;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withTSS_Team(String TSS_Team) {
        this.setTSS_Team(TSS_Team);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.TSS_Team")
    public void setTSS_Team(String TSS_Team) {
        this.TSS_Team = TSS_Team == null ? null : TSS_Team.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.AreaOfRes")
    public String getAreaOfRes() {
        return areaOfRes;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAreaOfRes(String areaOfRes) {
        this.setAreaOfRes(areaOfRes);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.AreaOfRes")
    public void setAreaOfRes(String areaOfRes) {
        this.areaOfRes = areaOfRes == null ? null : areaOfRes.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CCC")
    public String getCCC() {
        return CCC;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withCCC(String CCC) {
        this.setCCC(CCC);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CCC")
    public void setCCC(String CCC) {
        this.CCC = CCC == null ? null : CCC.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Company")
    public String getCompany() {
        return company;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withCompany(String company) {
        this.setCompany(company);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Company")
    public void setCompany(String company) {
        this.company = company == null ? null : company.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.ldap")
    public Integer getLdap() {
        return ldap;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLdap(Integer ldap) {
        this.setLdap(ldap);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.ldap")
    public void setLdap(Integer ldap) {
        this.ldap = ldap;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.VendorID")
    public Integer getVendorID() {
        return vendorID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withVendorID(Integer vendorID) {
        this.setVendorID(vendorID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.VendorID")
    public void setVendorID(Integer vendorID) {
        this.vendorID = vendorID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.PayCurr")
    public String getPayCurr() {
        return payCurr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPayCurr(String payCurr) {
        this.setPayCurr(payCurr);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.PayCurr")
    public void setPayCurr(String payCurr) {
        this.payCurr = payCurr == null ? null : payCurr.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Fax")
    public String getFax() {
        return fax;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withFax(String fax) {
        this.setFax(fax);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Fax")
    public void setFax(String fax) {
        this.fax = fax == null ? null : fax.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IpPhone")
    public String getIpPhone() {
        return ipPhone;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withIpPhone(String ipPhone) {
        this.setIpPhone(ipPhone);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.IpPhone")
    public void setIpPhone(String ipPhone) {
        this.ipPhone = ipPhone == null ? null : ipPhone.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffNo")
    public String getStaffNo() {
        return staffNo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withStaffNo(String staffNo) {
        this.setStaffNo(staffNo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.StaffNo")
    public void setStaffNo(String staffNo) {
        this.staffNo = staffNo == null ? null : staffNo.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Position")
    public String getPosition() {
        return position;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPosition(String position) {
        this.setPosition(position);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.Position")
    public void setPosition(String position) {
        this.position = position == null ? null : position.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.NonRegular")
    public String getNonRegular() {
        return nonRegular;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withNonRegular(String nonRegular) {
        this.setNonRegular(nonRegular);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.NonRegular")
    public void setNonRegular(String nonRegular) {
        this.nonRegular = nonRegular == null ? null : nonRegular.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CreateUser")
    public String getCreateUser() {
        return createUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withCreateUser(String createUser) {
        this.setCreateUser(createUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CreateUser")
    public void setCreateUser(String createUser) {
        this.createUser = createUser == null ? null : createUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CreateDate")
    public Date getCreateDate() {
        return createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withCreateDate(Date createDate) {
        this.setCreateDate(createDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.CreateDate")
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastUpdUser")
    public String getLastUpdUser() {
        return lastUpdUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLastUpdUser(String lastUpdUser) {
        this.setLastUpdUser(lastUpdUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastUpdUser")
    public void setLastUpdUser(String lastUpdUser) {
        this.lastUpdUser = lastUpdUser == null ? null : lastUpdUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.765+08:00", comments="Source field: tblStaffInfo.LastUpdDate")
    public Date getLastUpdDate() {
        return lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withLastUpdDate(Date lastUpdDate) {
        this.setLastUpdDate(lastUpdDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.LastUpdDate")
    public void setLastUpdDate(Date lastUpdDate) {
        this.lastUpdDate = lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.ReqQueueMDM")
    public String getReqQueueMDM() {
        return reqQueueMDM;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withReqQueueMDM(String reqQueueMDM) {
        this.setReqQueueMDM(reqQueueMDM);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.ReqQueueMDM")
    public void setReqQueueMDM(String reqQueueMDM) {
        this.reqQueueMDM = reqQueueMDM == null ? null : reqQueueMDM.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.QueueMDMErr")
    public String getQueueMDMErr() {
        return queueMDMErr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withQueueMDMErr(String queueMDMErr) {
        this.setQueueMDMErr(queueMDMErr);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.QueueMDMErr")
    public void setQueueMDMErr(String queueMDMErr) {
        this.queueMDMErr = queueMDMErr == null ? null : queueMDMErr.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.UserType")
    public Integer getUserType() {
        return userType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withUserType(Integer userType) {
        this.setUserType(userType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.UserType")
    public void setUserType(Integer userType) {
        this.userType = userType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountOwner")
    public String getAccountOwner() {
        return accountOwner;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAccountOwner(String accountOwner) {
        this.setAccountOwner(accountOwner);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountOwner")
    public void setAccountOwner(String accountOwner) {
        this.accountOwner = accountOwner == null ? null : accountOwner.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.HkidNumber")
    public byte[] getHkidNumber() {
        return hkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withHkidNumber(byte[] hkidNumber) {
        this.setHkidNumber(hkidNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.HkidNumber")
    public void setHkidNumber(byte[] hkidNumber) {
        this.hkidNumber = hkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PassportNumber")
    public byte[] getPassportNumber() {
        return passportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPassportNumber(byte[] passportNumber) {
        this.setPassportNumber(passportNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PassportNumber")
    public void setPassportNumber(byte[] passportNumber) {
        this.passportNumber = passportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SpouseHkidNumber")
    public byte[] getSpouseHkidNumber() {
        return spouseHkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSpouseHkidNumber(byte[] spouseHkidNumber) {
        this.setSpouseHkidNumber(spouseHkidNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SpouseHkidNumber")
    public void setSpouseHkidNumber(byte[] spouseHkidNumber) {
        this.spouseHkidNumber = spouseHkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child1HkidNumber")
    public byte[] getChild1HkidNumber() {
        return child1HkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild1HkidNumber(byte[] child1HkidNumber) {
        this.setChild1HkidNumber(child1HkidNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child1HkidNumber")
    public void setChild1HkidNumber(byte[] child1HkidNumber) {
        this.child1HkidNumber = child1HkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child1PassportNumber")
    public byte[] getChild1PassportNumber() {
        return child1PassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild1PassportNumber(byte[] child1PassportNumber) {
        this.setChild1PassportNumber(child1PassportNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child1PassportNumber")
    public void setChild1PassportNumber(byte[] child1PassportNumber) {
        this.child1PassportNumber = child1PassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child2HkidNumber")
    public byte[] getChild2HkidNumber() {
        return child2HkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild2HkidNumber(byte[] child2HkidNumber) {
        this.setChild2HkidNumber(child2HkidNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child2HkidNumber")
    public void setChild2HkidNumber(byte[] child2HkidNumber) {
        this.child2HkidNumber = child2HkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child2PassportNumber")
    public byte[] getChild2PassportNumber() {
        return child2PassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild2PassportNumber(byte[] child2PassportNumber) {
        this.setChild2PassportNumber(child2PassportNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child2PassportNumber")
    public void setChild2PassportNumber(byte[] child2PassportNumber) {
        this.child2PassportNumber = child2PassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child3HkidNumber")
    public byte[] getChild3HkidNumber() {
        return child3HkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild3HkidNumber(byte[] child3HkidNumber) {
        this.setChild3HkidNumber(child3HkidNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child3HkidNumber")
    public void setChild3HkidNumber(byte[] child3HkidNumber) {
        this.child3HkidNumber = child3HkidNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child3PassportNumber")
    public byte[] getChild3PassportNumber() {
        return child3PassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withChild3PassportNumber(byte[] child3PassportNumber) {
        this.setChild3PassportNumber(child3PassportNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Child3PassportNumber")
    public void setChild3PassportNumber(byte[] child3PassportNumber) {
        this.child3PassportNumber = child3PassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BankName")
    public byte[] getBankName() {
        return bankName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withBankName(byte[] bankName) {
        this.setBankName(bankName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BankName")
    public void setBankName(byte[] bankName) {
        this.bankName = bankName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BankBranch")
    public byte[] getBankBranch() {
        return bankBranch;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withBankBranch(byte[] bankBranch) {
        this.setBankBranch(bankBranch);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BankBranch")
    public void setBankBranch(byte[] bankBranch) {
        this.bankBranch = bankBranch;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountName")
    public byte[] getAccountName() {
        return accountName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAccountName(byte[] accountName) {
        this.setAccountName(accountName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountName")
    public void setAccountName(byte[] accountName) {
        this.accountName = accountName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountType")
    public byte[] getAccountType() {
        return accountType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAccountType(byte[] accountType) {
        this.setAccountType(accountType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountType")
    public void setAccountType(byte[] accountType) {
        this.accountType = accountType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountNumber")
    public byte[] getAccountNumber() {
        return accountNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAccountNumber(byte[] accountNumber) {
        this.setAccountNumber(accountNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountNumber")
    public void setAccountNumber(byte[] accountNumber) {
        this.accountNumber = accountNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountCurrency")
    public byte[] getAccountCurrency() {
        return accountCurrency;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAccountCurrency(byte[] accountCurrency) {
        this.setAccountCurrency(accountCurrency);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AccountCurrency")
    public void setAccountCurrency(byte[] accountCurrency) {
        this.accountCurrency = accountCurrency;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BasicSalary")
    public byte[] getBasicSalary() {
        return basicSalary;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withBasicSalary(byte[] basicSalary) {
        this.setBasicSalary(basicSalary);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.BasicSalary")
    public void setBasicSalary(byte[] basicSalary) {
        this.basicSalary = basicSalary;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.HousingAllowance")
    public byte[] getHousingAllowance() {
        return housingAllowance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withHousingAllowance(byte[] housingAllowance) {
        this.setHousingAllowance(housingAllowance);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.HousingAllowance")
    public void setHousingAllowance(byte[] housingAllowance) {
        this.housingAllowance = housingAllowance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.YearEndBonus")
    public byte[] getYearEndBonus() {
        return yearEndBonus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withYearEndBonus(byte[] yearEndBonus) {
        this.setYearEndBonus(yearEndBonus);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.YearEndBonus")
    public void setYearEndBonus(byte[] yearEndBonus) {
        this.yearEndBonus = yearEndBonus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AnnualTotal")
    public byte[] getAnnualTotal() {
        return annualTotal;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAnnualTotal(byte[] annualTotal) {
        this.setAnnualTotal(annualTotal);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AnnualTotal")
    public void setAnnualTotal(byte[] annualTotal) {
        this.annualTotal = annualTotal;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SalaryCurrency")
    public byte[] getSalaryCurrency() {
        return salaryCurrency;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSalaryCurrency(byte[] salaryCurrency) {
        this.setSalaryCurrency(salaryCurrency);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SalaryCurrency")
    public void setSalaryCurrency(byte[] salaryCurrency) {
        this.salaryCurrency = salaryCurrency;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.GratuityBonus")
    public byte[] getGratuityBonus() {
        return gratuityBonus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withGratuityBonus(byte[] gratuityBonus) {
        this.setGratuityBonus(gratuityBonus);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.GratuityBonus")
    public void setGratuityBonus(byte[] gratuityBonus) {
        this.gratuityBonus = gratuityBonus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.ProvidentFund")
    public byte[] getProvidentFund() {
        return providentFund;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withProvidentFund(byte[] providentFund) {
        this.setProvidentFund(providentFund);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.ProvidentFund")
    public void setProvidentFund(byte[] providentFund) {
        this.providentFund = providentFund;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SpousePassportNumber")
    public byte[] getSpousePassportNumber() {
        return spousePassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withSpousePassportNumber(byte[] spousePassportNumber) {
        this.setSpousePassportNumber(spousePassportNumber);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.SpousePassportNumber")
    public void setSpousePassportNumber(byte[] spousePassportNumber) {
        this.spousePassportNumber = spousePassportNumber;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AnnualTotalUS")
    public byte[] getAnnualTotalUS() {
        return annualTotalUS;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withAnnualTotalUS(byte[] annualTotalUS) {
        this.setAnnualTotalUS(annualTotalUS);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.AnnualTotalUS")
    public void setAnnualTotalUS(byte[] annualTotalUS) {
        this.annualTotalUS = annualTotalUS;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Password")
    public byte[] getPassword() {
        return password;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPassword(byte[] password) {
        this.setPassword(password);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.Password")
    public void setPassword(byte[] password) {
        this.password = password;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory1")
    public byte[] getPasswordHistory1() {
        return passwordHistory1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPasswordHistory1(byte[] passwordHistory1) {
        this.setPasswordHistory1(passwordHistory1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory1")
    public void setPasswordHistory1(byte[] passwordHistory1) {
        this.passwordHistory1 = passwordHistory1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory2")
    public byte[] getPasswordHistory2() {
        return passwordHistory2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPasswordHistory2(byte[] passwordHistory2) {
        this.setPasswordHistory2(passwordHistory2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory2")
    public void setPasswordHistory2(byte[] passwordHistory2) {
        this.passwordHistory2 = passwordHistory2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory3")
    public byte[] getPasswordHistory3() {
        return passwordHistory3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPasswordHistory3(byte[] passwordHistory3) {
        this.setPasswordHistory3(passwordHistory3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory3")
    public void setPasswordHistory3(byte[] passwordHistory3) {
        this.passwordHistory3 = passwordHistory3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory4")
    public byte[] getPasswordHistory4() {
        return passwordHistory4;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPasswordHistory4(byte[] passwordHistory4) {
        this.setPasswordHistory4(passwordHistory4);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory4")
    public void setPasswordHistory4(byte[] passwordHistory4) {
        this.passwordHistory4 = passwordHistory4;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory5")
    public byte[] getPasswordHistory5() {
        return passwordHistory5;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPasswordHistory5(byte[] passwordHistory5) {
        this.setPasswordHistory5(passwordHistory5);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PasswordHistory5")
    public void setPasswordHistory5(byte[] passwordHistory5) {
        this.passwordHistory5 = passwordHistory5;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PaymentAC")
    public byte[] getPaymentAC() {
        return paymentAC;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public StaffInfo withPaymentAC(byte[] paymentAC) {
        this.setPaymentAC(paymentAC);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source field: tblStaffInfo.PaymentAC")
    public void setPaymentAC(byte[] paymentAC) {
        this.paymentAC = paymentAC;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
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
        StaffInfo other = (StaffInfo) that;
        return (this.getLoginName() == null ? other.getLoginName() == null : this.getLoginName().equals(other.getLoginName()))
            && (this.getStaffNameFirst() == null ? other.getStaffNameFirst() == null : this.getStaffNameFirst().equals(other.getStaffNameFirst()))
            && (this.getStaffNameLast() == null ? other.getStaffNameLast() == null : this.getStaffNameLast().equals(other.getStaffNameLast()))
            && (this.getStaffNickname() == null ? other.getStaffNickname() == null : this.getStaffNickname().equals(other.getStaffNickname()))
            && (this.getStaffNameChinese() == null ? other.getStaffNameChinese() == null : this.getStaffNameChinese().equals(other.getStaffNameChinese()))
            && (this.getManNo() == null ? other.getManNo() == null : this.getManNo().equals(other.getManNo()))
            && (this.getTitle() == null ? other.getTitle() == null : this.getTitle().equals(other.getTitle()))
            && (this.getDateJoined() == null ? other.getDateJoined() == null : this.getDateJoined().equals(other.getDateJoined()))
            && (this.getDateQuit() == null ? other.getDateQuit() == null : this.getDateQuit().equals(other.getDateQuit()))
            && (this.getMaritalStatus() == null ? other.getMaritalStatus() == null : this.getMaritalStatus().equals(other.getMaritalStatus()))
            && (this.getPlaceBorn() == null ? other.getPlaceBorn() == null : this.getPlaceBorn().equals(other.getPlaceBorn()))
            && (this.getDateBorn() == null ? other.getDateBorn() == null : this.getDateBorn().equals(other.getDateBorn()))
            && (this.getSex() == null ? other.getSex() == null : this.getSex().equals(other.getSex()))
            && (this.getNationality() == null ? other.getNationality() == null : this.getNationality().equals(other.getNationality()))
            && (this.getHomeAddress() == null ? other.getHomeAddress() == null : this.getHomeAddress().equals(other.getHomeAddress()))
            && (this.getOverseaAddress() == null ? other.getOverseaAddress() == null : this.getOverseaAddress().equals(other.getOverseaAddress()))
            && (this.getPhoneHome() == null ? other.getPhoneHome() == null : this.getPhoneHome().equals(other.getPhoneHome()))
            && (this.getPhoneMobile() == null ? other.getPhoneMobile() == null : this.getPhoneMobile().equals(other.getPhoneMobile()))
            && (this.getSpouseNameFirst() == null ? other.getSpouseNameFirst() == null : this.getSpouseNameFirst().equals(other.getSpouseNameFirst()))
            && (this.getSpouseNameLast() == null ? other.getSpouseNameLast() == null : this.getSpouseNameLast().equals(other.getSpouseNameLast()))
            && (this.getSpouseDateBorn() == null ? other.getSpouseDateBorn() == null : this.getSpouseDateBorn().equals(other.getSpouseDateBorn()))
            && (this.getSpouseNationality() == null ? other.getSpouseNationality() == null : this.getSpouseNationality().equals(other.getSpouseNationality()))
            && (this.getSpousePhoneNumber() == null ? other.getSpousePhoneNumber() == null : this.getSpousePhoneNumber().equals(other.getSpousePhoneNumber()))
            && (this.getChild1NameFirst() == null ? other.getChild1NameFirst() == null : this.getChild1NameFirst().equals(other.getChild1NameFirst()))
            && (this.getChild1NameLast() == null ? other.getChild1NameLast() == null : this.getChild1NameLast().equals(other.getChild1NameLast()))
            && (this.getChild1DateBorn() == null ? other.getChild1DateBorn() == null : this.getChild1DateBorn().equals(other.getChild1DateBorn()))
            && (this.getChild1Sex() == null ? other.getChild1Sex() == null : this.getChild1Sex().equals(other.getChild1Sex()))
            && (this.getChild1Nationality() == null ? other.getChild1Nationality() == null : this.getChild1Nationality().equals(other.getChild1Nationality()))
            && (this.getChild2NameFirst() == null ? other.getChild2NameFirst() == null : this.getChild2NameFirst().equals(other.getChild2NameFirst()))
            && (this.getChild2NameLast() == null ? other.getChild2NameLast() == null : this.getChild2NameLast().equals(other.getChild2NameLast()))
            && (this.getChild2DateBorn() == null ? other.getChild2DateBorn() == null : this.getChild2DateBorn().equals(other.getChild2DateBorn()))
            && (this.getChild2Sex() == null ? other.getChild2Sex() == null : this.getChild2Sex().equals(other.getChild2Sex()))
            && (this.getChild2Nationality() == null ? other.getChild2Nationality() == null : this.getChild2Nationality().equals(other.getChild2Nationality()))
            && (this.getChild3NameFirst() == null ? other.getChild3NameFirst() == null : this.getChild3NameFirst().equals(other.getChild3NameFirst()))
            && (this.getChild3NameLast() == null ? other.getChild3NameLast() == null : this.getChild3NameLast().equals(other.getChild3NameLast()))
            && (this.getChild3DateBorn() == null ? other.getChild3DateBorn() == null : this.getChild3DateBorn().equals(other.getChild3DateBorn()))
            && (this.getChild3Sex() == null ? other.getChild3Sex() == null : this.getChild3Sex().equals(other.getChild3Sex()))
            && (this.getChild3Nationality() == null ? other.getChild3Nationality() == null : this.getChild3Nationality().equals(other.getChild3Nationality()))
            && (this.getEmgNameFirst() == null ? other.getEmgNameFirst() == null : this.getEmgNameFirst().equals(other.getEmgNameFirst()))
            && (this.getEmgNameLast() == null ? other.getEmgNameLast() == null : this.getEmgNameLast().equals(other.getEmgNameLast()))
            && (this.getEmgNameChinese() == null ? other.getEmgNameChinese() == null : this.getEmgNameChinese().equals(other.getEmgNameChinese()))
            && (this.getEmgRelationship() == null ? other.getEmgRelationship() == null : this.getEmgRelationship().equals(other.getEmgRelationship()))
            && (this.getEmgPhoneHome() == null ? other.getEmgPhoneHome() == null : this.getEmgPhoneHome().equals(other.getEmgPhoneHome()))
            && (this.getEmgPhoneMobile() == null ? other.getEmgPhoneMobile() == null : this.getEmgPhoneMobile().equals(other.getEmgPhoneMobile()))
            && (this.getGrade() == null ? other.getGrade() == null : this.getGrade().equals(other.getGrade()))
            && (this.getLeaveEntitled() == null ? other.getLeaveEntitled() == null : this.getLeaveEntitled().equals(other.getLeaveEntitled()))
            && (this.getLeaveBalance() == null ? other.getLeaveBalance() == null : this.getLeaveBalance().equals(other.getLeaveBalance()))
            && (this.getLastYrBalance() == null ? other.getLastYrBalance() == null : this.getLastYrBalance().equals(other.getLastYrBalance()))
            && (this.getFloaterleave() == null ? other.getFloaterleave() == null : this.getFloaterleave().equals(other.getFloaterleave()))
            && (this.getMedicalClass() == null ? other.getMedicalClass() == null : this.getMedicalClass().equals(other.getMedicalClass()))
            && (this.getDateJoinedFund() == null ? other.getDateJoinedFund() == null : this.getDateJoinedFund().equals(other.getDateJoinedFund()))
            && (this.getOfficeLocation() == null ? other.getOfficeLocation() == null : this.getOfficeLocation().equals(other.getOfficeLocation()))
            && (this.getWorkPhone() == null ? other.getWorkPhone() == null : this.getWorkPhone().equals(other.getWorkPhone()))
            && (this.getDepartment() == null ? other.getDepartment() == null : this.getDepartment().equals(other.getDepartment()))
            && (this.getPassword2() == null ? other.getPassword2() == null : this.getPassword2().equals(other.getPassword2()))
            && (this.getEmail() == null ? other.getEmail() == null : this.getEmail().equals(other.getEmail()))
            && (this.getOriginal_Email() == null ? other.getOriginal_Email() == null : this.getOriginal_Email().equals(other.getOriginal_Email()))
            && (this.getStaffACCode() == null ? other.getStaffACCode() == null : this.getStaffACCode().equals(other.getStaffACCode()))
            && (this.getStaffCode() == null ? other.getStaffCode() == null : this.getStaffCode().equals(other.getStaffCode()))
            && (this.getCostCentre() == null ? other.getCostCentre() == null : this.getCostCentre().equals(other.getCostCentre()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getSubRegionID() == null ? other.getSubRegionID() == null : this.getSubRegionID().equals(other.getSubRegionID()))
            && (this.getLegalEntityID() == null ? other.getLegalEntityID() == null : this.getLegalEntityID().equals(other.getLegalEntityID()))
            && (this.getLastPwdChange() == null ? other.getLastPwdChange() == null : this.getLastPwdChange().equals(other.getLastPwdChange()))
            && (this.getAdminChangePWD() == null ? other.getAdminChangePWD() == null : this.getAdminChangePWD().equals(other.getAdminChangePWD()))
            && (this.getLastEmailAlert() == null ? other.getLastEmailAlert() == null : this.getLastEmailAlert().equals(other.getLastEmailAlert()))
            && (this.getDisabled() == null ? other.getDisabled() == null : this.getDisabled().equals(other.getDisabled()))
            && (this.getLoginFail() == null ? other.getLoginFail() == null : this.getLoginFail().equals(other.getLoginFail()))
            && (this.getLoginSuccess() == null ? other.getLoginSuccess() == null : this.getLoginSuccess().equals(other.getLoginSuccess()))
            && (this.getPrintTime() == null ? other.getPrintTime() == null : this.getPrintTime().equals(other.getPrintTime()))
            && (this.getIsStaff() == null ? other.getIsStaff() == null : this.getIsStaff().equals(other.getIsStaff()))
            && (this.getRemedy_Flag() == null ? other.getRemedy_Flag() == null : this.getRemedy_Flag().equals(other.getRemedy_Flag()))
            && (this.getIsTSS() == null ? other.getIsTSS() == null : this.getIsTSS().equals(other.getIsTSS()))
            && (this.getTSS_Team() == null ? other.getTSS_Team() == null : this.getTSS_Team().equals(other.getTSS_Team()))
            && (this.getAreaOfRes() == null ? other.getAreaOfRes() == null : this.getAreaOfRes().equals(other.getAreaOfRes()))
            && (this.getCCC() == null ? other.getCCC() == null : this.getCCC().equals(other.getCCC()))
            && (this.getCompany() == null ? other.getCompany() == null : this.getCompany().equals(other.getCompany()))
            && (this.getLdap() == null ? other.getLdap() == null : this.getLdap().equals(other.getLdap()))
            && (this.getVendorID() == null ? other.getVendorID() == null : this.getVendorID().equals(other.getVendorID()))
            && (this.getPayCurr() == null ? other.getPayCurr() == null : this.getPayCurr().equals(other.getPayCurr()))
            && (this.getFax() == null ? other.getFax() == null : this.getFax().equals(other.getFax()))
            && (this.getIpPhone() == null ? other.getIpPhone() == null : this.getIpPhone().equals(other.getIpPhone()))
            && (this.getStaffNo() == null ? other.getStaffNo() == null : this.getStaffNo().equals(other.getStaffNo()))
            && (this.getPosition() == null ? other.getPosition() == null : this.getPosition().equals(other.getPosition()))
            && (this.getNonRegular() == null ? other.getNonRegular() == null : this.getNonRegular().equals(other.getNonRegular()))
            && (this.getCreateUser() == null ? other.getCreateUser() == null : this.getCreateUser().equals(other.getCreateUser()))
            && (this.getCreateDate() == null ? other.getCreateDate() == null : this.getCreateDate().equals(other.getCreateDate()))
            && (this.getLastUpdUser() == null ? other.getLastUpdUser() == null : this.getLastUpdUser().equals(other.getLastUpdUser()))
            && (this.getLastUpdDate() == null ? other.getLastUpdDate() == null : this.getLastUpdDate().equals(other.getLastUpdDate()))
            && (this.getReqQueueMDM() == null ? other.getReqQueueMDM() == null : this.getReqQueueMDM().equals(other.getReqQueueMDM()))
            && (this.getQueueMDMErr() == null ? other.getQueueMDMErr() == null : this.getQueueMDMErr().equals(other.getQueueMDMErr()))
            && (this.getUserType() == null ? other.getUserType() == null : this.getUserType().equals(other.getUserType()))
            && (this.getAccountOwner() == null ? other.getAccountOwner() == null : this.getAccountOwner().equals(other.getAccountOwner()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.766+08:00", comments="Source Table: tblStaffInfo")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getLoginName() == null) ? 0 : getLoginName().hashCode());
        result = prime * result + ((getStaffNameFirst() == null) ? 0 : getStaffNameFirst().hashCode());
        result = prime * result + ((getStaffNameLast() == null) ? 0 : getStaffNameLast().hashCode());
        result = prime * result + ((getStaffNickname() == null) ? 0 : getStaffNickname().hashCode());
        result = prime * result + ((getStaffNameChinese() == null) ? 0 : getStaffNameChinese().hashCode());
        result = prime * result + ((getManNo() == null) ? 0 : getManNo().hashCode());
        result = prime * result + ((getTitle() == null) ? 0 : getTitle().hashCode());
        result = prime * result + ((getDateJoined() == null) ? 0 : getDateJoined().hashCode());
        result = prime * result + ((getDateQuit() == null) ? 0 : getDateQuit().hashCode());
        result = prime * result + ((getMaritalStatus() == null) ? 0 : getMaritalStatus().hashCode());
        result = prime * result + ((getPlaceBorn() == null) ? 0 : getPlaceBorn().hashCode());
        result = prime * result + ((getDateBorn() == null) ? 0 : getDateBorn().hashCode());
        result = prime * result + ((getSex() == null) ? 0 : getSex().hashCode());
        result = prime * result + ((getNationality() == null) ? 0 : getNationality().hashCode());
        result = prime * result + ((getHomeAddress() == null) ? 0 : getHomeAddress().hashCode());
        result = prime * result + ((getOverseaAddress() == null) ? 0 : getOverseaAddress().hashCode());
        result = prime * result + ((getPhoneHome() == null) ? 0 : getPhoneHome().hashCode());
        result = prime * result + ((getPhoneMobile() == null) ? 0 : getPhoneMobile().hashCode());
        result = prime * result + ((getSpouseNameFirst() == null) ? 0 : getSpouseNameFirst().hashCode());
        result = prime * result + ((getSpouseNameLast() == null) ? 0 : getSpouseNameLast().hashCode());
        result = prime * result + ((getSpouseDateBorn() == null) ? 0 : getSpouseDateBorn().hashCode());
        result = prime * result + ((getSpouseNationality() == null) ? 0 : getSpouseNationality().hashCode());
        result = prime * result + ((getSpousePhoneNumber() == null) ? 0 : getSpousePhoneNumber().hashCode());
        result = prime * result + ((getChild1NameFirst() == null) ? 0 : getChild1NameFirst().hashCode());
        result = prime * result + ((getChild1NameLast() == null) ? 0 : getChild1NameLast().hashCode());
        result = prime * result + ((getChild1DateBorn() == null) ? 0 : getChild1DateBorn().hashCode());
        result = prime * result + ((getChild1Sex() == null) ? 0 : getChild1Sex().hashCode());
        result = prime * result + ((getChild1Nationality() == null) ? 0 : getChild1Nationality().hashCode());
        result = prime * result + ((getChild2NameFirst() == null) ? 0 : getChild2NameFirst().hashCode());
        result = prime * result + ((getChild2NameLast() == null) ? 0 : getChild2NameLast().hashCode());
        result = prime * result + ((getChild2DateBorn() == null) ? 0 : getChild2DateBorn().hashCode());
        result = prime * result + ((getChild2Sex() == null) ? 0 : getChild2Sex().hashCode());
        result = prime * result + ((getChild2Nationality() == null) ? 0 : getChild2Nationality().hashCode());
        result = prime * result + ((getChild3NameFirst() == null) ? 0 : getChild3NameFirst().hashCode());
        result = prime * result + ((getChild3NameLast() == null) ? 0 : getChild3NameLast().hashCode());
        result = prime * result + ((getChild3DateBorn() == null) ? 0 : getChild3DateBorn().hashCode());
        result = prime * result + ((getChild3Sex() == null) ? 0 : getChild3Sex().hashCode());
        result = prime * result + ((getChild3Nationality() == null) ? 0 : getChild3Nationality().hashCode());
        result = prime * result + ((getEmgNameFirst() == null) ? 0 : getEmgNameFirst().hashCode());
        result = prime * result + ((getEmgNameLast() == null) ? 0 : getEmgNameLast().hashCode());
        result = prime * result + ((getEmgNameChinese() == null) ? 0 : getEmgNameChinese().hashCode());
        result = prime * result + ((getEmgRelationship() == null) ? 0 : getEmgRelationship().hashCode());
        result = prime * result + ((getEmgPhoneHome() == null) ? 0 : getEmgPhoneHome().hashCode());
        result = prime * result + ((getEmgPhoneMobile() == null) ? 0 : getEmgPhoneMobile().hashCode());
        result = prime * result + ((getGrade() == null) ? 0 : getGrade().hashCode());
        result = prime * result + ((getLeaveEntitled() == null) ? 0 : getLeaveEntitled().hashCode());
        result = prime * result + ((getLeaveBalance() == null) ? 0 : getLeaveBalance().hashCode());
        result = prime * result + ((getLastYrBalance() == null) ? 0 : getLastYrBalance().hashCode());
        result = prime * result + ((getFloaterleave() == null) ? 0 : getFloaterleave().hashCode());
        result = prime * result + ((getMedicalClass() == null) ? 0 : getMedicalClass().hashCode());
        result = prime * result + ((getDateJoinedFund() == null) ? 0 : getDateJoinedFund().hashCode());
        result = prime * result + ((getOfficeLocation() == null) ? 0 : getOfficeLocation().hashCode());
        result = prime * result + ((getWorkPhone() == null) ? 0 : getWorkPhone().hashCode());
        result = prime * result + ((getDepartment() == null) ? 0 : getDepartment().hashCode());
        result = prime * result + ((getPassword2() == null) ? 0 : getPassword2().hashCode());
        result = prime * result + ((getEmail() == null) ? 0 : getEmail().hashCode());
        result = prime * result + ((getOriginal_Email() == null) ? 0 : getOriginal_Email().hashCode());
        result = prime * result + ((getStaffACCode() == null) ? 0 : getStaffACCode().hashCode());
        result = prime * result + ((getStaffCode() == null) ? 0 : getStaffCode().hashCode());
        result = prime * result + ((getCostCentre() == null) ? 0 : getCostCentre().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getSubRegionID() == null) ? 0 : getSubRegionID().hashCode());
        result = prime * result + ((getLegalEntityID() == null) ? 0 : getLegalEntityID().hashCode());
        result = prime * result + ((getLastPwdChange() == null) ? 0 : getLastPwdChange().hashCode());
        result = prime * result + ((getAdminChangePWD() == null) ? 0 : getAdminChangePWD().hashCode());
        result = prime * result + ((getLastEmailAlert() == null) ? 0 : getLastEmailAlert().hashCode());
        result = prime * result + ((getDisabled() == null) ? 0 : getDisabled().hashCode());
        result = prime * result + ((getLoginFail() == null) ? 0 : getLoginFail().hashCode());
        result = prime * result + ((getLoginSuccess() == null) ? 0 : getLoginSuccess().hashCode());
        result = prime * result + ((getPrintTime() == null) ? 0 : getPrintTime().hashCode());
        result = prime * result + ((getIsStaff() == null) ? 0 : getIsStaff().hashCode());
        result = prime * result + ((getRemedy_Flag() == null) ? 0 : getRemedy_Flag().hashCode());
        result = prime * result + ((getIsTSS() == null) ? 0 : getIsTSS().hashCode());
        result = prime * result + ((getTSS_Team() == null) ? 0 : getTSS_Team().hashCode());
        result = prime * result + ((getAreaOfRes() == null) ? 0 : getAreaOfRes().hashCode());
        result = prime * result + ((getCCC() == null) ? 0 : getCCC().hashCode());
        result = prime * result + ((getCompany() == null) ? 0 : getCompany().hashCode());
        result = prime * result + ((getLdap() == null) ? 0 : getLdap().hashCode());
        result = prime * result + ((getVendorID() == null) ? 0 : getVendorID().hashCode());
        result = prime * result + ((getPayCurr() == null) ? 0 : getPayCurr().hashCode());
        result = prime * result + ((getFax() == null) ? 0 : getFax().hashCode());
        result = prime * result + ((getIpPhone() == null) ? 0 : getIpPhone().hashCode());
        result = prime * result + ((getStaffNo() == null) ? 0 : getStaffNo().hashCode());
        result = prime * result + ((getPosition() == null) ? 0 : getPosition().hashCode());
        result = prime * result + ((getNonRegular() == null) ? 0 : getNonRegular().hashCode());
        result = prime * result + ((getCreateUser() == null) ? 0 : getCreateUser().hashCode());
        result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
        result = prime * result + ((getLastUpdUser() == null) ? 0 : getLastUpdUser().hashCode());
        result = prime * result + ((getLastUpdDate() == null) ? 0 : getLastUpdDate().hashCode());
        result = prime * result + ((getReqQueueMDM() == null) ? 0 : getReqQueueMDM().hashCode());
        result = prime * result + ((getQueueMDMErr() == null) ? 0 : getQueueMDMErr().hashCode());
        result = prime * result + ((getUserType() == null) ? 0 : getUserType().hashCode());
        result = prime * result + ((getAccountOwner() == null) ? 0 : getAccountOwner().hashCode());
        return result;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", StaffInfo.class.getSimpleName() + "[", "]")
                .add("loginName='" + loginName + "'")
                .add("staffNameFirst='" + staffNameFirst + "'")
                .add("staffNameLast='" + staffNameLast + "'")
                .add("staffNickname='" + staffNickname + "'")
                .add("staffNameChinese='" + staffNameChinese + "'")
                .add("manNo='" + manNo + "'")
                .add("title='" + title + "'")
                .add("dateJoined=" + dateJoined)
                .add("dateQuit=" + dateQuit)
                .add("maritalStatus='" + maritalStatus + "'")
                .add("placeBorn='" + placeBorn + "'")
                .add("dateBorn=" + dateBorn)
                .add("sex='" + sex + "'")
                .add("nationality='" + nationality + "'")
                .add("homeAddress='" + homeAddress + "'")
                .add("overseaAddress='" + overseaAddress + "'")
                .add("phoneHome='" + phoneHome + "'")
                .add("phoneMobile='" + phoneMobile + "'")
                .add("spouseNameFirst='" + spouseNameFirst + "'")
                .add("spouseNameLast='" + spouseNameLast + "'")
                .add("spouseDateBorn=" + spouseDateBorn)
                .add("spouseNationality='" + spouseNationality + "'")
                .add("spousePhoneNumber='" + spousePhoneNumber + "'")
                .add("child1NameFirst='" + child1NameFirst + "'")
                .add("child1NameLast='" + child1NameLast + "'")
                .add("child1DateBorn=" + child1DateBorn)
                .add("child1Sex='" + child1Sex + "'")
                .add("child1Nationality='" + child1Nationality + "'")
                .add("child2NameFirst='" + child2NameFirst + "'")
                .add("child2NameLast='" + child2NameLast + "'")
                .add("child2DateBorn=" + child2DateBorn)
                .add("child2Sex='" + child2Sex + "'")
                .add("child2Nationality='" + child2Nationality + "'")
                .add("child3NameFirst='" + child3NameFirst + "'")
                .add("child3NameLast='" + child3NameLast + "'")
                .add("child3DateBorn=" + child3DateBorn)
                .add("child3Sex='" + child3Sex + "'")
                .add("child3Nationality='" + child3Nationality + "'")
                .add("emgNameFirst='" + emgNameFirst + "'")
                .add("emgNameLast='" + emgNameLast + "'")
                .add("emgNameChinese='" + emgNameChinese + "'")
                .add("emgRelationship='" + emgRelationship + "'")
                .add("emgPhoneHome='" + emgPhoneHome + "'")
                .add("emgPhoneMobile='" + emgPhoneMobile + "'")
                .add("grade='" + grade + "'")
                .add("leaveEntitled=" + leaveEntitled)
                .add("leaveBalance=" + leaveBalance)
                .add("lastYrBalance=" + lastYrBalance)
                .add("floaterleave=" + floaterleave)
                .add("medicalClass='" + medicalClass + "'")
                .add("dateJoinedFund=" + dateJoinedFund)
                .add("officeLocation='" + officeLocation + "'")
                .add("workPhone='" + workPhone + "'")
                .add("department='" + department + "'")
                .add("password2='" + password2 + "'")
                .add("email='" + email + "'")
                .add("original_Email='" + original_Email + "'")
                .add("staffACCode='" + staffACCode + "'")
                .add("staffCode='" + staffCode + "'")
                .add("costCentre='" + costCentre + "'")
                .add("type='" + type + "'")
                .add("subRegionID='" + subRegionID + "'")
                .add("legalEntityID=" + legalEntityID)
                .add("lastPwdChange=" + lastPwdChange)
                .add("adminChangePWD=" + adminChangePWD)
                .add("lastEmailAlert=" + lastEmailAlert)
                .add("disabled=" + disabled)
                .add("loginFail=" + loginFail)
                .add("loginSuccess=" + loginSuccess)
                .add("printTime=" + printTime)
                .add("isStaff='" + isStaff + "'")
                .add("remedy_Flag='" + remedy_Flag + "'")
                .add("isTSS=" + isTSS)
                .add("TSS_Team='" + TSS_Team + "'")
                .add("areaOfRes='" + areaOfRes + "'")
                .add("CCC='" + CCC + "'")
                .add("company='" + company + "'")
                .add("ldap=" + ldap)
                .add("vendorID=" + vendorID)
                .add("payCurr='" + payCurr + "'")
                .add("fax='" + fax + "'")
                .add("ipPhone='" + ipPhone + "'")
                .add("staffNo='" + staffNo + "'")
                .add("position='" + position + "'")
                .add("nonRegular='" + nonRegular + "'")
                .add("createUser='" + createUser + "'")
                .add("createDate=" + createDate)
                .add("lastUpdUser='" + lastUpdUser + "'")
                .add("lastUpdDate=" + lastUpdDate)
                .add("reqQueueMDM='" + reqQueueMDM + "'")
                .add("queueMDMErr='" + queueMDMErr + "'")
                .add("userType=" + userType)
                .add("accountOwner='" + accountOwner + "'")
                .add("hkidNumber=" + Arrays.toString(hkidNumber))
                .add("passportNumber=" + Arrays.toString(passportNumber))
                .add("spouseHkidNumber=" + Arrays.toString(spouseHkidNumber))
                .add("child1HkidNumber=" + Arrays.toString(child1HkidNumber))
                .add("child1PassportNumber=" + Arrays.toString(child1PassportNumber))
                .add("child2HkidNumber=" + Arrays.toString(child2HkidNumber))
                .add("child2PassportNumber=" + Arrays.toString(child2PassportNumber))
                .add("child3HkidNumber=" + Arrays.toString(child3HkidNumber))
                .add("child3PassportNumber=" + Arrays.toString(child3PassportNumber))
                .add("bankName=" + Arrays.toString(bankName))
                .add("bankBranch=" + Arrays.toString(bankBranch))
                .add("accountName=" + Arrays.toString(accountName))
                .add("accountType=" + Arrays.toString(accountType))
                .add("accountNumber=" + Arrays.toString(accountNumber))
                .add("accountCurrency=" + Arrays.toString(accountCurrency))
                .add("basicSalary=" + Arrays.toString(basicSalary))
                .add("housingAllowance=" + Arrays.toString(housingAllowance))
                .add("yearEndBonus=" + Arrays.toString(yearEndBonus))
                .add("annualTotal=" + Arrays.toString(annualTotal))
                .add("salaryCurrency=" + Arrays.toString(salaryCurrency))
                .add("gratuityBonus=" + Arrays.toString(gratuityBonus))
                .add("providentFund=" + Arrays.toString(providentFund))
                .add("spousePassportNumber=" + Arrays.toString(spousePassportNumber))
                .add("annualTotalUS=" + Arrays.toString(annualTotalUS))
                .add("password=" + Arrays.toString(password))
                .add("passwordHistory1=" + Arrays.toString(passwordHistory1))
                .add("passwordHistory2=" + Arrays.toString(passwordHistory2))
                .add("passwordHistory3=" + Arrays.toString(passwordHistory3))
                .add("passwordHistory4=" + Arrays.toString(passwordHistory4))
                .add("passwordHistory5=" + Arrays.toString(passwordHistory5))
                .add("paymentAC=" + Arrays.toString(paymentAC))
                .toString();
    }
}