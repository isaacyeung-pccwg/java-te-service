import React, {memo} from "react";
import TableCell from "@material-ui/core/TableCell";
import TableRow from "@material-ui/core/TableRow";

import {API_ENDPOINT, formatActionTime, formatDate, getDisplayName, LOG_DOC_TYPE_DESC,} from "../../../app/constants";
import {EventLogVo} from "../../../services/models";


interface ILogProps {
  log: EventLogVo;
  index: number;
}

const EventLog: React.FC<ILogProps> = props => {
  const { log, index } = props;

  return (
    <TableRow key={index}>
      <TableCell
        component="th"
        scope="row"
      >
        {index + 1}
      </TableCell >
      <TableCell
        align="left"
      >
        {formatActionTime(log.logDate)}
      </TableCell>
      <TableCell
        align="left"
      >
        {log.docType ? LOG_DOC_TYPE_DESC[log.docType] : "Others"}
      </TableCell>
      <TableCell
        align="left"
      >
        {log.description}
      </TableCell>
      <TableCell
        align="left"
      >
        <a target="_blank"
           href={`${API_ENDPOINT}/eventLog/attachment/${log.logId}`}>
          {log.originalFile}
        </a>
      </TableCell>
      <TableCell
        align="left"
        style={{ width: "15%" }}
      >
        {getDisplayName(log.logUserFirstName, log.logUserLastName, log.logUserNickname)}
      </TableCell>
    </TableRow>
  )

}

export default memo(EventLog);