package com.pccwglobal.insight.te.jdbc.mapper;

import org.apache.ibatis.annotations.Mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

@Mapper
public interface ApproveOverseaTravelMapper extends OverseaTravelMapper {
  default int updateByPrimaryKeySelective(OverseaTravel record) {
    return this.update(c -> c
        .set(noOfApprover).equalToWhenPresent(record::getNoOfApprover)
        .set(approver1).equalToWhenPresent(record::getApprover1)
        .set(date1).equalToWhenPresent(record::getDate1)
        .set(status1).equalToWhenPresent(record::getStatus1)
        .set(approver2).equalToWhenPresent(record::getApprover2)
        .set(date2).equalToWhenPresent(record::getDate2)
        .set(status2).equalToWhenPresent(record::getStatus2)
        .set(approver3).equalToWhenPresent(record::getApprover3)
        .set(date3).equalToWhenPresent(record::getDate3)
        .set(status3).equalToWhenPresent(record::getStatus3)
        .set(salesApprover).equalToWhenPresent(record::getSalesApprover)
        .set(status4).equalToWhenPresent(record::getStatus4)
        .set(date4).equalToWhenPresent(record::getDate4)
        .set(BUCFO).equalToWhenPresent(record::getBUCFO)
        .set(status5).equalToWhenPresent(record::getStatus5)
        .set(date5).equalToWhenPresent(record::getDate5)
        .set(CEO).equalToWhenPresent(record::getCEO)
        .set(status6).equalToWhenPresent(record::getStatus6)
        .set(date6).equalToWhenPresent(record::getDate6)
        .set(processedBy).equalToWhenPresent(record::getProcessedBy)
        .set(processDate).equalToWhenPresent(record::getProcessDate)
        .set(processStatus).equalToWhenPresent(record::getProcessStatus)
        .set(formStatus).equalToWhenPresent(record::getFormStatus)
        .set(appr_1st_Esc).equalToWhenPresent(record::getAppr_1st_Esc)
        .set(appr_n_Esc).equalToWhenPresent(record::getAppr_n_Esc)
        .set(proc_1st_Esc).equalToWhenPresent(record::getProc_1st_Esc)
        .set(proc_n_Esc).equalToWhenPresent(record::getProc_n_Esc)
        .set(groupApproval).equalToWhenPresent(record::getGroupApproval)
        .set(groupAppr).equalToWhenPresent(record::getGroupAppr)
        .set(groupApprStatus).equalToWhenPresent(record::getGroupApprStatus)
        .set(groupApprDate).equalToWhenPresent(record::getGroupApprDate)
        .set(holdReason).equalToWhenPresent(record::getHoldReason)
        .where(ID, isEqualTo(record::getID)));
  }
}
