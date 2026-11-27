package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class StaffInfoDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source Table: tblStaffInfo")
    public static final StaffInfo staffInfo = new StaffInfo();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LoginName")
    public static final SqlColumn<String> loginName = staffInfo.loginName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.StaffNameFirst")
    public static final SqlColumn<String> staffNameFirst = staffInfo.staffNameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.StaffNameLast")
    public static final SqlColumn<String> staffNameLast = staffInfo.staffNameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.StaffNickname")
    public static final SqlColumn<String> staffNickname = staffInfo.staffNickname;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.StaffNameChinese")
    public static final SqlColumn<String> staffNameChinese = staffInfo.staffNameChinese;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.ManNo")
    public static final SqlColumn<String> manNo = staffInfo.manNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Title")
    public static final SqlColumn<String> title = staffInfo.title;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.DateJoined")
    public static final SqlColumn<Date> dateJoined = staffInfo.dateJoined;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.DateQuit")
    public static final SqlColumn<Date> dateQuit = staffInfo.dateQuit;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.MaritalStatus")
    public static final SqlColumn<String> maritalStatus = staffInfo.maritalStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.PlaceBorn")
    public static final SqlColumn<String> placeBorn = staffInfo.placeBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.DateBorn")
    public static final SqlColumn<Date> dateBorn = staffInfo.dateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Sex")
    public static final SqlColumn<String> sex = staffInfo.sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Nationality")
    public static final SqlColumn<String> nationality = staffInfo.nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.HomeAddress")
    public static final SqlColumn<String> homeAddress = staffInfo.homeAddress;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.OverseaAddress")
    public static final SqlColumn<String> overseaAddress = staffInfo.overseaAddress;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.PhoneHome")
    public static final SqlColumn<String> phoneHome = staffInfo.phoneHome;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.PhoneMobile")
    public static final SqlColumn<String> phoneMobile = staffInfo.phoneMobile;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.SpouseNameFirst")
    public static final SqlColumn<String> spouseNameFirst = staffInfo.spouseNameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.SpouseNameLast")
    public static final SqlColumn<String> spouseNameLast = staffInfo.spouseNameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.SpouseDateBorn")
    public static final SqlColumn<Date> spouseDateBorn = staffInfo.spouseDateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.SpouseNationality")
    public static final SqlColumn<String> spouseNationality = staffInfo.spouseNationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.SpousePhoneNumber")
    public static final SqlColumn<String> spousePhoneNumber = staffInfo.spousePhoneNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child1NameFirst")
    public static final SqlColumn<String> child1NameFirst = staffInfo.child1NameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child1NameLast")
    public static final SqlColumn<String> child1NameLast = staffInfo.child1NameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child1DateBorn")
    public static final SqlColumn<Date> child1DateBorn = staffInfo.child1DateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child1Sex")
    public static final SqlColumn<String> child1Sex = staffInfo.child1Sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child1Nationality")
    public static final SqlColumn<String> child1Nationality = staffInfo.child1Nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child2NameFirst")
    public static final SqlColumn<String> child2NameFirst = staffInfo.child2NameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child2NameLast")
    public static final SqlColumn<String> child2NameLast = staffInfo.child2NameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child2DateBorn")
    public static final SqlColumn<Date> child2DateBorn = staffInfo.child2DateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child2Sex")
    public static final SqlColumn<String> child2Sex = staffInfo.child2Sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child2Nationality")
    public static final SqlColumn<String> child2Nationality = staffInfo.child2Nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child3NameFirst")
    public static final SqlColumn<String> child3NameFirst = staffInfo.child3NameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child3NameLast")
    public static final SqlColumn<String> child3NameLast = staffInfo.child3NameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child3DateBorn")
    public static final SqlColumn<Date> child3DateBorn = staffInfo.child3DateBorn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child3Sex")
    public static final SqlColumn<String> child3Sex = staffInfo.child3Sex;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child3Nationality")
    public static final SqlColumn<String> child3Nationality = staffInfo.child3Nationality;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.EmgNameFirst")
    public static final SqlColumn<String> emgNameFirst = staffInfo.emgNameFirst;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.EmgNameLast")
    public static final SqlColumn<String> emgNameLast = staffInfo.emgNameLast;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.EmgNameChinese")
    public static final SqlColumn<String> emgNameChinese = staffInfo.emgNameChinese;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.EmgRelationship")
    public static final SqlColumn<String> emgRelationship = staffInfo.emgRelationship;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.EmgPhoneHome")
    public static final SqlColumn<String> emgPhoneHome = staffInfo.emgPhoneHome;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.EmgPhoneMobile")
    public static final SqlColumn<String> emgPhoneMobile = staffInfo.emgPhoneMobile;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Grade")
    public static final SqlColumn<String> grade = staffInfo.grade;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LeaveEntitled")
    public static final SqlColumn<BigDecimal> leaveEntitled = staffInfo.leaveEntitled;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LeaveBalance")
    public static final SqlColumn<BigDecimal> leaveBalance = staffInfo.leaveBalance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LastYrBalance")
    public static final SqlColumn<BigDecimal> lastYrBalance = staffInfo.lastYrBalance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.floaterleave")
    public static final SqlColumn<BigDecimal> floaterleave = staffInfo.floaterleave;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.MedicalClass")
    public static final SqlColumn<String> medicalClass = staffInfo.medicalClass;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.DateJoinedFund")
    public static final SqlColumn<Date> dateJoinedFund = staffInfo.dateJoinedFund;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.OfficeLocation")
    public static final SqlColumn<String> officeLocation = staffInfo.officeLocation;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.WorkPhone")
    public static final SqlColumn<String> workPhone = staffInfo.workPhone;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Department")
    public static final SqlColumn<String> department = staffInfo.department;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Password2")
    public static final SqlColumn<String> password2 = staffInfo.password2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Email")
    public static final SqlColumn<String> email = staffInfo.email;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Original_Email")
    public static final SqlColumn<String> original_Email = staffInfo.original_Email;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.StaffACCode")
    public static final SqlColumn<String> staffACCode = staffInfo.staffACCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.StaffCode")
    public static final SqlColumn<String> staffCode = staffInfo.staffCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.CostCentre")
    public static final SqlColumn<String> costCentre = staffInfo.costCentre;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Type")
    public static final SqlColumn<String> type = staffInfo.type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.SubRegionID")
    public static final SqlColumn<String> subRegionID = staffInfo.subRegionID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LegalEntityID")
    public static final SqlColumn<Integer> legalEntityID = staffInfo.legalEntityID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LastPwdChange")
    public static final SqlColumn<Date> lastPwdChange = staffInfo.lastPwdChange;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.AdminChangePWD")
    public static final SqlColumn<Integer> adminChangePWD = staffInfo.adminChangePWD;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LastEmailAlert")
    public static final SqlColumn<Date> lastEmailAlert = staffInfo.lastEmailAlert;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Disabled")
    public static final SqlColumn<Integer> disabled = staffInfo.disabled;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LoginFail")
    public static final SqlColumn<Integer> loginFail = staffInfo.loginFail;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LoginSuccess")
    public static final SqlColumn<Integer> loginSuccess = staffInfo.loginSuccess;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.PrintTime")
    public static final SqlColumn<Integer> printTime = staffInfo.printTime;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.IsStaff")
    public static final SqlColumn<String> isStaff = staffInfo.isStaff;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Remedy_Flag")
    public static final SqlColumn<String> remedy_Flag = staffInfo.remedy_Flag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.IsTSS")
    public static final SqlColumn<Integer> isTSS = staffInfo.isTSS;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.TSS_Team")
    public static final SqlColumn<String> TSS_Team = staffInfo.TSS_Team;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.AreaOfRes")
    public static final SqlColumn<String> areaOfRes = staffInfo.areaOfRes;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.CCC")
    public static final SqlColumn<String> CCC = staffInfo.CCC;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Company")
    public static final SqlColumn<String> company = staffInfo.company;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.ldap")
    public static final SqlColumn<Integer> ldap = staffInfo.ldap;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.VendorID")
    public static final SqlColumn<Integer> vendorID = staffInfo.vendorID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.PayCurr")
    public static final SqlColumn<String> payCurr = staffInfo.payCurr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Fax")
    public static final SqlColumn<String> fax = staffInfo.fax;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.IpPhone")
    public static final SqlColumn<String> ipPhone = staffInfo.ipPhone;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.StaffNo")
    public static final SqlColumn<String> staffNo = staffInfo.staffNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Position")
    public static final SqlColumn<String> position = staffInfo.position;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.NonRegular")
    public static final SqlColumn<String> nonRegular = staffInfo.nonRegular;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.CreateUser")
    public static final SqlColumn<String> createUser = staffInfo.createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.CreateDate")
    public static final SqlColumn<Date> createDate = staffInfo.createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LastUpdUser")
    public static final SqlColumn<String> lastUpdUser = staffInfo.lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.LastUpdDate")
    public static final SqlColumn<Date> lastUpdDate = staffInfo.lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.ReqQueueMDM")
    public static final SqlColumn<String> reqQueueMDM = staffInfo.reqQueueMDM;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.QueueMDMErr")
    public static final SqlColumn<String> queueMDMErr = staffInfo.queueMDMErr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.UserType")
    public static final SqlColumn<Integer> userType = staffInfo.userType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.AccountOwner")
    public static final SqlColumn<String> accountOwner = staffInfo.accountOwner;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.HkidNumber")
    public static final SqlColumn<byte[]> hkidNumber = staffInfo.hkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.PassportNumber")
    public static final SqlColumn<byte[]> passportNumber = staffInfo.passportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.SpouseHkidNumber")
    public static final SqlColumn<byte[]> spouseHkidNumber = staffInfo.spouseHkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child1HkidNumber")
    public static final SqlColumn<byte[]> child1HkidNumber = staffInfo.child1HkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child1PassportNumber")
    public static final SqlColumn<byte[]> child1PassportNumber = staffInfo.child1PassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child2HkidNumber")
    public static final SqlColumn<byte[]> child2HkidNumber = staffInfo.child2HkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source field: tblStaffInfo.Child2PassportNumber")
    public static final SqlColumn<byte[]> child2PassportNumber = staffInfo.child2PassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.Child3HkidNumber")
    public static final SqlColumn<byte[]> child3HkidNumber = staffInfo.child3HkidNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.Child3PassportNumber")
    public static final SqlColumn<byte[]> child3PassportNumber = staffInfo.child3PassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.BankName")
    public static final SqlColumn<byte[]> bankName = staffInfo.bankName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.BankBranch")
    public static final SqlColumn<byte[]> bankBranch = staffInfo.bankBranch;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.AccountName")
    public static final SqlColumn<byte[]> accountName = staffInfo.accountName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.AccountType")
    public static final SqlColumn<byte[]> accountType = staffInfo.accountType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.AccountNumber")
    public static final SqlColumn<byte[]> accountNumber = staffInfo.accountNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.AccountCurrency")
    public static final SqlColumn<byte[]> accountCurrency = staffInfo.accountCurrency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.BasicSalary")
    public static final SqlColumn<byte[]> basicSalary = staffInfo.basicSalary;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.HousingAllowance")
    public static final SqlColumn<byte[]> housingAllowance = staffInfo.housingAllowance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.YearEndBonus")
    public static final SqlColumn<byte[]> yearEndBonus = staffInfo.yearEndBonus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.AnnualTotal")
    public static final SqlColumn<byte[]> annualTotal = staffInfo.annualTotal;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.SalaryCurrency")
    public static final SqlColumn<byte[]> salaryCurrency = staffInfo.salaryCurrency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.GratuityBonus")
    public static final SqlColumn<byte[]> gratuityBonus = staffInfo.gratuityBonus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.ProvidentFund")
    public static final SqlColumn<byte[]> providentFund = staffInfo.providentFund;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.SpousePassportNumber")
    public static final SqlColumn<byte[]> spousePassportNumber = staffInfo.spousePassportNumber;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.AnnualTotalUS")
    public static final SqlColumn<byte[]> annualTotalUS = staffInfo.annualTotalUS;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.Password")
    public static final SqlColumn<byte[]> password = staffInfo.password;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.PasswordHistory1")
    public static final SqlColumn<byte[]> passwordHistory1 = staffInfo.passwordHistory1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.PasswordHistory2")
    public static final SqlColumn<byte[]> passwordHistory2 = staffInfo.passwordHistory2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.PasswordHistory3")
    public static final SqlColumn<byte[]> passwordHistory3 = staffInfo.passwordHistory3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.PasswordHistory4")
    public static final SqlColumn<byte[]> passwordHistory4 = staffInfo.passwordHistory4;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.PasswordHistory5")
    public static final SqlColumn<byte[]> passwordHistory5 = staffInfo.passwordHistory5;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source field: tblStaffInfo.PaymentAC")
    public static final SqlColumn<byte[]> paymentAC = staffInfo.paymentAC;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.767+08:00", comments="Source Table: tblStaffInfo")
    public static final class StaffInfo extends AliasableSqlTable<StaffInfo> {
        public final SqlColumn<String> loginName = column("LoginName", JDBCType.VARCHAR);

        public final SqlColumn<String> staffNameFirst = column("StaffNameFirst", JDBCType.VARCHAR);

        public final SqlColumn<String> staffNameLast = column("StaffNameLast", JDBCType.VARCHAR);

        public final SqlColumn<String> staffNickname = column("StaffNickname", JDBCType.VARCHAR);

        public final SqlColumn<String> staffNameChinese = column("StaffNameChinese", JDBCType.VARCHAR);

        public final SqlColumn<String> manNo = column("ManNo", JDBCType.VARCHAR);

        public final SqlColumn<String> title = column("Title", JDBCType.CHAR);

        public final SqlColumn<Date> dateJoined = column("DateJoined", JDBCType.DATE);

        public final SqlColumn<Date> dateQuit = column("DateQuit", JDBCType.DATE);

        public final SqlColumn<String> maritalStatus = column("MaritalStatus", JDBCType.CHAR);

        public final SqlColumn<String> placeBorn = column("PlaceBorn", JDBCType.CHAR);

        public final SqlColumn<Date> dateBorn = column("DateBorn", JDBCType.DATE);

        public final SqlColumn<String> sex = column("Sex", JDBCType.CHAR);

        public final SqlColumn<String> nationality = column("Nationality", JDBCType.VARCHAR);

        public final SqlColumn<String> homeAddress = column("HomeAddress", JDBCType.VARCHAR);

        public final SqlColumn<String> overseaAddress = column("OverseaAddress", JDBCType.VARCHAR);

        public final SqlColumn<String> phoneHome = column("PhoneHome", JDBCType.VARCHAR);

        public final SqlColumn<String> phoneMobile = column("PhoneMobile", JDBCType.VARCHAR);

        public final SqlColumn<String> spouseNameFirst = column("SpouseNameFirst", JDBCType.VARCHAR);

        public final SqlColumn<String> spouseNameLast = column("SpouseNameLast", JDBCType.VARCHAR);

        public final SqlColumn<Date> spouseDateBorn = column("SpouseDateBorn", JDBCType.DATE);

        public final SqlColumn<String> spouseNationality = column("SpouseNationality", JDBCType.VARCHAR);

        public final SqlColumn<String> spousePhoneNumber = column("SpousePhoneNumber", JDBCType.VARCHAR);

        public final SqlColumn<String> child1NameFirst = column("Child1NameFirst", JDBCType.VARCHAR);

        public final SqlColumn<String> child1NameLast = column("Child1NameLast", JDBCType.VARCHAR);

        public final SqlColumn<Date> child1DateBorn = column("Child1DateBorn", JDBCType.DATE);

        public final SqlColumn<String> child1Sex = column("Child1Sex", JDBCType.CHAR);

        public final SqlColumn<String> child1Nationality = column("Child1Nationality", JDBCType.VARCHAR);

        public final SqlColumn<String> child2NameFirst = column("Child2NameFirst", JDBCType.VARCHAR);

        public final SqlColumn<String> child2NameLast = column("Child2NameLast", JDBCType.VARCHAR);

        public final SqlColumn<Date> child2DateBorn = column("Child2DateBorn", JDBCType.DATE);

        public final SqlColumn<String> child2Sex = column("Child2Sex", JDBCType.CHAR);

        public final SqlColumn<String> child2Nationality = column("Child2Nationality", JDBCType.VARCHAR);

        public final SqlColumn<String> child3NameFirst = column("Child3NameFirst", JDBCType.VARCHAR);

        public final SqlColumn<String> child3NameLast = column("Child3NameLast", JDBCType.VARCHAR);

        public final SqlColumn<Date> child3DateBorn = column("Child3DateBorn", JDBCType.DATE);

        public final SqlColumn<String> child3Sex = column("Child3Sex", JDBCType.CHAR);

        public final SqlColumn<String> child3Nationality = column("Child3Nationality", JDBCType.VARCHAR);

        public final SqlColumn<String> emgNameFirst = column("EmgNameFirst", JDBCType.VARCHAR);

        public final SqlColumn<String> emgNameLast = column("EmgNameLast", JDBCType.VARCHAR);

        public final SqlColumn<String> emgNameChinese = column("EmgNameChinese", JDBCType.VARCHAR);

        public final SqlColumn<String> emgRelationship = column("EmgRelationship", JDBCType.VARCHAR);

        public final SqlColumn<String> emgPhoneHome = column("EmgPhoneHome", JDBCType.VARCHAR);

        public final SqlColumn<String> emgPhoneMobile = column("EmgPhoneMobile", JDBCType.VARCHAR);

        public final SqlColumn<String> grade = column("Grade", JDBCType.CHAR);

        public final SqlColumn<BigDecimal> leaveEntitled = column("LeaveEntitled", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> leaveBalance = column("LeaveBalance", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> lastYrBalance = column("LastYrBalance", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> floaterleave = column("floaterleave", JDBCType.DECIMAL);

        public final SqlColumn<String> medicalClass = column("MedicalClass", JDBCType.CHAR);

        public final SqlColumn<Date> dateJoinedFund = column("DateJoinedFund", JDBCType.DATE);

        public final SqlColumn<String> officeLocation = column("OfficeLocation", JDBCType.CHAR);

        public final SqlColumn<String> workPhone = column("WorkPhone", JDBCType.VARCHAR);

        public final SqlColumn<String> department = column("Department", JDBCType.CHAR);

        public final SqlColumn<String> password2 = column("Password2", JDBCType.VARCHAR);

        public final SqlColumn<String> email = column("Email", JDBCType.VARCHAR);

        public final SqlColumn<String> original_Email = column("Original_Email", JDBCType.VARCHAR);

        public final SqlColumn<String> staffACCode = column("StaffACCode", JDBCType.VARCHAR);

        public final SqlColumn<String> staffCode = column("StaffCode", JDBCType.VARCHAR);

        public final SqlColumn<String> costCentre = column("CostCentre", JDBCType.VARCHAR);

        public final SqlColumn<String> type = column("Type", JDBCType.VARCHAR);

        public final SqlColumn<String> subRegionID = column("SubRegionID", JDBCType.VARCHAR);

        public final SqlColumn<Integer> legalEntityID = column("LegalEntityID", JDBCType.INTEGER);

        public final SqlColumn<Date> lastPwdChange = column("LastPwdChange", JDBCType.TIMESTAMP);

        public final SqlColumn<Integer> adminChangePWD = column("AdminChangePWD", JDBCType.INTEGER);

        public final SqlColumn<Date> lastEmailAlert = column("LastEmailAlert", JDBCType.DATE);

        public final SqlColumn<Integer> disabled = column("Disabled", JDBCType.INTEGER);

        public final SqlColumn<Integer> loginFail = column("LoginFail", JDBCType.INTEGER);

        public final SqlColumn<Integer> loginSuccess = column("LoginSuccess", JDBCType.INTEGER);

        public final SqlColumn<Integer> printTime = column("PrintTime", JDBCType.INTEGER);

        public final SqlColumn<String> isStaff = column("IsStaff", JDBCType.VARCHAR);

        public final SqlColumn<String> remedy_Flag = column("Remedy_Flag", JDBCType.VARCHAR);

        public final SqlColumn<Integer> isTSS = column("IsTSS", JDBCType.INTEGER);

        public final SqlColumn<String> TSS_Team = column("TSS_Team", JDBCType.CHAR);

        public final SqlColumn<String> areaOfRes = column("AreaOfRes", JDBCType.CHAR);

        public final SqlColumn<String> CCC = column("CCC", JDBCType.VARCHAR);

        public final SqlColumn<String> company = column("Company", JDBCType.CHAR);

        public final SqlColumn<Integer> ldap = column("ldap", JDBCType.INTEGER);

        public final SqlColumn<Integer> vendorID = column("VendorID", JDBCType.INTEGER);

        public final SqlColumn<String> payCurr = column("PayCurr", JDBCType.VARCHAR);

        public final SqlColumn<String> fax = column("Fax", JDBCType.VARCHAR);

        public final SqlColumn<String> ipPhone = column("IpPhone", JDBCType.VARCHAR);

        public final SqlColumn<String> staffNo = column("StaffNo", JDBCType.VARCHAR);

        public final SqlColumn<String> position = column("Position", JDBCType.VARCHAR);

        public final SqlColumn<String> nonRegular = column("NonRegular", JDBCType.CHAR);

        public final SqlColumn<String> createUser = column("CreateUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> createDate = column("CreateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> lastUpdUser = column("LastUpdUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastUpdDate = column("LastUpdDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> reqQueueMDM = column("ReqQueueMDM", JDBCType.CHAR);

        public final SqlColumn<String> queueMDMErr = column("QueueMDMErr", JDBCType.VARCHAR);

        public final SqlColumn<Integer> userType = column("UserType", JDBCType.INTEGER);

        public final SqlColumn<String> accountOwner = column("AccountOwner", JDBCType.VARCHAR);

        public final SqlColumn<byte[]> hkidNumber = column("HkidNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> passportNumber = column("PassportNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> spouseHkidNumber = column("SpouseHkidNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> child1HkidNumber = column("Child1HkidNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> child1PassportNumber = column("Child1PassportNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> child2HkidNumber = column("Child2HkidNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> child2PassportNumber = column("Child2PassportNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> child3HkidNumber = column("Child3HkidNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> child3PassportNumber = column("Child3PassportNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> bankName = column("BankName", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> bankBranch = column("BankBranch", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> accountName = column("AccountName", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> accountType = column("AccountType", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> accountNumber = column("AccountNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> accountCurrency = column("AccountCurrency", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> basicSalary = column("BasicSalary", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> housingAllowance = column("HousingAllowance", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> yearEndBonus = column("YearEndBonus", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> annualTotal = column("AnnualTotal", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> salaryCurrency = column("SalaryCurrency", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> gratuityBonus = column("GratuityBonus", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> providentFund = column("ProvidentFund", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> spousePassportNumber = column("SpousePassportNumber", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> annualTotalUS = column("AnnualTotalUS", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> password = column("Password", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> passwordHistory1 = column("PasswordHistory1", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> passwordHistory2 = column("PasswordHistory2", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> passwordHistory3 = column("PasswordHistory3", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> passwordHistory4 = column("PasswordHistory4", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> passwordHistory5 = column("PasswordHistory5", JDBCType.LONGVARBINARY);

        public final SqlColumn<byte[]> paymentAC = column("PaymentAC", JDBCType.LONGVARBINARY);

        public StaffInfo() {
            super("tblStaffInfo", StaffInfo::new);
        }
    }
}