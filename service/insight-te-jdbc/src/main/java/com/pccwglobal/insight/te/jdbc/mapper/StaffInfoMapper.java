package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.StaffInfoDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.common.vo.StaffInfoVo;
import com.pccwglobal.insight.te.jdbc.mapper.StaffInfo;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import javax.annotation.Generated;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.delete.DeleteDSLCompleter;
import org.mybatis.dynamic.sql.select.CountDSLCompleter;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.update.UpdateDSL;
import org.mybatis.dynamic.sql.update.UpdateDSLCompleter;
import org.mybatis.dynamic.sql.update.UpdateModel;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.CommonCountMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonDeleteMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonInsertMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonUpdateMapper;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;

@Mapper
public interface StaffInfoMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<StaffInfo>, CommonUpdateMapper {
    @SelectProvider(type = SqlProviderAdapter.class, method = "select")
    @ResultMap("SimpleJoinResult")
    Optional<StaffInfoVo> selectStaff(SelectStatementProvider selectStatement);

    @SelectProvider(type = SqlProviderAdapter.class, method = "select")
    @ResultMap("SimpleJoinResult")
    List<StaffInfoVo> selectStaffs(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T15:20:55.42+08:00", comments="Source Table: tblStaffInfo")
    BasicColumn[] selectList = BasicColumn.columnList(loginName, staffNameFirst, staffNameLast, staffNickname, staffNameChinese, manNo, title, dateJoined, dateQuit, maritalStatus, placeBorn, dateBorn, sex, nationality, homeAddress, overseaAddress, phoneHome, phoneMobile, spouseNameFirst, spouseNameLast, spouseDateBorn, spouseNationality, spousePhoneNumber, child1NameFirst, child1NameLast, child1DateBorn, child1Sex, child1Nationality, child2NameFirst, child2NameLast, child2DateBorn, child2Sex, child2Nationality, child3NameFirst, child3NameLast, child3DateBorn, child3Sex, child3Nationality, emgNameFirst, emgNameLast, emgNameChinese, emgRelationship, emgPhoneHome, emgPhoneMobile, grade, leaveEntitled, leaveBalance, lastYrBalance, floaterleave, medicalClass, dateJoinedFund, officeLocation, workPhone, department, password2, email, original_Email, staffACCode, staffCode, costCentre, type, subRegionID, legalEntityID, lastPwdChange, adminChangePWD, lastEmailAlert, disabled, loginFail, loginSuccess, printTime, isStaff, remedy_Flag, isTSS, TSS_Team, areaOfRes, CCC, company, ldap, vendorID, payCurr, fax, ipPhone, staffNo, position, nonRegular, createUser, createDate, lastUpdUser, lastUpdDate, reqQueueMDM, queueMDMErr, userType, accountOwner, hkidNumber, passportNumber, spouseHkidNumber, child1HkidNumber, child1PassportNumber, child2HkidNumber, child2PassportNumber, child3HkidNumber, child3PassportNumber, bankName, bankBranch, accountName, accountType, accountNumber, accountCurrency, basicSalary, housingAllowance, yearEndBonus, annualTotal, salaryCurrency, gratuityBonus, providentFund, spousePassportNumber, annualTotalUS, password, passwordHistory1, passwordHistory2, passwordHistory3, passwordHistory4, passwordHistory5, paymentAC);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="StaffInfoResult", value = {
        @Result(column="LoginName", property="loginName", jdbcType=JdbcType.VARCHAR, id=true),
        @Result(column="StaffNameFirst", property="staffNameFirst", jdbcType=JdbcType.VARCHAR),
        @Result(column="StaffNameLast", property="staffNameLast", jdbcType=JdbcType.VARCHAR),
        @Result(column="StaffNickname", property="staffNickname", jdbcType=JdbcType.VARCHAR),
        @Result(column="StaffNameChinese", property="staffNameChinese", jdbcType=JdbcType.VARCHAR),
        @Result(column="ManNo", property="manNo", jdbcType=JdbcType.VARCHAR),
        @Result(column="Title", property="title", jdbcType=JdbcType.CHAR),
        @Result(column="DateJoined", property="dateJoined", jdbcType=JdbcType.DATE),
        @Result(column="DateQuit", property="dateQuit", jdbcType=JdbcType.DATE),
        @Result(column="MaritalStatus", property="maritalStatus", jdbcType=JdbcType.CHAR),
        @Result(column="PlaceBorn", property="placeBorn", jdbcType=JdbcType.CHAR),
        @Result(column="DateBorn", property="dateBorn", jdbcType=JdbcType.DATE),
        @Result(column="Sex", property="sex", jdbcType=JdbcType.CHAR),
        @Result(column="Nationality", property="nationality", jdbcType=JdbcType.VARCHAR),
        @Result(column="HomeAddress", property="homeAddress", jdbcType=JdbcType.VARCHAR),
        @Result(column="OverseaAddress", property="overseaAddress", jdbcType=JdbcType.VARCHAR),
        @Result(column="PhoneHome", property="phoneHome", jdbcType=JdbcType.VARCHAR),
        @Result(column="PhoneMobile", property="phoneMobile", jdbcType=JdbcType.VARCHAR),
        @Result(column="SpouseNameFirst", property="spouseNameFirst", jdbcType=JdbcType.VARCHAR),
        @Result(column="SpouseNameLast", property="spouseNameLast", jdbcType=JdbcType.VARCHAR),
        @Result(column="SpouseDateBorn", property="spouseDateBorn", jdbcType=JdbcType.DATE),
        @Result(column="SpouseNationality", property="spouseNationality", jdbcType=JdbcType.VARCHAR),
        @Result(column="SpousePhoneNumber", property="spousePhoneNumber", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child1NameFirst", property="child1NameFirst", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child1NameLast", property="child1NameLast", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child1DateBorn", property="child1DateBorn", jdbcType=JdbcType.DATE),
        @Result(column="Child1Sex", property="child1Sex", jdbcType=JdbcType.CHAR),
        @Result(column="Child1Nationality", property="child1Nationality", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child2NameFirst", property="child2NameFirst", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child2NameLast", property="child2NameLast", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child2DateBorn", property="child2DateBorn", jdbcType=JdbcType.DATE),
        @Result(column="Child2Sex", property="child2Sex", jdbcType=JdbcType.CHAR),
        @Result(column="Child2Nationality", property="child2Nationality", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child3NameFirst", property="child3NameFirst", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child3NameLast", property="child3NameLast", jdbcType=JdbcType.VARCHAR),
        @Result(column="Child3DateBorn", property="child3DateBorn", jdbcType=JdbcType.DATE),
        @Result(column="Child3Sex", property="child3Sex", jdbcType=JdbcType.CHAR),
        @Result(column="Child3Nationality", property="child3Nationality", jdbcType=JdbcType.VARCHAR),
        @Result(column="EmgNameFirst", property="emgNameFirst", jdbcType=JdbcType.VARCHAR),
        @Result(column="EmgNameLast", property="emgNameLast", jdbcType=JdbcType.VARCHAR),
        @Result(column="EmgNameChinese", property="emgNameChinese", jdbcType=JdbcType.VARCHAR),
        @Result(column="EmgRelationship", property="emgRelationship", jdbcType=JdbcType.VARCHAR),
        @Result(column="EmgPhoneHome", property="emgPhoneHome", jdbcType=JdbcType.VARCHAR),
        @Result(column="EmgPhoneMobile", property="emgPhoneMobile", jdbcType=JdbcType.VARCHAR),
        @Result(column="Grade", property="grade", jdbcType=JdbcType.CHAR),
        @Result(column="LeaveEntitled", property="leaveEntitled", jdbcType=JdbcType.DECIMAL),
        @Result(column="LeaveBalance", property="leaveBalance", jdbcType=JdbcType.DECIMAL),
        @Result(column="LastYrBalance", property="lastYrBalance", jdbcType=JdbcType.DECIMAL),
        @Result(column="floaterleave", property="floaterleave", jdbcType=JdbcType.DECIMAL),
        @Result(column="MedicalClass", property="medicalClass", jdbcType=JdbcType.CHAR),
        @Result(column="DateJoinedFund", property="dateJoinedFund", jdbcType=JdbcType.DATE),
        @Result(column="OfficeLocation", property="officeLocation", jdbcType=JdbcType.CHAR),
        @Result(column="WorkPhone", property="workPhone", jdbcType=JdbcType.VARCHAR),
        @Result(column="Department", property="department", jdbcType=JdbcType.CHAR),
        @Result(column="Password2", property="password2", jdbcType=JdbcType.VARCHAR),
        @Result(column="Email", property="email", jdbcType=JdbcType.VARCHAR),
        @Result(column="Original_Email", property="original_Email", jdbcType=JdbcType.VARCHAR),
        @Result(column="StaffACCode", property="staffACCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="StaffCode", property="staffCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="CostCentre", property="costCentre", jdbcType=JdbcType.VARCHAR),
        @Result(column="Type", property="type", jdbcType=JdbcType.VARCHAR),
        @Result(column="SubRegionID", property="subRegionID", jdbcType=JdbcType.VARCHAR),
        @Result(column="LegalEntityID", property="legalEntityID", jdbcType=JdbcType.INTEGER),
        @Result(column="LastPwdChange", property="lastPwdChange", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="AdminChangePWD", property="adminChangePWD", jdbcType=JdbcType.INTEGER),
        @Result(column="LastEmailAlert", property="lastEmailAlert", jdbcType=JdbcType.DATE),
        @Result(column="Disabled", property="disabled", jdbcType=JdbcType.INTEGER),
        @Result(column="LoginFail", property="loginFail", jdbcType=JdbcType.INTEGER),
        @Result(column="LoginSuccess", property="loginSuccess", jdbcType=JdbcType.INTEGER),
        @Result(column="PrintTime", property="printTime", jdbcType=JdbcType.INTEGER),
        @Result(column="IsStaff", property="isStaff", jdbcType=JdbcType.VARCHAR),
        @Result(column="Remedy_Flag", property="remedy_Flag", jdbcType=JdbcType.VARCHAR),
        @Result(column="IsTSS", property="isTSS", jdbcType=JdbcType.INTEGER),
        @Result(column="TSS_Team", property="TSS_Team", jdbcType=JdbcType.CHAR),
        @Result(column="AreaOfRes", property="areaOfRes", jdbcType=JdbcType.CHAR),
        @Result(column="CCC", property="CCC", jdbcType=JdbcType.VARCHAR),
        @Result(column="Company", property="company", jdbcType=JdbcType.CHAR),
        @Result(column="ldap", property="ldap", jdbcType=JdbcType.INTEGER),
        @Result(column="VendorID", property="vendorID", jdbcType=JdbcType.INTEGER),
        @Result(column="PayCurr", property="payCurr", jdbcType=JdbcType.VARCHAR),
        @Result(column="Fax", property="fax", jdbcType=JdbcType.VARCHAR),
        @Result(column="IpPhone", property="ipPhone", jdbcType=JdbcType.VARCHAR),
        @Result(column="StaffNo", property="staffNo", jdbcType=JdbcType.VARCHAR),
        @Result(column="Position", property="position", jdbcType=JdbcType.VARCHAR),
        @Result(column="NonRegular", property="nonRegular", jdbcType=JdbcType.CHAR),
        @Result(column="CreateUser", property="createUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateDate", property="createDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="LastUpdUser", property="lastUpdUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastUpdDate", property="lastUpdDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="ReqQueueMDM", property="reqQueueMDM", jdbcType=JdbcType.CHAR),
        @Result(column="QueueMDMErr", property="queueMDMErr", jdbcType=JdbcType.VARCHAR),
        @Result(column="UserType", property="userType", jdbcType=JdbcType.INTEGER),
        @Result(column="AccountOwner", property="accountOwner", jdbcType=JdbcType.VARCHAR),
        @Result(column="HkidNumber", property="hkidNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="PassportNumber", property="passportNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="SpouseHkidNumber", property="spouseHkidNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="Child1HkidNumber", property="child1HkidNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="Child1PassportNumber", property="child1PassportNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="Child2HkidNumber", property="child2HkidNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="Child2PassportNumber", property="child2PassportNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="Child3HkidNumber", property="child3HkidNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="Child3PassportNumber", property="child3PassportNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="BankName", property="bankName", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="BankBranch", property="bankBranch", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="AccountName", property="accountName", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="AccountType", property="accountType", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="AccountNumber", property="accountNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="AccountCurrency", property="accountCurrency", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="BasicSalary", property="basicSalary", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="HousingAllowance", property="housingAllowance", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="YearEndBonus", property="yearEndBonus", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="AnnualTotal", property="annualTotal", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="SalaryCurrency", property="salaryCurrency", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="GratuityBonus", property="gratuityBonus", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="ProvidentFund", property="providentFund", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="SpousePassportNumber", property="spousePassportNumber", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="AnnualTotalUS", property="annualTotalUS", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="Password", property="password", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="PasswordHistory1", property="passwordHistory1", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="PasswordHistory2", property="passwordHistory2", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="PasswordHistory3", property="passwordHistory3", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="PasswordHistory4", property="passwordHistory4", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="PasswordHistory5", property="passwordHistory5", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="PaymentAC", property="paymentAC", jdbcType=JdbcType.LONGVARBINARY)
    })
    List<StaffInfo> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("StaffInfoResult")
    Optional<StaffInfo> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, staffInfo, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, staffInfo, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    default int deleteByPrimaryKey(String loginName_) {
        return delete(c -> 
            c.where(loginName, isEqualTo(loginName_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    default int insert(StaffInfo row) {
        return MyBatis3Utils.insert(this::insert, row, staffInfo, c ->
            c.map(loginName).toProperty("loginName")
            .map(staffNameFirst).toProperty("staffNameFirst")
            .map(staffNameLast).toProperty("staffNameLast")
            .map(staffNickname).toProperty("staffNickname")
            .map(staffNameChinese).toProperty("staffNameChinese")
            .map(manNo).toProperty("manNo")
            .map(title).toProperty("title")
            .map(dateJoined).toProperty("dateJoined")
            .map(dateQuit).toProperty("dateQuit")
            .map(maritalStatus).toProperty("maritalStatus")
            .map(placeBorn).toProperty("placeBorn")
            .map(dateBorn).toProperty("dateBorn")
            .map(sex).toProperty("sex")
            .map(nationality).toProperty("nationality")
            .map(homeAddress).toProperty("homeAddress")
            .map(overseaAddress).toProperty("overseaAddress")
            .map(phoneHome).toProperty("phoneHome")
            .map(phoneMobile).toProperty("phoneMobile")
            .map(spouseNameFirst).toProperty("spouseNameFirst")
            .map(spouseNameLast).toProperty("spouseNameLast")
            .map(spouseDateBorn).toProperty("spouseDateBorn")
            .map(spouseNationality).toProperty("spouseNationality")
            .map(spousePhoneNumber).toProperty("spousePhoneNumber")
            .map(child1NameFirst).toProperty("child1NameFirst")
            .map(child1NameLast).toProperty("child1NameLast")
            .map(child1DateBorn).toProperty("child1DateBorn")
            .map(child1Sex).toProperty("child1Sex")
            .map(child1Nationality).toProperty("child1Nationality")
            .map(child2NameFirst).toProperty("child2NameFirst")
            .map(child2NameLast).toProperty("child2NameLast")
            .map(child2DateBorn).toProperty("child2DateBorn")
            .map(child2Sex).toProperty("child2Sex")
            .map(child2Nationality).toProperty("child2Nationality")
            .map(child3NameFirst).toProperty("child3NameFirst")
            .map(child3NameLast).toProperty("child3NameLast")
            .map(child3DateBorn).toProperty("child3DateBorn")
            .map(child3Sex).toProperty("child3Sex")
            .map(child3Nationality).toProperty("child3Nationality")
            .map(emgNameFirst).toProperty("emgNameFirst")
            .map(emgNameLast).toProperty("emgNameLast")
            .map(emgNameChinese).toProperty("emgNameChinese")
            .map(emgRelationship).toProperty("emgRelationship")
            .map(emgPhoneHome).toProperty("emgPhoneHome")
            .map(emgPhoneMobile).toProperty("emgPhoneMobile")
            .map(grade).toProperty("grade")
            .map(leaveEntitled).toProperty("leaveEntitled")
            .map(leaveBalance).toProperty("leaveBalance")
            .map(lastYrBalance).toProperty("lastYrBalance")
            .map(floaterleave).toProperty("floaterleave")
            .map(medicalClass).toProperty("medicalClass")
            .map(dateJoinedFund).toProperty("dateJoinedFund")
            .map(officeLocation).toProperty("officeLocation")
            .map(workPhone).toProperty("workPhone")
            .map(department).toProperty("department")
            .map(password2).toProperty("password2")
            .map(email).toProperty("email")
            .map(original_Email).toProperty("original_Email")
            .map(staffACCode).toProperty("staffACCode")
            .map(staffCode).toProperty("staffCode")
            .map(costCentre).toProperty("costCentre")
            .map(type).toProperty("type")
            .map(subRegionID).toProperty("subRegionID")
            .map(legalEntityID).toProperty("legalEntityID")
            .map(lastPwdChange).toProperty("lastPwdChange")
            .map(adminChangePWD).toProperty("adminChangePWD")
            .map(lastEmailAlert).toProperty("lastEmailAlert")
            .map(disabled).toProperty("disabled")
            .map(loginFail).toProperty("loginFail")
            .map(loginSuccess).toProperty("loginSuccess")
            .map(printTime).toProperty("printTime")
            .map(isStaff).toProperty("isStaff")
            .map(remedy_Flag).toProperty("remedy_Flag")
            .map(isTSS).toProperty("isTSS")
            .map(TSS_Team).toProperty("TSS_Team")
            .map(areaOfRes).toProperty("areaOfRes")
            .map(CCC).toProperty("CCC")
            .map(company).toProperty("company")
            .map(ldap).toProperty("ldap")
            .map(vendorID).toProperty("vendorID")
            .map(payCurr).toProperty("payCurr")
            .map(fax).toProperty("fax")
            .map(ipPhone).toProperty("ipPhone")
            .map(staffNo).toProperty("staffNo")
            .map(position).toProperty("position")
            .map(nonRegular).toProperty("nonRegular")
            .map(createUser).toProperty("createUser")
            .map(createDate).toProperty("createDate")
            .map(lastUpdUser).toProperty("lastUpdUser")
            .map(lastUpdDate).toProperty("lastUpdDate")
            .map(reqQueueMDM).toProperty("reqQueueMDM")
            .map(queueMDMErr).toProperty("queueMDMErr")
            .map(userType).toProperty("userType")
            .map(accountOwner).toProperty("accountOwner")
            .map(hkidNumber).toProperty("hkidNumber")
            .map(passportNumber).toProperty("passportNumber")
            .map(spouseHkidNumber).toProperty("spouseHkidNumber")
            .map(child1HkidNumber).toProperty("child1HkidNumber")
            .map(child1PassportNumber).toProperty("child1PassportNumber")
            .map(child2HkidNumber).toProperty("child2HkidNumber")
            .map(child2PassportNumber).toProperty("child2PassportNumber")
            .map(child3HkidNumber).toProperty("child3HkidNumber")
            .map(child3PassportNumber).toProperty("child3PassportNumber")
            .map(bankName).toProperty("bankName")
            .map(bankBranch).toProperty("bankBranch")
            .map(accountName).toProperty("accountName")
            .map(accountType).toProperty("accountType")
            .map(accountNumber).toProperty("accountNumber")
            .map(accountCurrency).toProperty("accountCurrency")
            .map(basicSalary).toProperty("basicSalary")
            .map(housingAllowance).toProperty("housingAllowance")
            .map(yearEndBonus).toProperty("yearEndBonus")
            .map(annualTotal).toProperty("annualTotal")
            .map(salaryCurrency).toProperty("salaryCurrency")
            .map(gratuityBonus).toProperty("gratuityBonus")
            .map(providentFund).toProperty("providentFund")
            .map(spousePassportNumber).toProperty("spousePassportNumber")
            .map(annualTotalUS).toProperty("annualTotalUS")
            .map(password).toProperty("password")
            .map(passwordHistory1).toProperty("passwordHistory1")
            .map(passwordHistory2).toProperty("passwordHistory2")
            .map(passwordHistory3).toProperty("passwordHistory3")
            .map(passwordHistory4).toProperty("passwordHistory4")
            .map(passwordHistory5).toProperty("passwordHistory5")
            .map(paymentAC).toProperty("paymentAC")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    default int insertMultiple(Collection<StaffInfo> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, staffInfo, c ->
            c.map(loginName).toProperty("loginName")
            .map(staffNameFirst).toProperty("staffNameFirst")
            .map(staffNameLast).toProperty("staffNameLast")
            .map(staffNickname).toProperty("staffNickname")
            .map(staffNameChinese).toProperty("staffNameChinese")
            .map(manNo).toProperty("manNo")
            .map(title).toProperty("title")
            .map(dateJoined).toProperty("dateJoined")
            .map(dateQuit).toProperty("dateQuit")
            .map(maritalStatus).toProperty("maritalStatus")
            .map(placeBorn).toProperty("placeBorn")
            .map(dateBorn).toProperty("dateBorn")
            .map(sex).toProperty("sex")
            .map(nationality).toProperty("nationality")
            .map(homeAddress).toProperty("homeAddress")
            .map(overseaAddress).toProperty("overseaAddress")
            .map(phoneHome).toProperty("phoneHome")
            .map(phoneMobile).toProperty("phoneMobile")
            .map(spouseNameFirst).toProperty("spouseNameFirst")
            .map(spouseNameLast).toProperty("spouseNameLast")
            .map(spouseDateBorn).toProperty("spouseDateBorn")
            .map(spouseNationality).toProperty("spouseNationality")
            .map(spousePhoneNumber).toProperty("spousePhoneNumber")
            .map(child1NameFirst).toProperty("child1NameFirst")
            .map(child1NameLast).toProperty("child1NameLast")
            .map(child1DateBorn).toProperty("child1DateBorn")
            .map(child1Sex).toProperty("child1Sex")
            .map(child1Nationality).toProperty("child1Nationality")
            .map(child2NameFirst).toProperty("child2NameFirst")
            .map(child2NameLast).toProperty("child2NameLast")
            .map(child2DateBorn).toProperty("child2DateBorn")
            .map(child2Sex).toProperty("child2Sex")
            .map(child2Nationality).toProperty("child2Nationality")
            .map(child3NameFirst).toProperty("child3NameFirst")
            .map(child3NameLast).toProperty("child3NameLast")
            .map(child3DateBorn).toProperty("child3DateBorn")
            .map(child3Sex).toProperty("child3Sex")
            .map(child3Nationality).toProperty("child3Nationality")
            .map(emgNameFirst).toProperty("emgNameFirst")
            .map(emgNameLast).toProperty("emgNameLast")
            .map(emgNameChinese).toProperty("emgNameChinese")
            .map(emgRelationship).toProperty("emgRelationship")
            .map(emgPhoneHome).toProperty("emgPhoneHome")
            .map(emgPhoneMobile).toProperty("emgPhoneMobile")
            .map(grade).toProperty("grade")
            .map(leaveEntitled).toProperty("leaveEntitled")
            .map(leaveBalance).toProperty("leaveBalance")
            .map(lastYrBalance).toProperty("lastYrBalance")
            .map(floaterleave).toProperty("floaterleave")
            .map(medicalClass).toProperty("medicalClass")
            .map(dateJoinedFund).toProperty("dateJoinedFund")
            .map(officeLocation).toProperty("officeLocation")
            .map(workPhone).toProperty("workPhone")
            .map(department).toProperty("department")
            .map(password2).toProperty("password2")
            .map(email).toProperty("email")
            .map(original_Email).toProperty("original_Email")
            .map(staffACCode).toProperty("staffACCode")
            .map(staffCode).toProperty("staffCode")
            .map(costCentre).toProperty("costCentre")
            .map(type).toProperty("type")
            .map(subRegionID).toProperty("subRegionID")
            .map(legalEntityID).toProperty("legalEntityID")
            .map(lastPwdChange).toProperty("lastPwdChange")
            .map(adminChangePWD).toProperty("adminChangePWD")
            .map(lastEmailAlert).toProperty("lastEmailAlert")
            .map(disabled).toProperty("disabled")
            .map(loginFail).toProperty("loginFail")
            .map(loginSuccess).toProperty("loginSuccess")
            .map(printTime).toProperty("printTime")
            .map(isStaff).toProperty("isStaff")
            .map(remedy_Flag).toProperty("remedy_Flag")
            .map(isTSS).toProperty("isTSS")
            .map(TSS_Team).toProperty("TSS_Team")
            .map(areaOfRes).toProperty("areaOfRes")
            .map(CCC).toProperty("CCC")
            .map(company).toProperty("company")
            .map(ldap).toProperty("ldap")
            .map(vendorID).toProperty("vendorID")
            .map(payCurr).toProperty("payCurr")
            .map(fax).toProperty("fax")
            .map(ipPhone).toProperty("ipPhone")
            .map(staffNo).toProperty("staffNo")
            .map(position).toProperty("position")
            .map(nonRegular).toProperty("nonRegular")
            .map(createUser).toProperty("createUser")
            .map(createDate).toProperty("createDate")
            .map(lastUpdUser).toProperty("lastUpdUser")
            .map(lastUpdDate).toProperty("lastUpdDate")
            .map(reqQueueMDM).toProperty("reqQueueMDM")
            .map(queueMDMErr).toProperty("queueMDMErr")
            .map(userType).toProperty("userType")
            .map(accountOwner).toProperty("accountOwner")
            .map(hkidNumber).toProperty("hkidNumber")
            .map(passportNumber).toProperty("passportNumber")
            .map(spouseHkidNumber).toProperty("spouseHkidNumber")
            .map(child1HkidNumber).toProperty("child1HkidNumber")
            .map(child1PassportNumber).toProperty("child1PassportNumber")
            .map(child2HkidNumber).toProperty("child2HkidNumber")
            .map(child2PassportNumber).toProperty("child2PassportNumber")
            .map(child3HkidNumber).toProperty("child3HkidNumber")
            .map(child3PassportNumber).toProperty("child3PassportNumber")
            .map(bankName).toProperty("bankName")
            .map(bankBranch).toProperty("bankBranch")
            .map(accountName).toProperty("accountName")
            .map(accountType).toProperty("accountType")
            .map(accountNumber).toProperty("accountNumber")
            .map(accountCurrency).toProperty("accountCurrency")
            .map(basicSalary).toProperty("basicSalary")
            .map(housingAllowance).toProperty("housingAllowance")
            .map(yearEndBonus).toProperty("yearEndBonus")
            .map(annualTotal).toProperty("annualTotal")
            .map(salaryCurrency).toProperty("salaryCurrency")
            .map(gratuityBonus).toProperty("gratuityBonus")
            .map(providentFund).toProperty("providentFund")
            .map(spousePassportNumber).toProperty("spousePassportNumber")
            .map(annualTotalUS).toProperty("annualTotalUS")
            .map(password).toProperty("password")
            .map(passwordHistory1).toProperty("passwordHistory1")
            .map(passwordHistory2).toProperty("passwordHistory2")
            .map(passwordHistory3).toProperty("passwordHistory3")
            .map(passwordHistory4).toProperty("passwordHistory4")
            .map(passwordHistory5).toProperty("passwordHistory5")
            .map(paymentAC).toProperty("paymentAC")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.768+08:00", comments="Source Table: tblStaffInfo")
    default int insertSelective(StaffInfo row) {
        return MyBatis3Utils.insert(this::insert, row, staffInfo, c ->
            c.map(loginName).toPropertyWhenPresent("loginName", row::getLoginName)
            .map(staffNameFirst).toPropertyWhenPresent("staffNameFirst", row::getStaffNameFirst)
            .map(staffNameLast).toPropertyWhenPresent("staffNameLast", row::getStaffNameLast)
            .map(staffNickname).toPropertyWhenPresent("staffNickname", row::getStaffNickname)
            .map(staffNameChinese).toPropertyWhenPresent("staffNameChinese", row::getStaffNameChinese)
            .map(manNo).toPropertyWhenPresent("manNo", row::getManNo)
            .map(title).toPropertyWhenPresent("title", row::getTitle)
            .map(dateJoined).toPropertyWhenPresent("dateJoined", row::getDateJoined)
            .map(dateQuit).toPropertyWhenPresent("dateQuit", row::getDateQuit)
            .map(maritalStatus).toPropertyWhenPresent("maritalStatus", row::getMaritalStatus)
            .map(placeBorn).toPropertyWhenPresent("placeBorn", row::getPlaceBorn)
            .map(dateBorn).toPropertyWhenPresent("dateBorn", row::getDateBorn)
            .map(sex).toPropertyWhenPresent("sex", row::getSex)
            .map(nationality).toPropertyWhenPresent("nationality", row::getNationality)
            .map(homeAddress).toPropertyWhenPresent("homeAddress", row::getHomeAddress)
            .map(overseaAddress).toPropertyWhenPresent("overseaAddress", row::getOverseaAddress)
            .map(phoneHome).toPropertyWhenPresent("phoneHome", row::getPhoneHome)
            .map(phoneMobile).toPropertyWhenPresent("phoneMobile", row::getPhoneMobile)
            .map(spouseNameFirst).toPropertyWhenPresent("spouseNameFirst", row::getSpouseNameFirst)
            .map(spouseNameLast).toPropertyWhenPresent("spouseNameLast", row::getSpouseNameLast)
            .map(spouseDateBorn).toPropertyWhenPresent("spouseDateBorn", row::getSpouseDateBorn)
            .map(spouseNationality).toPropertyWhenPresent("spouseNationality", row::getSpouseNationality)
            .map(spousePhoneNumber).toPropertyWhenPresent("spousePhoneNumber", row::getSpousePhoneNumber)
            .map(child1NameFirst).toPropertyWhenPresent("child1NameFirst", row::getChild1NameFirst)
            .map(child1NameLast).toPropertyWhenPresent("child1NameLast", row::getChild1NameLast)
            .map(child1DateBorn).toPropertyWhenPresent("child1DateBorn", row::getChild1DateBorn)
            .map(child1Sex).toPropertyWhenPresent("child1Sex", row::getChild1Sex)
            .map(child1Nationality).toPropertyWhenPresent("child1Nationality", row::getChild1Nationality)
            .map(child2NameFirst).toPropertyWhenPresent("child2NameFirst", row::getChild2NameFirst)
            .map(child2NameLast).toPropertyWhenPresent("child2NameLast", row::getChild2NameLast)
            .map(child2DateBorn).toPropertyWhenPresent("child2DateBorn", row::getChild2DateBorn)
            .map(child2Sex).toPropertyWhenPresent("child2Sex", row::getChild2Sex)
            .map(child2Nationality).toPropertyWhenPresent("child2Nationality", row::getChild2Nationality)
            .map(child3NameFirst).toPropertyWhenPresent("child3NameFirst", row::getChild3NameFirst)
            .map(child3NameLast).toPropertyWhenPresent("child3NameLast", row::getChild3NameLast)
            .map(child3DateBorn).toPropertyWhenPresent("child3DateBorn", row::getChild3DateBorn)
            .map(child3Sex).toPropertyWhenPresent("child3Sex", row::getChild3Sex)
            .map(child3Nationality).toPropertyWhenPresent("child3Nationality", row::getChild3Nationality)
            .map(emgNameFirst).toPropertyWhenPresent("emgNameFirst", row::getEmgNameFirst)
            .map(emgNameLast).toPropertyWhenPresent("emgNameLast", row::getEmgNameLast)
            .map(emgNameChinese).toPropertyWhenPresent("emgNameChinese", row::getEmgNameChinese)
            .map(emgRelationship).toPropertyWhenPresent("emgRelationship", row::getEmgRelationship)
            .map(emgPhoneHome).toPropertyWhenPresent("emgPhoneHome", row::getEmgPhoneHome)
            .map(emgPhoneMobile).toPropertyWhenPresent("emgPhoneMobile", row::getEmgPhoneMobile)
            .map(grade).toPropertyWhenPresent("grade", row::getGrade)
            .map(leaveEntitled).toPropertyWhenPresent("leaveEntitled", row::getLeaveEntitled)
            .map(leaveBalance).toPropertyWhenPresent("leaveBalance", row::getLeaveBalance)
            .map(lastYrBalance).toPropertyWhenPresent("lastYrBalance", row::getLastYrBalance)
            .map(floaterleave).toPropertyWhenPresent("floaterleave", row::getFloaterleave)
            .map(medicalClass).toPropertyWhenPresent("medicalClass", row::getMedicalClass)
            .map(dateJoinedFund).toPropertyWhenPresent("dateJoinedFund", row::getDateJoinedFund)
            .map(officeLocation).toPropertyWhenPresent("officeLocation", row::getOfficeLocation)
            .map(workPhone).toPropertyWhenPresent("workPhone", row::getWorkPhone)
            .map(department).toPropertyWhenPresent("department", row::getDepartment)
            .map(password2).toPropertyWhenPresent("password2", row::getPassword2)
            .map(email).toPropertyWhenPresent("email", row::getEmail)
            .map(original_Email).toPropertyWhenPresent("original_Email", row::getOriginal_Email)
            .map(staffACCode).toPropertyWhenPresent("staffACCode", row::getStaffACCode)
            .map(staffCode).toPropertyWhenPresent("staffCode", row::getStaffCode)
            .map(costCentre).toPropertyWhenPresent("costCentre", row::getCostCentre)
            .map(type).toPropertyWhenPresent("type", row::getType)
            .map(subRegionID).toPropertyWhenPresent("subRegionID", row::getSubRegionID)
            .map(legalEntityID).toPropertyWhenPresent("legalEntityID", row::getLegalEntityID)
            .map(lastPwdChange).toPropertyWhenPresent("lastPwdChange", row::getLastPwdChange)
            .map(adminChangePWD).toPropertyWhenPresent("adminChangePWD", row::getAdminChangePWD)
            .map(lastEmailAlert).toPropertyWhenPresent("lastEmailAlert", row::getLastEmailAlert)
            .map(disabled).toPropertyWhenPresent("disabled", row::getDisabled)
            .map(loginFail).toPropertyWhenPresent("loginFail", row::getLoginFail)
            .map(loginSuccess).toPropertyWhenPresent("loginSuccess", row::getLoginSuccess)
            .map(printTime).toPropertyWhenPresent("printTime", row::getPrintTime)
            .map(isStaff).toPropertyWhenPresent("isStaff", row::getIsStaff)
            .map(remedy_Flag).toPropertyWhenPresent("remedy_Flag", row::getRemedy_Flag)
            .map(isTSS).toPropertyWhenPresent("isTSS", row::getIsTSS)
            .map(TSS_Team).toPropertyWhenPresent("TSS_Team", row::getTSS_Team)
            .map(areaOfRes).toPropertyWhenPresent("areaOfRes", row::getAreaOfRes)
            .map(CCC).toPropertyWhenPresent("CCC", row::getCCC)
            .map(company).toPropertyWhenPresent("company", row::getCompany)
            .map(ldap).toPropertyWhenPresent("ldap", row::getLdap)
            .map(vendorID).toPropertyWhenPresent("vendorID", row::getVendorID)
            .map(payCurr).toPropertyWhenPresent("payCurr", row::getPayCurr)
            .map(fax).toPropertyWhenPresent("fax", row::getFax)
            .map(ipPhone).toPropertyWhenPresent("ipPhone", row::getIpPhone)
            .map(staffNo).toPropertyWhenPresent("staffNo", row::getStaffNo)
            .map(position).toPropertyWhenPresent("position", row::getPosition)
            .map(nonRegular).toPropertyWhenPresent("nonRegular", row::getNonRegular)
            .map(createUser).toPropertyWhenPresent("createUser", row::getCreateUser)
            .map(createDate).toPropertyWhenPresent("createDate", row::getCreateDate)
            .map(lastUpdUser).toPropertyWhenPresent("lastUpdUser", row::getLastUpdUser)
            .map(lastUpdDate).toPropertyWhenPresent("lastUpdDate", row::getLastUpdDate)
            .map(reqQueueMDM).toPropertyWhenPresent("reqQueueMDM", row::getReqQueueMDM)
            .map(queueMDMErr).toPropertyWhenPresent("queueMDMErr", row::getQueueMDMErr)
            .map(userType).toPropertyWhenPresent("userType", row::getUserType)
            .map(accountOwner).toPropertyWhenPresent("accountOwner", row::getAccountOwner)
            .map(hkidNumber).toPropertyWhenPresent("hkidNumber", row::getHkidNumber)
            .map(passportNumber).toPropertyWhenPresent("passportNumber", row::getPassportNumber)
            .map(spouseHkidNumber).toPropertyWhenPresent("spouseHkidNumber", row::getSpouseHkidNumber)
            .map(child1HkidNumber).toPropertyWhenPresent("child1HkidNumber", row::getChild1HkidNumber)
            .map(child1PassportNumber).toPropertyWhenPresent("child1PassportNumber", row::getChild1PassportNumber)
            .map(child2HkidNumber).toPropertyWhenPresent("child2HkidNumber", row::getChild2HkidNumber)
            .map(child2PassportNumber).toPropertyWhenPresent("child2PassportNumber", row::getChild2PassportNumber)
            .map(child3HkidNumber).toPropertyWhenPresent("child3HkidNumber", row::getChild3HkidNumber)
            .map(child3PassportNumber).toPropertyWhenPresent("child3PassportNumber", row::getChild3PassportNumber)
            .map(bankName).toPropertyWhenPresent("bankName", row::getBankName)
            .map(bankBranch).toPropertyWhenPresent("bankBranch", row::getBankBranch)
            .map(accountName).toPropertyWhenPresent("accountName", row::getAccountName)
            .map(accountType).toPropertyWhenPresent("accountType", row::getAccountType)
            .map(accountNumber).toPropertyWhenPresent("accountNumber", row::getAccountNumber)
            .map(accountCurrency).toPropertyWhenPresent("accountCurrency", row::getAccountCurrency)
            .map(basicSalary).toPropertyWhenPresent("basicSalary", row::getBasicSalary)
            .map(housingAllowance).toPropertyWhenPresent("housingAllowance", row::getHousingAllowance)
            .map(yearEndBonus).toPropertyWhenPresent("yearEndBonus", row::getYearEndBonus)
            .map(annualTotal).toPropertyWhenPresent("annualTotal", row::getAnnualTotal)
            .map(salaryCurrency).toPropertyWhenPresent("salaryCurrency", row::getSalaryCurrency)
            .map(gratuityBonus).toPropertyWhenPresent("gratuityBonus", row::getGratuityBonus)
            .map(providentFund).toPropertyWhenPresent("providentFund", row::getProvidentFund)
            .map(spousePassportNumber).toPropertyWhenPresent("spousePassportNumber", row::getSpousePassportNumber)
            .map(annualTotalUS).toPropertyWhenPresent("annualTotalUS", row::getAnnualTotalUS)
            .map(password).toPropertyWhenPresent("password", row::getPassword)
            .map(passwordHistory1).toPropertyWhenPresent("passwordHistory1", row::getPasswordHistory1)
            .map(passwordHistory2).toPropertyWhenPresent("passwordHistory2", row::getPasswordHistory2)
            .map(passwordHistory3).toPropertyWhenPresent("passwordHistory3", row::getPasswordHistory3)
            .map(passwordHistory4).toPropertyWhenPresent("passwordHistory4", row::getPasswordHistory4)
            .map(passwordHistory5).toPropertyWhenPresent("passwordHistory5", row::getPasswordHistory5)
            .map(paymentAC).toPropertyWhenPresent("paymentAC", row::getPaymentAC)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    default Optional<StaffInfo> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, staffInfo, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    default List<StaffInfo> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, staffInfo, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    default List<StaffInfo> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, staffInfo, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    default Optional<StaffInfo> selectByPrimaryKey(String loginName_) {
        return selectOne(c ->
            c.where(loginName, isEqualTo(loginName_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, staffInfo, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    static UpdateDSL<UpdateModel> updateAllColumns(StaffInfo row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(loginName).equalTo(row::getLoginName)
                .set(staffNameFirst).equalTo(row::getStaffNameFirst)
                .set(staffNameLast).equalTo(row::getStaffNameLast)
                .set(staffNickname).equalTo(row::getStaffNickname)
                .set(staffNameChinese).equalTo(row::getStaffNameChinese)
                .set(manNo).equalTo(row::getManNo)
                .set(title).equalTo(row::getTitle)
                .set(dateJoined).equalTo(row::getDateJoined)
                .set(dateQuit).equalTo(row::getDateQuit)
                .set(maritalStatus).equalTo(row::getMaritalStatus)
                .set(placeBorn).equalTo(row::getPlaceBorn)
                .set(dateBorn).equalTo(row::getDateBorn)
                .set(sex).equalTo(row::getSex)
                .set(nationality).equalTo(row::getNationality)
                .set(homeAddress).equalTo(row::getHomeAddress)
                .set(overseaAddress).equalTo(row::getOverseaAddress)
                .set(phoneHome).equalTo(row::getPhoneHome)
                .set(phoneMobile).equalTo(row::getPhoneMobile)
                .set(spouseNameFirst).equalTo(row::getSpouseNameFirst)
                .set(spouseNameLast).equalTo(row::getSpouseNameLast)
                .set(spouseDateBorn).equalTo(row::getSpouseDateBorn)
                .set(spouseNationality).equalTo(row::getSpouseNationality)
                .set(spousePhoneNumber).equalTo(row::getSpousePhoneNumber)
                .set(child1NameFirst).equalTo(row::getChild1NameFirst)
                .set(child1NameLast).equalTo(row::getChild1NameLast)
                .set(child1DateBorn).equalTo(row::getChild1DateBorn)
                .set(child1Sex).equalTo(row::getChild1Sex)
                .set(child1Nationality).equalTo(row::getChild1Nationality)
                .set(child2NameFirst).equalTo(row::getChild2NameFirst)
                .set(child2NameLast).equalTo(row::getChild2NameLast)
                .set(child2DateBorn).equalTo(row::getChild2DateBorn)
                .set(child2Sex).equalTo(row::getChild2Sex)
                .set(child2Nationality).equalTo(row::getChild2Nationality)
                .set(child3NameFirst).equalTo(row::getChild3NameFirst)
                .set(child3NameLast).equalTo(row::getChild3NameLast)
                .set(child3DateBorn).equalTo(row::getChild3DateBorn)
                .set(child3Sex).equalTo(row::getChild3Sex)
                .set(child3Nationality).equalTo(row::getChild3Nationality)
                .set(emgNameFirst).equalTo(row::getEmgNameFirst)
                .set(emgNameLast).equalTo(row::getEmgNameLast)
                .set(emgNameChinese).equalTo(row::getEmgNameChinese)
                .set(emgRelationship).equalTo(row::getEmgRelationship)
                .set(emgPhoneHome).equalTo(row::getEmgPhoneHome)
                .set(emgPhoneMobile).equalTo(row::getEmgPhoneMobile)
                .set(grade).equalTo(row::getGrade)
                .set(leaveEntitled).equalTo(row::getLeaveEntitled)
                .set(leaveBalance).equalTo(row::getLeaveBalance)
                .set(lastYrBalance).equalTo(row::getLastYrBalance)
                .set(floaterleave).equalTo(row::getFloaterleave)
                .set(medicalClass).equalTo(row::getMedicalClass)
                .set(dateJoinedFund).equalTo(row::getDateJoinedFund)
                .set(officeLocation).equalTo(row::getOfficeLocation)
                .set(workPhone).equalTo(row::getWorkPhone)
                .set(department).equalTo(row::getDepartment)
                .set(password2).equalTo(row::getPassword2)
                .set(email).equalTo(row::getEmail)
                .set(original_Email).equalTo(row::getOriginal_Email)
                .set(staffACCode).equalTo(row::getStaffACCode)
                .set(staffCode).equalTo(row::getStaffCode)
                .set(costCentre).equalTo(row::getCostCentre)
                .set(type).equalTo(row::getType)
                .set(subRegionID).equalTo(row::getSubRegionID)
                .set(legalEntityID).equalTo(row::getLegalEntityID)
                .set(lastPwdChange).equalTo(row::getLastPwdChange)
                .set(adminChangePWD).equalTo(row::getAdminChangePWD)
                .set(lastEmailAlert).equalTo(row::getLastEmailAlert)
                .set(disabled).equalTo(row::getDisabled)
                .set(loginFail).equalTo(row::getLoginFail)
                .set(loginSuccess).equalTo(row::getLoginSuccess)
                .set(printTime).equalTo(row::getPrintTime)
                .set(isStaff).equalTo(row::getIsStaff)
                .set(remedy_Flag).equalTo(row::getRemedy_Flag)
                .set(isTSS).equalTo(row::getIsTSS)
                .set(TSS_Team).equalTo(row::getTSS_Team)
                .set(areaOfRes).equalTo(row::getAreaOfRes)
                .set(CCC).equalTo(row::getCCC)
                .set(company).equalTo(row::getCompany)
                .set(ldap).equalTo(row::getLdap)
                .set(vendorID).equalTo(row::getVendorID)
                .set(payCurr).equalTo(row::getPayCurr)
                .set(fax).equalTo(row::getFax)
                .set(ipPhone).equalTo(row::getIpPhone)
                .set(staffNo).equalTo(row::getStaffNo)
                .set(position).equalTo(row::getPosition)
                .set(nonRegular).equalTo(row::getNonRegular)
                .set(createUser).equalTo(row::getCreateUser)
                .set(createDate).equalTo(row::getCreateDate)
                .set(lastUpdUser).equalTo(row::getLastUpdUser)
                .set(lastUpdDate).equalTo(row::getLastUpdDate)
                .set(reqQueueMDM).equalTo(row::getReqQueueMDM)
                .set(queueMDMErr).equalTo(row::getQueueMDMErr)
                .set(userType).equalTo(row::getUserType)
                .set(accountOwner).equalTo(row::getAccountOwner)
                .set(hkidNumber).equalTo(row::getHkidNumber)
                .set(passportNumber).equalTo(row::getPassportNumber)
                .set(spouseHkidNumber).equalTo(row::getSpouseHkidNumber)
                .set(child1HkidNumber).equalTo(row::getChild1HkidNumber)
                .set(child1PassportNumber).equalTo(row::getChild1PassportNumber)
                .set(child2HkidNumber).equalTo(row::getChild2HkidNumber)
                .set(child2PassportNumber).equalTo(row::getChild2PassportNumber)
                .set(child3HkidNumber).equalTo(row::getChild3HkidNumber)
                .set(child3PassportNumber).equalTo(row::getChild3PassportNumber)
                .set(bankName).equalTo(row::getBankName)
                .set(bankBranch).equalTo(row::getBankBranch)
                .set(accountName).equalTo(row::getAccountName)
                .set(accountType).equalTo(row::getAccountType)
                .set(accountNumber).equalTo(row::getAccountNumber)
                .set(accountCurrency).equalTo(row::getAccountCurrency)
                .set(basicSalary).equalTo(row::getBasicSalary)
                .set(housingAllowance).equalTo(row::getHousingAllowance)
                .set(yearEndBonus).equalTo(row::getYearEndBonus)
                .set(annualTotal).equalTo(row::getAnnualTotal)
                .set(salaryCurrency).equalTo(row::getSalaryCurrency)
                .set(gratuityBonus).equalTo(row::getGratuityBonus)
                .set(providentFund).equalTo(row::getProvidentFund)
                .set(spousePassportNumber).equalTo(row::getSpousePassportNumber)
                .set(annualTotalUS).equalTo(row::getAnnualTotalUS)
                .set(password).equalTo(row::getPassword)
                .set(passwordHistory1).equalTo(row::getPasswordHistory1)
                .set(passwordHistory2).equalTo(row::getPasswordHistory2)
                .set(passwordHistory3).equalTo(row::getPasswordHistory3)
                .set(passwordHistory4).equalTo(row::getPasswordHistory4)
                .set(passwordHistory5).equalTo(row::getPasswordHistory5)
                .set(paymentAC).equalTo(row::getPaymentAC);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(StaffInfo row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(loginName).equalToWhenPresent(row::getLoginName)
                .set(staffNameFirst).equalToWhenPresent(row::getStaffNameFirst)
                .set(staffNameLast).equalToWhenPresent(row::getStaffNameLast)
                .set(staffNickname).equalToWhenPresent(row::getStaffNickname)
                .set(staffNameChinese).equalToWhenPresent(row::getStaffNameChinese)
                .set(manNo).equalToWhenPresent(row::getManNo)
                .set(title).equalToWhenPresent(row::getTitle)
                .set(dateJoined).equalToWhenPresent(row::getDateJoined)
                .set(dateQuit).equalToWhenPresent(row::getDateQuit)
                .set(maritalStatus).equalToWhenPresent(row::getMaritalStatus)
                .set(placeBorn).equalToWhenPresent(row::getPlaceBorn)
                .set(dateBorn).equalToWhenPresent(row::getDateBorn)
                .set(sex).equalToWhenPresent(row::getSex)
                .set(nationality).equalToWhenPresent(row::getNationality)
                .set(homeAddress).equalToWhenPresent(row::getHomeAddress)
                .set(overseaAddress).equalToWhenPresent(row::getOverseaAddress)
                .set(phoneHome).equalToWhenPresent(row::getPhoneHome)
                .set(phoneMobile).equalToWhenPresent(row::getPhoneMobile)
                .set(spouseNameFirst).equalToWhenPresent(row::getSpouseNameFirst)
                .set(spouseNameLast).equalToWhenPresent(row::getSpouseNameLast)
                .set(spouseDateBorn).equalToWhenPresent(row::getSpouseDateBorn)
                .set(spouseNationality).equalToWhenPresent(row::getSpouseNationality)
                .set(spousePhoneNumber).equalToWhenPresent(row::getSpousePhoneNumber)
                .set(child1NameFirst).equalToWhenPresent(row::getChild1NameFirst)
                .set(child1NameLast).equalToWhenPresent(row::getChild1NameLast)
                .set(child1DateBorn).equalToWhenPresent(row::getChild1DateBorn)
                .set(child1Sex).equalToWhenPresent(row::getChild1Sex)
                .set(child1Nationality).equalToWhenPresent(row::getChild1Nationality)
                .set(child2NameFirst).equalToWhenPresent(row::getChild2NameFirst)
                .set(child2NameLast).equalToWhenPresent(row::getChild2NameLast)
                .set(child2DateBorn).equalToWhenPresent(row::getChild2DateBorn)
                .set(child2Sex).equalToWhenPresent(row::getChild2Sex)
                .set(child2Nationality).equalToWhenPresent(row::getChild2Nationality)
                .set(child3NameFirst).equalToWhenPresent(row::getChild3NameFirst)
                .set(child3NameLast).equalToWhenPresent(row::getChild3NameLast)
                .set(child3DateBorn).equalToWhenPresent(row::getChild3DateBorn)
                .set(child3Sex).equalToWhenPresent(row::getChild3Sex)
                .set(child3Nationality).equalToWhenPresent(row::getChild3Nationality)
                .set(emgNameFirst).equalToWhenPresent(row::getEmgNameFirst)
                .set(emgNameLast).equalToWhenPresent(row::getEmgNameLast)
                .set(emgNameChinese).equalToWhenPresent(row::getEmgNameChinese)
                .set(emgRelationship).equalToWhenPresent(row::getEmgRelationship)
                .set(emgPhoneHome).equalToWhenPresent(row::getEmgPhoneHome)
                .set(emgPhoneMobile).equalToWhenPresent(row::getEmgPhoneMobile)
                .set(grade).equalToWhenPresent(row::getGrade)
                .set(leaveEntitled).equalToWhenPresent(row::getLeaveEntitled)
                .set(leaveBalance).equalToWhenPresent(row::getLeaveBalance)
                .set(lastYrBalance).equalToWhenPresent(row::getLastYrBalance)
                .set(floaterleave).equalToWhenPresent(row::getFloaterleave)
                .set(medicalClass).equalToWhenPresent(row::getMedicalClass)
                .set(dateJoinedFund).equalToWhenPresent(row::getDateJoinedFund)
                .set(officeLocation).equalToWhenPresent(row::getOfficeLocation)
                .set(workPhone).equalToWhenPresent(row::getWorkPhone)
                .set(department).equalToWhenPresent(row::getDepartment)
                .set(password2).equalToWhenPresent(row::getPassword2)
                .set(email).equalToWhenPresent(row::getEmail)
                .set(original_Email).equalToWhenPresent(row::getOriginal_Email)
                .set(staffACCode).equalToWhenPresent(row::getStaffACCode)
                .set(staffCode).equalToWhenPresent(row::getStaffCode)
                .set(costCentre).equalToWhenPresent(row::getCostCentre)
                .set(type).equalToWhenPresent(row::getType)
                .set(subRegionID).equalToWhenPresent(row::getSubRegionID)
                .set(legalEntityID).equalToWhenPresent(row::getLegalEntityID)
                .set(lastPwdChange).equalToWhenPresent(row::getLastPwdChange)
                .set(adminChangePWD).equalToWhenPresent(row::getAdminChangePWD)
                .set(lastEmailAlert).equalToWhenPresent(row::getLastEmailAlert)
                .set(disabled).equalToWhenPresent(row::getDisabled)
                .set(loginFail).equalToWhenPresent(row::getLoginFail)
                .set(loginSuccess).equalToWhenPresent(row::getLoginSuccess)
                .set(printTime).equalToWhenPresent(row::getPrintTime)
                .set(isStaff).equalToWhenPresent(row::getIsStaff)
                .set(remedy_Flag).equalToWhenPresent(row::getRemedy_Flag)
                .set(isTSS).equalToWhenPresent(row::getIsTSS)
                .set(TSS_Team).equalToWhenPresent(row::getTSS_Team)
                .set(areaOfRes).equalToWhenPresent(row::getAreaOfRes)
                .set(CCC).equalToWhenPresent(row::getCCC)
                .set(company).equalToWhenPresent(row::getCompany)
                .set(ldap).equalToWhenPresent(row::getLdap)
                .set(vendorID).equalToWhenPresent(row::getVendorID)
                .set(payCurr).equalToWhenPresent(row::getPayCurr)
                .set(fax).equalToWhenPresent(row::getFax)
                .set(ipPhone).equalToWhenPresent(row::getIpPhone)
                .set(staffNo).equalToWhenPresent(row::getStaffNo)
                .set(position).equalToWhenPresent(row::getPosition)
                .set(nonRegular).equalToWhenPresent(row::getNonRegular)
                .set(createUser).equalToWhenPresent(row::getCreateUser)
                .set(createDate).equalToWhenPresent(row::getCreateDate)
                .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser)
                .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
                .set(reqQueueMDM).equalToWhenPresent(row::getReqQueueMDM)
                .set(queueMDMErr).equalToWhenPresent(row::getQueueMDMErr)
                .set(userType).equalToWhenPresent(row::getUserType)
                .set(accountOwner).equalToWhenPresent(row::getAccountOwner)
                .set(hkidNumber).equalToWhenPresent(row::getHkidNumber)
                .set(passportNumber).equalToWhenPresent(row::getPassportNumber)
                .set(spouseHkidNumber).equalToWhenPresent(row::getSpouseHkidNumber)
                .set(child1HkidNumber).equalToWhenPresent(row::getChild1HkidNumber)
                .set(child1PassportNumber).equalToWhenPresent(row::getChild1PassportNumber)
                .set(child2HkidNumber).equalToWhenPresent(row::getChild2HkidNumber)
                .set(child2PassportNumber).equalToWhenPresent(row::getChild2PassportNumber)
                .set(child3HkidNumber).equalToWhenPresent(row::getChild3HkidNumber)
                .set(child3PassportNumber).equalToWhenPresent(row::getChild3PassportNumber)
                .set(bankName).equalToWhenPresent(row::getBankName)
                .set(bankBranch).equalToWhenPresent(row::getBankBranch)
                .set(accountName).equalToWhenPresent(row::getAccountName)
                .set(accountType).equalToWhenPresent(row::getAccountType)
                .set(accountNumber).equalToWhenPresent(row::getAccountNumber)
                .set(accountCurrency).equalToWhenPresent(row::getAccountCurrency)
                .set(basicSalary).equalToWhenPresent(row::getBasicSalary)
                .set(housingAllowance).equalToWhenPresent(row::getHousingAllowance)
                .set(yearEndBonus).equalToWhenPresent(row::getYearEndBonus)
                .set(annualTotal).equalToWhenPresent(row::getAnnualTotal)
                .set(salaryCurrency).equalToWhenPresent(row::getSalaryCurrency)
                .set(gratuityBonus).equalToWhenPresent(row::getGratuityBonus)
                .set(providentFund).equalToWhenPresent(row::getProvidentFund)
                .set(spousePassportNumber).equalToWhenPresent(row::getSpousePassportNumber)
                .set(annualTotalUS).equalToWhenPresent(row::getAnnualTotalUS)
                .set(password).equalToWhenPresent(row::getPassword)
                .set(passwordHistory1).equalToWhenPresent(row::getPasswordHistory1)
                .set(passwordHistory2).equalToWhenPresent(row::getPasswordHistory2)
                .set(passwordHistory3).equalToWhenPresent(row::getPasswordHistory3)
                .set(passwordHistory4).equalToWhenPresent(row::getPasswordHistory4)
                .set(passwordHistory5).equalToWhenPresent(row::getPasswordHistory5)
                .set(paymentAC).equalToWhenPresent(row::getPaymentAC);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    default int updateByPrimaryKey(StaffInfo row) {
        return update(c ->
            c.set(staffNameFirst).equalTo(row::getStaffNameFirst)
            .set(staffNameLast).equalTo(row::getStaffNameLast)
            .set(staffNickname).equalTo(row::getStaffNickname)
            .set(staffNameChinese).equalTo(row::getStaffNameChinese)
            .set(manNo).equalTo(row::getManNo)
            .set(title).equalTo(row::getTitle)
            .set(dateJoined).equalTo(row::getDateJoined)
            .set(dateQuit).equalTo(row::getDateQuit)
            .set(maritalStatus).equalTo(row::getMaritalStatus)
            .set(placeBorn).equalTo(row::getPlaceBorn)
            .set(dateBorn).equalTo(row::getDateBorn)
            .set(sex).equalTo(row::getSex)
            .set(nationality).equalTo(row::getNationality)
            .set(homeAddress).equalTo(row::getHomeAddress)
            .set(overseaAddress).equalTo(row::getOverseaAddress)
            .set(phoneHome).equalTo(row::getPhoneHome)
            .set(phoneMobile).equalTo(row::getPhoneMobile)
            .set(spouseNameFirst).equalTo(row::getSpouseNameFirst)
            .set(spouseNameLast).equalTo(row::getSpouseNameLast)
            .set(spouseDateBorn).equalTo(row::getSpouseDateBorn)
            .set(spouseNationality).equalTo(row::getSpouseNationality)
            .set(spousePhoneNumber).equalTo(row::getSpousePhoneNumber)
            .set(child1NameFirst).equalTo(row::getChild1NameFirst)
            .set(child1NameLast).equalTo(row::getChild1NameLast)
            .set(child1DateBorn).equalTo(row::getChild1DateBorn)
            .set(child1Sex).equalTo(row::getChild1Sex)
            .set(child1Nationality).equalTo(row::getChild1Nationality)
            .set(child2NameFirst).equalTo(row::getChild2NameFirst)
            .set(child2NameLast).equalTo(row::getChild2NameLast)
            .set(child2DateBorn).equalTo(row::getChild2DateBorn)
            .set(child2Sex).equalTo(row::getChild2Sex)
            .set(child2Nationality).equalTo(row::getChild2Nationality)
            .set(child3NameFirst).equalTo(row::getChild3NameFirst)
            .set(child3NameLast).equalTo(row::getChild3NameLast)
            .set(child3DateBorn).equalTo(row::getChild3DateBorn)
            .set(child3Sex).equalTo(row::getChild3Sex)
            .set(child3Nationality).equalTo(row::getChild3Nationality)
            .set(emgNameFirst).equalTo(row::getEmgNameFirst)
            .set(emgNameLast).equalTo(row::getEmgNameLast)
            .set(emgNameChinese).equalTo(row::getEmgNameChinese)
            .set(emgRelationship).equalTo(row::getEmgRelationship)
            .set(emgPhoneHome).equalTo(row::getEmgPhoneHome)
            .set(emgPhoneMobile).equalTo(row::getEmgPhoneMobile)
            .set(grade).equalTo(row::getGrade)
            .set(leaveEntitled).equalTo(row::getLeaveEntitled)
            .set(leaveBalance).equalTo(row::getLeaveBalance)
            .set(lastYrBalance).equalTo(row::getLastYrBalance)
            .set(floaterleave).equalTo(row::getFloaterleave)
            .set(medicalClass).equalTo(row::getMedicalClass)
            .set(dateJoinedFund).equalTo(row::getDateJoinedFund)
            .set(officeLocation).equalTo(row::getOfficeLocation)
            .set(workPhone).equalTo(row::getWorkPhone)
            .set(department).equalTo(row::getDepartment)
            .set(password2).equalTo(row::getPassword2)
            .set(email).equalTo(row::getEmail)
            .set(original_Email).equalTo(row::getOriginal_Email)
            .set(staffACCode).equalTo(row::getStaffACCode)
            .set(staffCode).equalTo(row::getStaffCode)
            .set(costCentre).equalTo(row::getCostCentre)
            .set(type).equalTo(row::getType)
            .set(subRegionID).equalTo(row::getSubRegionID)
            .set(legalEntityID).equalTo(row::getLegalEntityID)
            .set(lastPwdChange).equalTo(row::getLastPwdChange)
            .set(adminChangePWD).equalTo(row::getAdminChangePWD)
            .set(lastEmailAlert).equalTo(row::getLastEmailAlert)
            .set(disabled).equalTo(row::getDisabled)
            .set(loginFail).equalTo(row::getLoginFail)
            .set(loginSuccess).equalTo(row::getLoginSuccess)
            .set(printTime).equalTo(row::getPrintTime)
            .set(isStaff).equalTo(row::getIsStaff)
            .set(remedy_Flag).equalTo(row::getRemedy_Flag)
            .set(isTSS).equalTo(row::getIsTSS)
            .set(TSS_Team).equalTo(row::getTSS_Team)
            .set(areaOfRes).equalTo(row::getAreaOfRes)
            .set(CCC).equalTo(row::getCCC)
            .set(company).equalTo(row::getCompany)
            .set(ldap).equalTo(row::getLdap)
            .set(vendorID).equalTo(row::getVendorID)
            .set(payCurr).equalTo(row::getPayCurr)
            .set(fax).equalTo(row::getFax)
            .set(ipPhone).equalTo(row::getIpPhone)
            .set(staffNo).equalTo(row::getStaffNo)
            .set(position).equalTo(row::getPosition)
            .set(nonRegular).equalTo(row::getNonRegular)
            .set(createUser).equalTo(row::getCreateUser)
            .set(createDate).equalTo(row::getCreateDate)
            .set(lastUpdUser).equalTo(row::getLastUpdUser)
            .set(lastUpdDate).equalTo(row::getLastUpdDate)
            .set(reqQueueMDM).equalTo(row::getReqQueueMDM)
            .set(queueMDMErr).equalTo(row::getQueueMDMErr)
            .set(userType).equalTo(row::getUserType)
            .set(accountOwner).equalTo(row::getAccountOwner)
            .set(hkidNumber).equalTo(row::getHkidNumber)
            .set(passportNumber).equalTo(row::getPassportNumber)
            .set(spouseHkidNumber).equalTo(row::getSpouseHkidNumber)
            .set(child1HkidNumber).equalTo(row::getChild1HkidNumber)
            .set(child1PassportNumber).equalTo(row::getChild1PassportNumber)
            .set(child2HkidNumber).equalTo(row::getChild2HkidNumber)
            .set(child2PassportNumber).equalTo(row::getChild2PassportNumber)
            .set(child3HkidNumber).equalTo(row::getChild3HkidNumber)
            .set(child3PassportNumber).equalTo(row::getChild3PassportNumber)
            .set(bankName).equalTo(row::getBankName)
            .set(bankBranch).equalTo(row::getBankBranch)
            .set(accountName).equalTo(row::getAccountName)
            .set(accountType).equalTo(row::getAccountType)
            .set(accountNumber).equalTo(row::getAccountNumber)
            .set(accountCurrency).equalTo(row::getAccountCurrency)
            .set(basicSalary).equalTo(row::getBasicSalary)
            .set(housingAllowance).equalTo(row::getHousingAllowance)
            .set(yearEndBonus).equalTo(row::getYearEndBonus)
            .set(annualTotal).equalTo(row::getAnnualTotal)
            .set(salaryCurrency).equalTo(row::getSalaryCurrency)
            .set(gratuityBonus).equalTo(row::getGratuityBonus)
            .set(providentFund).equalTo(row::getProvidentFund)
            .set(spousePassportNumber).equalTo(row::getSpousePassportNumber)
            .set(annualTotalUS).equalTo(row::getAnnualTotalUS)
            .set(password).equalTo(row::getPassword)
            .set(passwordHistory1).equalTo(row::getPasswordHistory1)
            .set(passwordHistory2).equalTo(row::getPasswordHistory2)
            .set(passwordHistory3).equalTo(row::getPasswordHistory3)
            .set(passwordHistory4).equalTo(row::getPasswordHistory4)
            .set(passwordHistory5).equalTo(row::getPasswordHistory5)
            .set(paymentAC).equalTo(row::getPaymentAC)
            .where(loginName, isEqualTo(row::getLoginName))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.769+08:00", comments="Source Table: tblStaffInfo")
    default int updateByPrimaryKeySelective(StaffInfo row) {
        return update(c ->
            c.set(staffNameFirst).equalToWhenPresent(row::getStaffNameFirst)
            .set(staffNameLast).equalToWhenPresent(row::getStaffNameLast)
            .set(staffNickname).equalToWhenPresent(row::getStaffNickname)
            .set(staffNameChinese).equalToWhenPresent(row::getStaffNameChinese)
            .set(manNo).equalToWhenPresent(row::getManNo)
            .set(title).equalToWhenPresent(row::getTitle)
            .set(dateJoined).equalToWhenPresent(row::getDateJoined)
            .set(dateQuit).equalToWhenPresent(row::getDateQuit)
            .set(maritalStatus).equalToWhenPresent(row::getMaritalStatus)
            .set(placeBorn).equalToWhenPresent(row::getPlaceBorn)
            .set(dateBorn).equalToWhenPresent(row::getDateBorn)
            .set(sex).equalToWhenPresent(row::getSex)
            .set(nationality).equalToWhenPresent(row::getNationality)
            .set(homeAddress).equalToWhenPresent(row::getHomeAddress)
            .set(overseaAddress).equalToWhenPresent(row::getOverseaAddress)
            .set(phoneHome).equalToWhenPresent(row::getPhoneHome)
            .set(phoneMobile).equalToWhenPresent(row::getPhoneMobile)
            .set(spouseNameFirst).equalToWhenPresent(row::getSpouseNameFirst)
            .set(spouseNameLast).equalToWhenPresent(row::getSpouseNameLast)
            .set(spouseDateBorn).equalToWhenPresent(row::getSpouseDateBorn)
            .set(spouseNationality).equalToWhenPresent(row::getSpouseNationality)
            .set(spousePhoneNumber).equalToWhenPresent(row::getSpousePhoneNumber)
            .set(child1NameFirst).equalToWhenPresent(row::getChild1NameFirst)
            .set(child1NameLast).equalToWhenPresent(row::getChild1NameLast)
            .set(child1DateBorn).equalToWhenPresent(row::getChild1DateBorn)
            .set(child1Sex).equalToWhenPresent(row::getChild1Sex)
            .set(child1Nationality).equalToWhenPresent(row::getChild1Nationality)
            .set(child2NameFirst).equalToWhenPresent(row::getChild2NameFirst)
            .set(child2NameLast).equalToWhenPresent(row::getChild2NameLast)
            .set(child2DateBorn).equalToWhenPresent(row::getChild2DateBorn)
            .set(child2Sex).equalToWhenPresent(row::getChild2Sex)
            .set(child2Nationality).equalToWhenPresent(row::getChild2Nationality)
            .set(child3NameFirst).equalToWhenPresent(row::getChild3NameFirst)
            .set(child3NameLast).equalToWhenPresent(row::getChild3NameLast)
            .set(child3DateBorn).equalToWhenPresent(row::getChild3DateBorn)
            .set(child3Sex).equalToWhenPresent(row::getChild3Sex)
            .set(child3Nationality).equalToWhenPresent(row::getChild3Nationality)
            .set(emgNameFirst).equalToWhenPresent(row::getEmgNameFirst)
            .set(emgNameLast).equalToWhenPresent(row::getEmgNameLast)
            .set(emgNameChinese).equalToWhenPresent(row::getEmgNameChinese)
            .set(emgRelationship).equalToWhenPresent(row::getEmgRelationship)
            .set(emgPhoneHome).equalToWhenPresent(row::getEmgPhoneHome)
            .set(emgPhoneMobile).equalToWhenPresent(row::getEmgPhoneMobile)
            .set(grade).equalToWhenPresent(row::getGrade)
            .set(leaveEntitled).equalToWhenPresent(row::getLeaveEntitled)
            .set(leaveBalance).equalToWhenPresent(row::getLeaveBalance)
            .set(lastYrBalance).equalToWhenPresent(row::getLastYrBalance)
            .set(floaterleave).equalToWhenPresent(row::getFloaterleave)
            .set(medicalClass).equalToWhenPresent(row::getMedicalClass)
            .set(dateJoinedFund).equalToWhenPresent(row::getDateJoinedFund)
            .set(officeLocation).equalToWhenPresent(row::getOfficeLocation)
            .set(workPhone).equalToWhenPresent(row::getWorkPhone)
            .set(department).equalToWhenPresent(row::getDepartment)
            .set(password2).equalToWhenPresent(row::getPassword2)
            .set(email).equalToWhenPresent(row::getEmail)
            .set(original_Email).equalToWhenPresent(row::getOriginal_Email)
            .set(staffACCode).equalToWhenPresent(row::getStaffACCode)
            .set(staffCode).equalToWhenPresent(row::getStaffCode)
            .set(costCentre).equalToWhenPresent(row::getCostCentre)
            .set(type).equalToWhenPresent(row::getType)
            .set(subRegionID).equalToWhenPresent(row::getSubRegionID)
            .set(legalEntityID).equalToWhenPresent(row::getLegalEntityID)
            .set(lastPwdChange).equalToWhenPresent(row::getLastPwdChange)
            .set(adminChangePWD).equalToWhenPresent(row::getAdminChangePWD)
            .set(lastEmailAlert).equalToWhenPresent(row::getLastEmailAlert)
            .set(disabled).equalToWhenPresent(row::getDisabled)
            .set(loginFail).equalToWhenPresent(row::getLoginFail)
            .set(loginSuccess).equalToWhenPresent(row::getLoginSuccess)
            .set(printTime).equalToWhenPresent(row::getPrintTime)
            .set(isStaff).equalToWhenPresent(row::getIsStaff)
            .set(remedy_Flag).equalToWhenPresent(row::getRemedy_Flag)
            .set(isTSS).equalToWhenPresent(row::getIsTSS)
            .set(TSS_Team).equalToWhenPresent(row::getTSS_Team)
            .set(areaOfRes).equalToWhenPresent(row::getAreaOfRes)
            .set(CCC).equalToWhenPresent(row::getCCC)
            .set(company).equalToWhenPresent(row::getCompany)
            .set(ldap).equalToWhenPresent(row::getLdap)
            .set(vendorID).equalToWhenPresent(row::getVendorID)
            .set(payCurr).equalToWhenPresent(row::getPayCurr)
            .set(fax).equalToWhenPresent(row::getFax)
            .set(ipPhone).equalToWhenPresent(row::getIpPhone)
            .set(staffNo).equalToWhenPresent(row::getStaffNo)
            .set(position).equalToWhenPresent(row::getPosition)
            .set(nonRegular).equalToWhenPresent(row::getNonRegular)
            .set(createUser).equalToWhenPresent(row::getCreateUser)
            .set(createDate).equalToWhenPresent(row::getCreateDate)
            .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser)
            .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
            .set(reqQueueMDM).equalToWhenPresent(row::getReqQueueMDM)
            .set(queueMDMErr).equalToWhenPresent(row::getQueueMDMErr)
            .set(userType).equalToWhenPresent(row::getUserType)
            .set(accountOwner).equalToWhenPresent(row::getAccountOwner)
            .set(hkidNumber).equalToWhenPresent(row::getHkidNumber)
            .set(passportNumber).equalToWhenPresent(row::getPassportNumber)
            .set(spouseHkidNumber).equalToWhenPresent(row::getSpouseHkidNumber)
            .set(child1HkidNumber).equalToWhenPresent(row::getChild1HkidNumber)
            .set(child1PassportNumber).equalToWhenPresent(row::getChild1PassportNumber)
            .set(child2HkidNumber).equalToWhenPresent(row::getChild2HkidNumber)
            .set(child2PassportNumber).equalToWhenPresent(row::getChild2PassportNumber)
            .set(child3HkidNumber).equalToWhenPresent(row::getChild3HkidNumber)
            .set(child3PassportNumber).equalToWhenPresent(row::getChild3PassportNumber)
            .set(bankName).equalToWhenPresent(row::getBankName)
            .set(bankBranch).equalToWhenPresent(row::getBankBranch)
            .set(accountName).equalToWhenPresent(row::getAccountName)
            .set(accountType).equalToWhenPresent(row::getAccountType)
            .set(accountNumber).equalToWhenPresent(row::getAccountNumber)
            .set(accountCurrency).equalToWhenPresent(row::getAccountCurrency)
            .set(basicSalary).equalToWhenPresent(row::getBasicSalary)
            .set(housingAllowance).equalToWhenPresent(row::getHousingAllowance)
            .set(yearEndBonus).equalToWhenPresent(row::getYearEndBonus)
            .set(annualTotal).equalToWhenPresent(row::getAnnualTotal)
            .set(salaryCurrency).equalToWhenPresent(row::getSalaryCurrency)
            .set(gratuityBonus).equalToWhenPresent(row::getGratuityBonus)
            .set(providentFund).equalToWhenPresent(row::getProvidentFund)
            .set(spousePassportNumber).equalToWhenPresent(row::getSpousePassportNumber)
            .set(annualTotalUS).equalToWhenPresent(row::getAnnualTotalUS)
            .set(password).equalToWhenPresent(row::getPassword)
            .set(passwordHistory1).equalToWhenPresent(row::getPasswordHistory1)
            .set(passwordHistory2).equalToWhenPresent(row::getPasswordHistory2)
            .set(passwordHistory3).equalToWhenPresent(row::getPasswordHistory3)
            .set(passwordHistory4).equalToWhenPresent(row::getPasswordHistory4)
            .set(passwordHistory5).equalToWhenPresent(row::getPasswordHistory5)
            .set(paymentAC).equalToWhenPresent(row::getPaymentAC)
            .where(loginName, isEqualTo(row::getLoginName))
        );
    }
}