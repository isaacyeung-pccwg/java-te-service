package com.pccwglobal.insight.te.jdbc.mapper;

import com.pccwglobal.insight.te.common.vo.EventLogVo;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EventLogVoMapper {

  @Select({
      "SELECT l.*, s.*",
      "FROM tblTEEventLog l",
      "LEFT JOIN tblStaffInfo s ON l.LogUser = s.LoginName",
      "WHERE l.ReferenceID = #{teId}"
  })
  @Results({
      @Result(property = "logId", column = "ID"),
      @Result(property = "teId", column = "ReferenceID"),
      @Result(property = "docType", column = "DocType"),
      @Result(property = "description", column = "Description"),
      @Result(property = "attachment", column = "Attachment"),
      @Result(property = "logDate", column = "LogDate"),
      @Result(property = "logUser", column = "LogUser"),
      @Result(property = "logUserFirstName", column = "StaffNameFirst"),
      @Result(property = "logUserLastName", column = "StaffNameLast"),
      @Result(property = "logUserNickname", column = "StaffNickname"),
      @Result(property = "hidden", column = "Hidden"),
      @Result(property = "originalFile", column = "OriginalFile"),
      @Result(property = "action", column = "Filter1"),
  })
  List<EventLogVo> fetchEventLogVoByTeId(Integer teId);

  @Select({
      "SELECT l.*, s.*",
      "FROM tblTEEventLog l",
      "LEFT JOIN tblStaffInfo s ON l.LogUser = s.LoginName",
      "WHERE l.ID = #{eventLogId}"
  })
  @Results({
      @Result(property = "logId", column = "ID"),
      @Result(property = "teId", column = "ReferenceID"),
      @Result(property = "docType", column = "DocType"),
      @Result(property = "description", column = "Description"),
      @Result(property = "attachment", column = "Attachment"),
      @Result(property = "logDate", column = "LogDate"),
      @Result(property = "logUser", column = "LogUser"),
      @Result(property = "logUserFirstName", column = "StaffNameFirst"),
      @Result(property = "logUserLastName", column = "StaffNameLast"),
      @Result(property = "logUserNickname", column = "StaffNickname"),
      @Result(property = "hidden", column = "Hidden"),
      @Result(property = "originalFile", column = "OriginalFile"),
      @Result(property = "action", column = "Filter1"),
  })
  EventLogVo fetchEventLogVoById(Integer eventLogId);
}
