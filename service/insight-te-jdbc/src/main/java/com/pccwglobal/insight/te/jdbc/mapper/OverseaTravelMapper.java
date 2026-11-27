package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.OverseaTravel;
import java.util.List;
import java.util.Optional;
import javax.annotation.Generated;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.delete.DeleteDSLCompleter;
import org.mybatis.dynamic.sql.insert.render.InsertStatementProvider;
import org.mybatis.dynamic.sql.select.CountDSLCompleter;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.update.UpdateDSL;
import org.mybatis.dynamic.sql.update.UpdateDSLCompleter;
import org.mybatis.dynamic.sql.update.UpdateModel;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.CommonCountMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonDeleteMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonUpdateMapper;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;

@Mapper
public interface OverseaTravelMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    BasicColumn[] selectList = BasicColumn.columnList(ID, OTRefNo, masterOT, reqDate, createdBy, requester, position, department, localCcy, travelClass, dateFrm1, dateTo1, dest1, city1, flight1, reason1, contact1, hotelCh1, airFare1, entertainment1, inlandExp1, recreatExp1, selfMealExp1, otherTrvlExp1, dateFrm2, dateTo2, dest2, city2, flight2, reason2, contact2, hotelCh2, airFare2, entertainment2, inlandExp2, recreatExp2, selfMealExp2, otherTrvlExp2, dateFrm3, dateTo3, dest3, city3, flight3, reason3, contact3, hotelCh3, airFare3, entertainment3, inlandExp3, recreatExp3, selfMealExp3, otherTrvlExp3, balance, coverDuty, noOfApprover, approver1, date1, status1, approver2, date2, status2, approver3, date3, status3, salesApprover, status4, date4, BUCFO, status5, date5, CEO, status6, date6, processedBy, processDate, processStatus, formStatus, appr_1st_Esc, appr_n_Esc, proc_1st_Esc, proc_n_Esc, joinEvent, hotelStar1, hotelStar2, hotelStar3, groupApproval, groupAppr, groupApprStatus, groupApprDate, addRemark, othrExpDesc, holdReason);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<OverseaTravel> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="OverseaTravelResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="OTRefNo", property="OTRefNo", jdbcType=JdbcType.VARCHAR),
        @Result(column="MasterOT", property="masterOT", jdbcType=JdbcType.INTEGER),
        @Result(column="ReqDate", property="reqDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="CreatedBy", property="createdBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="Requester", property="requester", jdbcType=JdbcType.VARCHAR),
        @Result(column="Position", property="position", jdbcType=JdbcType.VARCHAR),
        @Result(column="Department", property="department", jdbcType=JdbcType.CHAR),
        @Result(column="LocalCcy", property="localCcy", jdbcType=JdbcType.CHAR),
        @Result(column="Class", property="travelClass", jdbcType=JdbcType.VARCHAR),
        @Result(column="DateFrm1", property="dateFrm1", jdbcType=JdbcType.DATE),
        @Result(column="DateTo1", property="dateTo1", jdbcType=JdbcType.DATE),
        @Result(column="Dest1", property="dest1", jdbcType=JdbcType.CHAR),
        @Result(column="City1", property="city1", jdbcType=JdbcType.VARCHAR),
        @Result(column="Flight1", property="flight1", jdbcType=JdbcType.DECIMAL),
        @Result(column="Reason1", property="reason1", jdbcType=JdbcType.VARCHAR),
        @Result(column="Contact1", property="contact1", jdbcType=JdbcType.VARCHAR),
        @Result(column="HotelCh1", property="hotelCh1", jdbcType=JdbcType.DECIMAL),
        @Result(column="AirFare1", property="airFare1", jdbcType=JdbcType.DECIMAL),
        @Result(column="Entertainment1", property="entertainment1", jdbcType=JdbcType.DECIMAL),
        @Result(column="InlandExp1", property="inlandExp1", jdbcType=JdbcType.DECIMAL),
        @Result(column="RecreatExp1", property="recreatExp1", jdbcType=JdbcType.DECIMAL),
        @Result(column="SelfMealExp1", property="selfMealExp1", jdbcType=JdbcType.DECIMAL),
        @Result(column="OtherTrvlExp1", property="otherTrvlExp1", jdbcType=JdbcType.DECIMAL),
        @Result(column="DateFrm2", property="dateFrm2", jdbcType=JdbcType.DATE),
        @Result(column="DateTo2", property="dateTo2", jdbcType=JdbcType.DATE),
        @Result(column="Dest2", property="dest2", jdbcType=JdbcType.CHAR),
        @Result(column="City2", property="city2", jdbcType=JdbcType.VARCHAR),
        @Result(column="Flight2", property="flight2", jdbcType=JdbcType.DECIMAL),
        @Result(column="Reason2", property="reason2", jdbcType=JdbcType.VARCHAR),
        @Result(column="Contact2", property="contact2", jdbcType=JdbcType.VARCHAR),
        @Result(column="HotelCh2", property="hotelCh2", jdbcType=JdbcType.DECIMAL),
        @Result(column="AirFare2", property="airFare2", jdbcType=JdbcType.DECIMAL),
        @Result(column="Entertainment2", property="entertainment2", jdbcType=JdbcType.DECIMAL),
        @Result(column="InlandExp2", property="inlandExp2", jdbcType=JdbcType.DECIMAL),
        @Result(column="RecreatExp2", property="recreatExp2", jdbcType=JdbcType.DECIMAL),
        @Result(column="SelfMealExp2", property="selfMealExp2", jdbcType=JdbcType.DECIMAL),
        @Result(column="OtherTrvlExp2", property="otherTrvlExp2", jdbcType=JdbcType.DECIMAL),
        @Result(column="DateFrm3", property="dateFrm3", jdbcType=JdbcType.DATE),
        @Result(column="DateTo3", property="dateTo3", jdbcType=JdbcType.DATE),
        @Result(column="Dest3", property="dest3", jdbcType=JdbcType.CHAR),
        @Result(column="City3", property="city3", jdbcType=JdbcType.VARCHAR),
        @Result(column="Flight3", property="flight3", jdbcType=JdbcType.DECIMAL),
        @Result(column="Reason3", property="reason3", jdbcType=JdbcType.VARCHAR),
        @Result(column="Contact3", property="contact3", jdbcType=JdbcType.VARCHAR),
        @Result(column="HotelCh3", property="hotelCh3", jdbcType=JdbcType.DECIMAL),
        @Result(column="AirFare3", property="airFare3", jdbcType=JdbcType.DECIMAL),
        @Result(column="Entertainment3", property="entertainment3", jdbcType=JdbcType.DECIMAL),
        @Result(column="InlandExp3", property="inlandExp3", jdbcType=JdbcType.DECIMAL),
        @Result(column="RecreatExp3", property="recreatExp3", jdbcType=JdbcType.DECIMAL),
        @Result(column="SelfMealExp3", property="selfMealExp3", jdbcType=JdbcType.DECIMAL),
        @Result(column="OtherTrvlExp3", property="otherTrvlExp3", jdbcType=JdbcType.DECIMAL),
        @Result(column="Balance", property="balance", jdbcType=JdbcType.DECIMAL),
        @Result(column="CoverDuty", property="coverDuty", jdbcType=JdbcType.VARCHAR),
        @Result(column="NoOfApprover", property="noOfApprover", jdbcType=JdbcType.SMALLINT),
        @Result(column="Approver1", property="approver1", jdbcType=JdbcType.VARCHAR),
        @Result(column="Date1", property="date1", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="Status1", property="status1", jdbcType=JdbcType.CHAR),
        @Result(column="Approver2", property="approver2", jdbcType=JdbcType.VARCHAR),
        @Result(column="Date2", property="date2", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="Status2", property="status2", jdbcType=JdbcType.CHAR),
        @Result(column="Approver3", property="approver3", jdbcType=JdbcType.VARCHAR),
        @Result(column="Date3", property="date3", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="Status3", property="status3", jdbcType=JdbcType.CHAR),
        @Result(column="SalesApprover", property="salesApprover", jdbcType=JdbcType.VARCHAR),
        @Result(column="Status4", property="status4", jdbcType=JdbcType.CHAR),
        @Result(column="Date4", property="date4", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="BUCFO", property="BUCFO", jdbcType=JdbcType.VARCHAR),
        @Result(column="Status5", property="status5", jdbcType=JdbcType.CHAR),
        @Result(column="Date5", property="date5", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="CEO", property="CEO", jdbcType=JdbcType.VARCHAR),
        @Result(column="Status6", property="status6", jdbcType=JdbcType.CHAR),
        @Result(column="Date6", property="date6", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="ProcessedBy", property="processedBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="ProcessDate", property="processDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="ProcessStatus", property="processStatus", jdbcType=JdbcType.CHAR),
        @Result(column="FormStatus", property="formStatus", jdbcType=JdbcType.CHAR),
        @Result(column="Appr_1st_Esc", property="appr_1st_Esc", jdbcType=JdbcType.INTEGER),
        @Result(column="Appr_n_Esc", property="appr_n_Esc", jdbcType=JdbcType.INTEGER),
        @Result(column="Proc_1st_Esc", property="proc_1st_Esc", jdbcType=JdbcType.INTEGER),
        @Result(column="Proc_n_Esc", property="proc_n_Esc", jdbcType=JdbcType.INTEGER),
        @Result(column="JoinEvent", property="joinEvent", jdbcType=JdbcType.BIT),
        @Result(column="HotelStar1", property="hotelStar1", jdbcType=JdbcType.DECIMAL),
        @Result(column="HotelStar2", property="hotelStar2", jdbcType=JdbcType.DECIMAL),
        @Result(column="HotelStar3", property="hotelStar3", jdbcType=JdbcType.DECIMAL),
        @Result(column="GroupApproval", property="groupApproval", jdbcType=JdbcType.BIT),
        @Result(column="GroupAppr", property="groupAppr", jdbcType=JdbcType.VARCHAR),
        @Result(column="GroupApprStatus", property="groupApprStatus", jdbcType=JdbcType.CHAR),
        @Result(column="GroupApprDate", property="groupApprDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="AddRemark", property="addRemark", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="OthrExpDesc", property="othrExpDesc", jdbcType=JdbcType.LONGVARBINARY),
        @Result(column="HoldReason", property="holdReason", jdbcType=JdbcType.LONGVARCHAR)
    })
    List<OverseaTravel> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("OverseaTravelResult")
    Optional<OverseaTravel> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, overseaTravel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, overseaTravel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    default int insert(OverseaTravel row) {
        return MyBatis3Utils.insert(this::insert, row, overseaTravel, c ->
            c.map(OTRefNo).toProperty("OTRefNo")
            .map(masterOT).toProperty("masterOT")
            .map(reqDate).toProperty("reqDate")
            .map(createdBy).toProperty("createdBy")
            .map(requester).toProperty("requester")
            .map(position).toProperty("position")
            .map(department).toProperty("department")
            .map(localCcy).toProperty("localCcy")
            .map(travelClass).toProperty("travelClass")
            .map(dateFrm1).toProperty("dateFrm1")
            .map(dateTo1).toProperty("dateTo1")
            .map(dest1).toProperty("dest1")
            .map(city1).toProperty("city1")
            .map(flight1).toProperty("flight1")
            .map(reason1).toProperty("reason1")
            .map(contact1).toProperty("contact1")
            .map(hotelCh1).toProperty("hotelCh1")
            .map(airFare1).toProperty("airFare1")
            .map(entertainment1).toProperty("entertainment1")
            .map(inlandExp1).toProperty("inlandExp1")
            .map(recreatExp1).toProperty("recreatExp1")
            .map(selfMealExp1).toProperty("selfMealExp1")
            .map(otherTrvlExp1).toProperty("otherTrvlExp1")
            .map(dateFrm2).toProperty("dateFrm2")
            .map(dateTo2).toProperty("dateTo2")
            .map(dest2).toProperty("dest2")
            .map(city2).toProperty("city2")
            .map(flight2).toProperty("flight2")
            .map(reason2).toProperty("reason2")
            .map(contact2).toProperty("contact2")
            .map(hotelCh2).toProperty("hotelCh2")
            .map(airFare2).toProperty("airFare2")
            .map(entertainment2).toProperty("entertainment2")
            .map(inlandExp2).toProperty("inlandExp2")
            .map(recreatExp2).toProperty("recreatExp2")
            .map(selfMealExp2).toProperty("selfMealExp2")
            .map(otherTrvlExp2).toProperty("otherTrvlExp2")
            .map(dateFrm3).toProperty("dateFrm3")
            .map(dateTo3).toProperty("dateTo3")
            .map(dest3).toProperty("dest3")
            .map(city3).toProperty("city3")
            .map(flight3).toProperty("flight3")
            .map(reason3).toProperty("reason3")
            .map(contact3).toProperty("contact3")
            .map(hotelCh3).toProperty("hotelCh3")
            .map(airFare3).toProperty("airFare3")
            .map(entertainment3).toProperty("entertainment3")
            .map(inlandExp3).toProperty("inlandExp3")
            .map(recreatExp3).toProperty("recreatExp3")
            .map(selfMealExp3).toProperty("selfMealExp3")
            .map(otherTrvlExp3).toProperty("otherTrvlExp3")
            .map(balance).toProperty("balance")
            .map(coverDuty).toProperty("coverDuty")
            .map(noOfApprover).toProperty("noOfApprover")
            .map(approver1).toProperty("approver1")
            .map(date1).toProperty("date1")
            .map(status1).toProperty("status1")
            .map(approver2).toProperty("approver2")
            .map(date2).toProperty("date2")
            .map(status2).toProperty("status2")
            .map(approver3).toProperty("approver3")
            .map(date3).toProperty("date3")
            .map(status3).toProperty("status3")
            .map(salesApprover).toProperty("salesApprover")
            .map(status4).toProperty("status4")
            .map(date4).toProperty("date4")
            .map(BUCFO).toProperty("BUCFO")
            .map(status5).toProperty("status5")
            .map(date5).toProperty("date5")
            .map(CEO).toProperty("CEO")
            .map(status6).toProperty("status6")
            .map(date6).toProperty("date6")
            .map(processedBy).toProperty("processedBy")
            .map(processDate).toProperty("processDate")
            .map(processStatus).toProperty("processStatus")
            .map(formStatus).toProperty("formStatus")
            .map(appr_1st_Esc).toProperty("appr_1st_Esc")
            .map(appr_n_Esc).toProperty("appr_n_Esc")
            .map(proc_1st_Esc).toProperty("proc_1st_Esc")
            .map(proc_n_Esc).toProperty("proc_n_Esc")
            .map(joinEvent).toProperty("joinEvent")
            .map(hotelStar1).toProperty("hotelStar1")
            .map(hotelStar2).toProperty("hotelStar2")
            .map(hotelStar3).toProperty("hotelStar3")
            .map(groupApproval).toProperty("groupApproval")
            .map(groupAppr).toProperty("groupAppr")
            .map(groupApprStatus).toProperty("groupApprStatus")
            .map(groupApprDate).toProperty("groupApprDate")
            .map(addRemark).toProperty("addRemark")
            .map(othrExpDesc).toProperty("othrExpDesc")
            .map(holdReason).toProperty("holdReason")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    default int insertSelective(OverseaTravel row) {
        return MyBatis3Utils.insert(this::insert, row, overseaTravel, c ->
            c.map(OTRefNo).toPropertyWhenPresent("OTRefNo", row::getOTRefNo)
            .map(masterOT).toPropertyWhenPresent("masterOT", row::getMasterOT)
            .map(reqDate).toPropertyWhenPresent("reqDate", row::getReqDate)
            .map(createdBy).toPropertyWhenPresent("createdBy", row::getCreatedBy)
            .map(requester).toPropertyWhenPresent("requester", row::getRequester)
            .map(position).toPropertyWhenPresent("position", row::getPosition)
            .map(department).toPropertyWhenPresent("department", row::getDepartment)
            .map(localCcy).toPropertyWhenPresent("localCcy", row::getLocalCcy)
            .map(travelClass).toPropertyWhenPresent("travelClass", row::getTravelClass)
            .map(dateFrm1).toPropertyWhenPresent("dateFrm1", row::getDateFrm1)
            .map(dateTo1).toPropertyWhenPresent("dateTo1", row::getDateTo1)
            .map(dest1).toPropertyWhenPresent("dest1", row::getDest1)
            .map(city1).toPropertyWhenPresent("city1", row::getCity1)
            .map(flight1).toPropertyWhenPresent("flight1", row::getFlight1)
            .map(reason1).toPropertyWhenPresent("reason1", row::getReason1)
            .map(contact1).toPropertyWhenPresent("contact1", row::getContact1)
            .map(hotelCh1).toPropertyWhenPresent("hotelCh1", row::getHotelCh1)
            .map(airFare1).toPropertyWhenPresent("airFare1", row::getAirFare1)
            .map(entertainment1).toPropertyWhenPresent("entertainment1", row::getEntertainment1)
            .map(inlandExp1).toPropertyWhenPresent("inlandExp1", row::getInlandExp1)
            .map(recreatExp1).toPropertyWhenPresent("recreatExp1", row::getRecreatExp1)
            .map(selfMealExp1).toPropertyWhenPresent("selfMealExp1", row::getSelfMealExp1)
            .map(otherTrvlExp1).toPropertyWhenPresent("otherTrvlExp1", row::getOtherTrvlExp1)
            .map(dateFrm2).toPropertyWhenPresent("dateFrm2", row::getDateFrm2)
            .map(dateTo2).toPropertyWhenPresent("dateTo2", row::getDateTo2)
            .map(dest2).toPropertyWhenPresent("dest2", row::getDest2)
            .map(city2).toPropertyWhenPresent("city2", row::getCity2)
            .map(flight2).toPropertyWhenPresent("flight2", row::getFlight2)
            .map(reason2).toPropertyWhenPresent("reason2", row::getReason2)
            .map(contact2).toPropertyWhenPresent("contact2", row::getContact2)
            .map(hotelCh2).toPropertyWhenPresent("hotelCh2", row::getHotelCh2)
            .map(airFare2).toPropertyWhenPresent("airFare2", row::getAirFare2)
            .map(entertainment2).toPropertyWhenPresent("entertainment2", row::getEntertainment2)
            .map(inlandExp2).toPropertyWhenPresent("inlandExp2", row::getInlandExp2)
            .map(recreatExp2).toPropertyWhenPresent("recreatExp2", row::getRecreatExp2)
            .map(selfMealExp2).toPropertyWhenPresent("selfMealExp2", row::getSelfMealExp2)
            .map(otherTrvlExp2).toPropertyWhenPresent("otherTrvlExp2", row::getOtherTrvlExp2)
            .map(dateFrm3).toPropertyWhenPresent("dateFrm3", row::getDateFrm3)
            .map(dateTo3).toPropertyWhenPresent("dateTo3", row::getDateTo3)
            .map(dest3).toPropertyWhenPresent("dest3", row::getDest3)
            .map(city3).toPropertyWhenPresent("city3", row::getCity3)
            .map(flight3).toPropertyWhenPresent("flight3", row::getFlight3)
            .map(reason3).toPropertyWhenPresent("reason3", row::getReason3)
            .map(contact3).toPropertyWhenPresent("contact3", row::getContact3)
            .map(hotelCh3).toPropertyWhenPresent("hotelCh3", row::getHotelCh3)
            .map(airFare3).toPropertyWhenPresent("airFare3", row::getAirFare3)
            .map(entertainment3).toPropertyWhenPresent("entertainment3", row::getEntertainment3)
            .map(inlandExp3).toPropertyWhenPresent("inlandExp3", row::getInlandExp3)
            .map(recreatExp3).toPropertyWhenPresent("recreatExp3", row::getRecreatExp3)
            .map(selfMealExp3).toPropertyWhenPresent("selfMealExp3", row::getSelfMealExp3)
            .map(otherTrvlExp3).toPropertyWhenPresent("otherTrvlExp3", row::getOtherTrvlExp3)
            .map(balance).toPropertyWhenPresent("balance", row::getBalance)
            .map(coverDuty).toPropertyWhenPresent("coverDuty", row::getCoverDuty)
            .map(noOfApprover).toPropertyWhenPresent("noOfApprover", row::getNoOfApprover)
            .map(approver1).toPropertyWhenPresent("approver1", row::getApprover1)
            .map(date1).toPropertyWhenPresent("date1", row::getDate1)
            .map(status1).toPropertyWhenPresent("status1", row::getStatus1)
            .map(approver2).toPropertyWhenPresent("approver2", row::getApprover2)
            .map(date2).toPropertyWhenPresent("date2", row::getDate2)
            .map(status2).toPropertyWhenPresent("status2", row::getStatus2)
            .map(approver3).toPropertyWhenPresent("approver3", row::getApprover3)
            .map(date3).toPropertyWhenPresent("date3", row::getDate3)
            .map(status3).toPropertyWhenPresent("status3", row::getStatus3)
            .map(salesApprover).toPropertyWhenPresent("salesApprover", row::getSalesApprover)
            .map(status4).toPropertyWhenPresent("status4", row::getStatus4)
            .map(date4).toPropertyWhenPresent("date4", row::getDate4)
            .map(BUCFO).toPropertyWhenPresent("BUCFO", row::getBUCFO)
            .map(status5).toPropertyWhenPresent("status5", row::getStatus5)
            .map(date5).toPropertyWhenPresent("date5", row::getDate5)
            .map(CEO).toPropertyWhenPresent("CEO", row::getCEO)
            .map(status6).toPropertyWhenPresent("status6", row::getStatus6)
            .map(date6).toPropertyWhenPresent("date6", row::getDate6)
            .map(processedBy).toPropertyWhenPresent("processedBy", row::getProcessedBy)
            .map(processDate).toPropertyWhenPresent("processDate", row::getProcessDate)
            .map(processStatus).toPropertyWhenPresent("processStatus", row::getProcessStatus)
            .map(formStatus).toPropertyWhenPresent("formStatus", row::getFormStatus)
            .map(appr_1st_Esc).toPropertyWhenPresent("appr_1st_Esc", row::getAppr_1st_Esc)
            .map(appr_n_Esc).toPropertyWhenPresent("appr_n_Esc", row::getAppr_n_Esc)
            .map(proc_1st_Esc).toPropertyWhenPresent("proc_1st_Esc", row::getProc_1st_Esc)
            .map(proc_n_Esc).toPropertyWhenPresent("proc_n_Esc", row::getProc_n_Esc)
            .map(joinEvent).toPropertyWhenPresent("joinEvent", row::getJoinEvent)
            .map(hotelStar1).toPropertyWhenPresent("hotelStar1", row::getHotelStar1)
            .map(hotelStar2).toPropertyWhenPresent("hotelStar2", row::getHotelStar2)
            .map(hotelStar3).toPropertyWhenPresent("hotelStar3", row::getHotelStar3)
            .map(groupApproval).toPropertyWhenPresent("groupApproval", row::getGroupApproval)
            .map(groupAppr).toPropertyWhenPresent("groupAppr", row::getGroupAppr)
            .map(groupApprStatus).toPropertyWhenPresent("groupApprStatus", row::getGroupApprStatus)
            .map(groupApprDate).toPropertyWhenPresent("groupApprDate", row::getGroupApprDate)
            .map(addRemark).toPropertyWhenPresent("addRemark", row::getAddRemark)
            .map(othrExpDesc).toPropertyWhenPresent("othrExpDesc", row::getOthrExpDesc)
            .map(holdReason).toPropertyWhenPresent("holdReason", row::getHoldReason)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    default Optional<OverseaTravel> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, overseaTravel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.758+08:00", comments="Source Table: tblOvTrvl")
    default List<OverseaTravel> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, overseaTravel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source Table: tblOvTrvl")
    default List<OverseaTravel> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, overseaTravel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source Table: tblOvTrvl")
    default Optional<OverseaTravel> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source Table: tblOvTrvl")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, overseaTravel, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source Table: tblOvTrvl")
    static UpdateDSL<UpdateModel> updateAllColumns(OverseaTravel row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(OTRefNo).equalTo(row::getOTRefNo)
                .set(masterOT).equalTo(row::getMasterOT)
                .set(reqDate).equalTo(row::getReqDate)
                .set(createdBy).equalTo(row::getCreatedBy)
                .set(requester).equalTo(row::getRequester)
                .set(position).equalTo(row::getPosition)
                .set(department).equalTo(row::getDepartment)
                .set(localCcy).equalTo(row::getLocalCcy)
                .set(travelClass).equalTo(row::getTravelClass)
                .set(dateFrm1).equalTo(row::getDateFrm1)
                .set(dateTo1).equalTo(row::getDateTo1)
                .set(dest1).equalTo(row::getDest1)
                .set(city1).equalTo(row::getCity1)
                .set(flight1).equalTo(row::getFlight1)
                .set(reason1).equalTo(row::getReason1)
                .set(contact1).equalTo(row::getContact1)
                .set(hotelCh1).equalTo(row::getHotelCh1)
                .set(airFare1).equalTo(row::getAirFare1)
                .set(entertainment1).equalTo(row::getEntertainment1)
                .set(inlandExp1).equalTo(row::getInlandExp1)
                .set(recreatExp1).equalTo(row::getRecreatExp1)
                .set(selfMealExp1).equalTo(row::getSelfMealExp1)
                .set(otherTrvlExp1).equalTo(row::getOtherTrvlExp1)
                .set(dateFrm2).equalTo(row::getDateFrm2)
                .set(dateTo2).equalTo(row::getDateTo2)
                .set(dest2).equalTo(row::getDest2)
                .set(city2).equalTo(row::getCity2)
                .set(flight2).equalTo(row::getFlight2)
                .set(reason2).equalTo(row::getReason2)
                .set(contact2).equalTo(row::getContact2)
                .set(hotelCh2).equalTo(row::getHotelCh2)
                .set(airFare2).equalTo(row::getAirFare2)
                .set(entertainment2).equalTo(row::getEntertainment2)
                .set(inlandExp2).equalTo(row::getInlandExp2)
                .set(recreatExp2).equalTo(row::getRecreatExp2)
                .set(selfMealExp2).equalTo(row::getSelfMealExp2)
                .set(otherTrvlExp2).equalTo(row::getOtherTrvlExp2)
                .set(dateFrm3).equalTo(row::getDateFrm3)
                .set(dateTo3).equalTo(row::getDateTo3)
                .set(dest3).equalTo(row::getDest3)
                .set(city3).equalTo(row::getCity3)
                .set(flight3).equalTo(row::getFlight3)
                .set(reason3).equalTo(row::getReason3)
                .set(contact3).equalTo(row::getContact3)
                .set(hotelCh3).equalTo(row::getHotelCh3)
                .set(airFare3).equalTo(row::getAirFare3)
                .set(entertainment3).equalTo(row::getEntertainment3)
                .set(inlandExp3).equalTo(row::getInlandExp3)
                .set(recreatExp3).equalTo(row::getRecreatExp3)
                .set(selfMealExp3).equalTo(row::getSelfMealExp3)
                .set(otherTrvlExp3).equalTo(row::getOtherTrvlExp3)
                .set(balance).equalTo(row::getBalance)
                .set(coverDuty).equalTo(row::getCoverDuty)
                .set(noOfApprover).equalTo(row::getNoOfApprover)
                .set(approver1).equalTo(row::getApprover1)
                .set(date1).equalTo(row::getDate1)
                .set(status1).equalTo(row::getStatus1)
                .set(approver2).equalTo(row::getApprover2)
                .set(date2).equalTo(row::getDate2)
                .set(status2).equalTo(row::getStatus2)
                .set(approver3).equalTo(row::getApprover3)
                .set(date3).equalTo(row::getDate3)
                .set(status3).equalTo(row::getStatus3)
                .set(salesApprover).equalTo(row::getSalesApprover)
                .set(status4).equalTo(row::getStatus4)
                .set(date4).equalTo(row::getDate4)
                .set(BUCFO).equalTo(row::getBUCFO)
                .set(status5).equalTo(row::getStatus5)
                .set(date5).equalTo(row::getDate5)
                .set(CEO).equalTo(row::getCEO)
                .set(status6).equalTo(row::getStatus6)
                .set(date6).equalTo(row::getDate6)
                .set(processedBy).equalTo(row::getProcessedBy)
                .set(processDate).equalTo(row::getProcessDate)
                .set(processStatus).equalTo(row::getProcessStatus)
                .set(formStatus).equalTo(row::getFormStatus)
                .set(appr_1st_Esc).equalTo(row::getAppr_1st_Esc)
                .set(appr_n_Esc).equalTo(row::getAppr_n_Esc)
                .set(proc_1st_Esc).equalTo(row::getProc_1st_Esc)
                .set(proc_n_Esc).equalTo(row::getProc_n_Esc)
                .set(joinEvent).equalTo(row::getJoinEvent)
                .set(hotelStar1).equalTo(row::getHotelStar1)
                .set(hotelStar2).equalTo(row::getHotelStar2)
                .set(hotelStar3).equalTo(row::getHotelStar3)
                .set(groupApproval).equalTo(row::getGroupApproval)
                .set(groupAppr).equalTo(row::getGroupAppr)
                .set(groupApprStatus).equalTo(row::getGroupApprStatus)
                .set(groupApprDate).equalTo(row::getGroupApprDate)
                .set(addRemark).equalTo(row::getAddRemark)
                .set(othrExpDesc).equalTo(row::getOthrExpDesc)
                .set(holdReason).equalTo(row::getHoldReason);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source Table: tblOvTrvl")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(OverseaTravel row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(OTRefNo).equalToWhenPresent(row::getOTRefNo)
                .set(masterOT).equalToWhenPresent(row::getMasterOT)
                .set(reqDate).equalToWhenPresent(row::getReqDate)
                .set(createdBy).equalToWhenPresent(row::getCreatedBy)
                .set(requester).equalToWhenPresent(row::getRequester)
                .set(position).equalToWhenPresent(row::getPosition)
                .set(department).equalToWhenPresent(row::getDepartment)
                .set(localCcy).equalToWhenPresent(row::getLocalCcy)
                .set(travelClass).equalToWhenPresent(row::getTravelClass)
                .set(dateFrm1).equalToWhenPresent(row::getDateFrm1)
                .set(dateTo1).equalToWhenPresent(row::getDateTo1)
                .set(dest1).equalToWhenPresent(row::getDest1)
                .set(city1).equalToWhenPresent(row::getCity1)
                .set(flight1).equalToWhenPresent(row::getFlight1)
                .set(reason1).equalToWhenPresent(row::getReason1)
                .set(contact1).equalToWhenPresent(row::getContact1)
                .set(hotelCh1).equalToWhenPresent(row::getHotelCh1)
                .set(airFare1).equalToWhenPresent(row::getAirFare1)
                .set(entertainment1).equalToWhenPresent(row::getEntertainment1)
                .set(inlandExp1).equalToWhenPresent(row::getInlandExp1)
                .set(recreatExp1).equalToWhenPresent(row::getRecreatExp1)
                .set(selfMealExp1).equalToWhenPresent(row::getSelfMealExp1)
                .set(otherTrvlExp1).equalToWhenPresent(row::getOtherTrvlExp1)
                .set(dateFrm2).equalToWhenPresent(row::getDateFrm2)
                .set(dateTo2).equalToWhenPresent(row::getDateTo2)
                .set(dest2).equalToWhenPresent(row::getDest2)
                .set(city2).equalToWhenPresent(row::getCity2)
                .set(flight2).equalToWhenPresent(row::getFlight2)
                .set(reason2).equalToWhenPresent(row::getReason2)
                .set(contact2).equalToWhenPresent(row::getContact2)
                .set(hotelCh2).equalToWhenPresent(row::getHotelCh2)
                .set(airFare2).equalToWhenPresent(row::getAirFare2)
                .set(entertainment2).equalToWhenPresent(row::getEntertainment2)
                .set(inlandExp2).equalToWhenPresent(row::getInlandExp2)
                .set(recreatExp2).equalToWhenPresent(row::getRecreatExp2)
                .set(selfMealExp2).equalToWhenPresent(row::getSelfMealExp2)
                .set(otherTrvlExp2).equalToWhenPresent(row::getOtherTrvlExp2)
                .set(dateFrm3).equalToWhenPresent(row::getDateFrm3)
                .set(dateTo3).equalToWhenPresent(row::getDateTo3)
                .set(dest3).equalToWhenPresent(row::getDest3)
                .set(city3).equalToWhenPresent(row::getCity3)
                .set(flight3).equalToWhenPresent(row::getFlight3)
                .set(reason3).equalToWhenPresent(row::getReason3)
                .set(contact3).equalToWhenPresent(row::getContact3)
                .set(hotelCh3).equalToWhenPresent(row::getHotelCh3)
                .set(airFare3).equalToWhenPresent(row::getAirFare3)
                .set(entertainment3).equalToWhenPresent(row::getEntertainment3)
                .set(inlandExp3).equalToWhenPresent(row::getInlandExp3)
                .set(recreatExp3).equalToWhenPresent(row::getRecreatExp3)
                .set(selfMealExp3).equalToWhenPresent(row::getSelfMealExp3)
                .set(otherTrvlExp3).equalToWhenPresent(row::getOtherTrvlExp3)
                .set(balance).equalToWhenPresent(row::getBalance)
                .set(coverDuty).equalToWhenPresent(row::getCoverDuty)
                .set(noOfApprover).equalToWhenPresent(row::getNoOfApprover)
                .set(approver1).equalToWhenPresent(row::getApprover1)
                .set(date1).equalToWhenPresent(row::getDate1)
                .set(status1).equalToWhenPresent(row::getStatus1)
                .set(approver2).equalToWhenPresent(row::getApprover2)
                .set(date2).equalToWhenPresent(row::getDate2)
                .set(status2).equalToWhenPresent(row::getStatus2)
                .set(approver3).equalToWhenPresent(row::getApprover3)
                .set(date3).equalToWhenPresent(row::getDate3)
                .set(status3).equalToWhenPresent(row::getStatus3)
                .set(salesApprover).equalToWhenPresent(row::getSalesApprover)
                .set(status4).equalToWhenPresent(row::getStatus4)
                .set(date4).equalToWhenPresent(row::getDate4)
                .set(BUCFO).equalToWhenPresent(row::getBUCFO)
                .set(status5).equalToWhenPresent(row::getStatus5)
                .set(date5).equalToWhenPresent(row::getDate5)
                .set(CEO).equalToWhenPresent(row::getCEO)
                .set(status6).equalToWhenPresent(row::getStatus6)
                .set(date6).equalToWhenPresent(row::getDate6)
                .set(processedBy).equalToWhenPresent(row::getProcessedBy)
                .set(processDate).equalToWhenPresent(row::getProcessDate)
                .set(processStatus).equalToWhenPresent(row::getProcessStatus)
                .set(formStatus).equalToWhenPresent(row::getFormStatus)
                .set(appr_1st_Esc).equalToWhenPresent(row::getAppr_1st_Esc)
                .set(appr_n_Esc).equalToWhenPresent(row::getAppr_n_Esc)
                .set(proc_1st_Esc).equalToWhenPresent(row::getProc_1st_Esc)
                .set(proc_n_Esc).equalToWhenPresent(row::getProc_n_Esc)
                .set(joinEvent).equalToWhenPresent(row::getJoinEvent)
                .set(hotelStar1).equalToWhenPresent(row::getHotelStar1)
                .set(hotelStar2).equalToWhenPresent(row::getHotelStar2)
                .set(hotelStar3).equalToWhenPresent(row::getHotelStar3)
                .set(groupApproval).equalToWhenPresent(row::getGroupApproval)
                .set(groupAppr).equalToWhenPresent(row::getGroupAppr)
                .set(groupApprStatus).equalToWhenPresent(row::getGroupApprStatus)
                .set(groupApprDate).equalToWhenPresent(row::getGroupApprDate)
                .set(addRemark).equalToWhenPresent(row::getAddRemark)
                .set(othrExpDesc).equalToWhenPresent(row::getOthrExpDesc)
                .set(holdReason).equalToWhenPresent(row::getHoldReason);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source Table: tblOvTrvl")
    default int updateByPrimaryKey(OverseaTravel row) {
        return update(c ->
            c.set(OTRefNo).equalTo(row::getOTRefNo)
            .set(masterOT).equalTo(row::getMasterOT)
            .set(reqDate).equalTo(row::getReqDate)
            .set(createdBy).equalTo(row::getCreatedBy)
            .set(requester).equalTo(row::getRequester)
            .set(position).equalTo(row::getPosition)
            .set(department).equalTo(row::getDepartment)
            .set(localCcy).equalTo(row::getLocalCcy)
            .set(travelClass).equalTo(row::getTravelClass)
            .set(dateFrm1).equalTo(row::getDateFrm1)
            .set(dateTo1).equalTo(row::getDateTo1)
            .set(dest1).equalTo(row::getDest1)
            .set(city1).equalTo(row::getCity1)
            .set(flight1).equalTo(row::getFlight1)
            .set(reason1).equalTo(row::getReason1)
            .set(contact1).equalTo(row::getContact1)
            .set(hotelCh1).equalTo(row::getHotelCh1)
            .set(airFare1).equalTo(row::getAirFare1)
            .set(entertainment1).equalTo(row::getEntertainment1)
            .set(inlandExp1).equalTo(row::getInlandExp1)
            .set(recreatExp1).equalTo(row::getRecreatExp1)
            .set(selfMealExp1).equalTo(row::getSelfMealExp1)
            .set(otherTrvlExp1).equalTo(row::getOtherTrvlExp1)
            .set(dateFrm2).equalTo(row::getDateFrm2)
            .set(dateTo2).equalTo(row::getDateTo2)
            .set(dest2).equalTo(row::getDest2)
            .set(city2).equalTo(row::getCity2)
            .set(flight2).equalTo(row::getFlight2)
            .set(reason2).equalTo(row::getReason2)
            .set(contact2).equalTo(row::getContact2)
            .set(hotelCh2).equalTo(row::getHotelCh2)
            .set(airFare2).equalTo(row::getAirFare2)
            .set(entertainment2).equalTo(row::getEntertainment2)
            .set(inlandExp2).equalTo(row::getInlandExp2)
            .set(recreatExp2).equalTo(row::getRecreatExp2)
            .set(selfMealExp2).equalTo(row::getSelfMealExp2)
            .set(otherTrvlExp2).equalTo(row::getOtherTrvlExp2)
            .set(dateFrm3).equalTo(row::getDateFrm3)
            .set(dateTo3).equalTo(row::getDateTo3)
            .set(dest3).equalTo(row::getDest3)
            .set(city3).equalTo(row::getCity3)
            .set(flight3).equalTo(row::getFlight3)
            .set(reason3).equalTo(row::getReason3)
            .set(contact3).equalTo(row::getContact3)
            .set(hotelCh3).equalTo(row::getHotelCh3)
            .set(airFare3).equalTo(row::getAirFare3)
            .set(entertainment3).equalTo(row::getEntertainment3)
            .set(inlandExp3).equalTo(row::getInlandExp3)
            .set(recreatExp3).equalTo(row::getRecreatExp3)
            .set(selfMealExp3).equalTo(row::getSelfMealExp3)
            .set(otherTrvlExp3).equalTo(row::getOtherTrvlExp3)
            .set(balance).equalTo(row::getBalance)
            .set(coverDuty).equalTo(row::getCoverDuty)
            .set(noOfApprover).equalTo(row::getNoOfApprover)
            .set(approver1).equalTo(row::getApprover1)
            .set(date1).equalTo(row::getDate1)
            .set(status1).equalTo(row::getStatus1)
            .set(approver2).equalTo(row::getApprover2)
            .set(date2).equalTo(row::getDate2)
            .set(status2).equalTo(row::getStatus2)
            .set(approver3).equalTo(row::getApprover3)
            .set(date3).equalTo(row::getDate3)
            .set(status3).equalTo(row::getStatus3)
            .set(salesApprover).equalTo(row::getSalesApprover)
            .set(status4).equalTo(row::getStatus4)
            .set(date4).equalTo(row::getDate4)
            .set(BUCFO).equalTo(row::getBUCFO)
            .set(status5).equalTo(row::getStatus5)
            .set(date5).equalTo(row::getDate5)
            .set(CEO).equalTo(row::getCEO)
            .set(status6).equalTo(row::getStatus6)
            .set(date6).equalTo(row::getDate6)
            .set(processedBy).equalTo(row::getProcessedBy)
            .set(processDate).equalTo(row::getProcessDate)
            .set(processStatus).equalTo(row::getProcessStatus)
            .set(formStatus).equalTo(row::getFormStatus)
            .set(appr_1st_Esc).equalTo(row::getAppr_1st_Esc)
            .set(appr_n_Esc).equalTo(row::getAppr_n_Esc)
            .set(proc_1st_Esc).equalTo(row::getProc_1st_Esc)
            .set(proc_n_Esc).equalTo(row::getProc_n_Esc)
            .set(joinEvent).equalTo(row::getJoinEvent)
            .set(hotelStar1).equalTo(row::getHotelStar1)
            .set(hotelStar2).equalTo(row::getHotelStar2)
            .set(hotelStar3).equalTo(row::getHotelStar3)
            .set(groupApproval).equalTo(row::getGroupApproval)
            .set(groupAppr).equalTo(row::getGroupAppr)
            .set(groupApprStatus).equalTo(row::getGroupApprStatus)
            .set(groupApprDate).equalTo(row::getGroupApprDate)
            .set(addRemark).equalTo(row::getAddRemark)
            .set(othrExpDesc).equalTo(row::getOthrExpDesc)
            .set(holdReason).equalTo(row::getHoldReason)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source Table: tblOvTrvl")
    default int updateByPrimaryKeySelective(OverseaTravel row) {
        return update(c ->
            c.set(OTRefNo).equalToWhenPresent(row::getOTRefNo)
            .set(masterOT).equalToWhenPresent(row::getMasterOT)
            .set(reqDate).equalToWhenPresent(row::getReqDate)
            .set(createdBy).equalToWhenPresent(row::getCreatedBy)
            .set(requester).equalToWhenPresent(row::getRequester)
            .set(position).equalToWhenPresent(row::getPosition)
            .set(department).equalToWhenPresent(row::getDepartment)
            .set(localCcy).equalToWhenPresent(row::getLocalCcy)
            .set(travelClass).equalToWhenPresent(row::getTravelClass)
            .set(dateFrm1).equalToWhenPresent(row::getDateFrm1)
            .set(dateTo1).equalToWhenPresent(row::getDateTo1)
            .set(dest1).equalToWhenPresent(row::getDest1)
            .set(city1).equalToWhenPresent(row::getCity1)
            .set(flight1).equalToWhenPresent(row::getFlight1)
            .set(reason1).equalToWhenPresent(row::getReason1)
            .set(contact1).equalToWhenPresent(row::getContact1)
            .set(hotelCh1).equalToWhenPresent(row::getHotelCh1)
            .set(airFare1).equalToWhenPresent(row::getAirFare1)
            .set(entertainment1).equalToWhenPresent(row::getEntertainment1)
            .set(inlandExp1).equalToWhenPresent(row::getInlandExp1)
            .set(recreatExp1).equalToWhenPresent(row::getRecreatExp1)
            .set(selfMealExp1).equalToWhenPresent(row::getSelfMealExp1)
            .set(otherTrvlExp1).equalToWhenPresent(row::getOtherTrvlExp1)
            .set(dateFrm2).equalToWhenPresent(row::getDateFrm2)
            .set(dateTo2).equalToWhenPresent(row::getDateTo2)
            .set(dest2).equalToWhenPresent(row::getDest2)
            .set(city2).equalToWhenPresent(row::getCity2)
            .set(flight2).equalToWhenPresent(row::getFlight2)
            .set(reason2).equalToWhenPresent(row::getReason2)
            .set(contact2).equalToWhenPresent(row::getContact2)
            .set(hotelCh2).equalToWhenPresent(row::getHotelCh2)
            .set(airFare2).equalToWhenPresent(row::getAirFare2)
            .set(entertainment2).equalToWhenPresent(row::getEntertainment2)
            .set(inlandExp2).equalToWhenPresent(row::getInlandExp2)
            .set(recreatExp2).equalToWhenPresent(row::getRecreatExp2)
            .set(selfMealExp2).equalToWhenPresent(row::getSelfMealExp2)
            .set(otherTrvlExp2).equalToWhenPresent(row::getOtherTrvlExp2)
            .set(dateFrm3).equalToWhenPresent(row::getDateFrm3)
            .set(dateTo3).equalToWhenPresent(row::getDateTo3)
            .set(dest3).equalToWhenPresent(row::getDest3)
            .set(city3).equalToWhenPresent(row::getCity3)
            .set(flight3).equalToWhenPresent(row::getFlight3)
            .set(reason3).equalToWhenPresent(row::getReason3)
            .set(contact3).equalToWhenPresent(row::getContact3)
            .set(hotelCh3).equalToWhenPresent(row::getHotelCh3)
            .set(airFare3).equalToWhenPresent(row::getAirFare3)
            .set(entertainment3).equalToWhenPresent(row::getEntertainment3)
            .set(inlandExp3).equalToWhenPresent(row::getInlandExp3)
            .set(recreatExp3).equalToWhenPresent(row::getRecreatExp3)
            .set(selfMealExp3).equalToWhenPresent(row::getSelfMealExp3)
            .set(otherTrvlExp3).equalToWhenPresent(row::getOtherTrvlExp3)
            .set(balance).equalToWhenPresent(row::getBalance)
            .set(coverDuty).equalToWhenPresent(row::getCoverDuty)
            .set(noOfApprover).equalToWhenPresent(row::getNoOfApprover)
            .set(approver1).equalToWhenPresent(row::getApprover1)
            .set(date1).equalToWhenPresent(row::getDate1)
            .set(status1).equalToWhenPresent(row::getStatus1)
            .set(approver2).equalToWhenPresent(row::getApprover2)
            .set(date2).equalToWhenPresent(row::getDate2)
            .set(status2).equalToWhenPresent(row::getStatus2)
            .set(approver3).equalToWhenPresent(row::getApprover3)
            .set(date3).equalToWhenPresent(row::getDate3)
            .set(status3).equalToWhenPresent(row::getStatus3)
            .set(salesApprover).equalToWhenPresent(row::getSalesApprover)
            .set(status4).equalToWhenPresent(row::getStatus4)
            .set(date4).equalToWhenPresent(row::getDate4)
            .set(BUCFO).equalToWhenPresent(row::getBUCFO)
            .set(status5).equalToWhenPresent(row::getStatus5)
            .set(date5).equalToWhenPresent(row::getDate5)
            .set(CEO).equalToWhenPresent(row::getCEO)
            .set(status6).equalToWhenPresent(row::getStatus6)
            .set(date6).equalToWhenPresent(row::getDate6)
            .set(processedBy).equalToWhenPresent(row::getProcessedBy)
            .set(processDate).equalToWhenPresent(row::getProcessDate)
            .set(processStatus).equalToWhenPresent(row::getProcessStatus)
            .set(formStatus).equalToWhenPresent(row::getFormStatus)
            .set(appr_1st_Esc).equalToWhenPresent(row::getAppr_1st_Esc)
            .set(appr_n_Esc).equalToWhenPresent(row::getAppr_n_Esc)
            .set(proc_1st_Esc).equalToWhenPresent(row::getProc_1st_Esc)
            .set(proc_n_Esc).equalToWhenPresent(row::getProc_n_Esc)
            .set(joinEvent).equalToWhenPresent(row::getJoinEvent)
            .set(hotelStar1).equalToWhenPresent(row::getHotelStar1)
            .set(hotelStar2).equalToWhenPresent(row::getHotelStar2)
            .set(hotelStar3).equalToWhenPresent(row::getHotelStar3)
            .set(groupApproval).equalToWhenPresent(row::getGroupApproval)
            .set(groupAppr).equalToWhenPresent(row::getGroupAppr)
            .set(groupApprStatus).equalToWhenPresent(row::getGroupApprStatus)
            .set(groupApprDate).equalToWhenPresent(row::getGroupApprDate)
            .set(addRemark).equalToWhenPresent(row::getAddRemark)
            .set(othrExpDesc).equalToWhenPresent(row::getOthrExpDesc)
            .set(holdReason).equalToWhenPresent(row::getHoldReason)
            .where(ID, isEqualTo(row::getID))
        );
    }
}