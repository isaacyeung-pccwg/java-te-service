import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {List, ListItem, ListItemText} from "@material-ui/core";
import {ApproverVo} from "../../../services";
import ApproverItem from "./ApproverItem";
import {getStaffInfoDisplayName} from "../../../app/constants";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    width: "100%"
  },
  inline: {
    display: "inline"
  }
}));

type ApproverListProps = {
  approvers: ApproverVo[];
  holdReason?: string;
  name?: string;
};
const ApproverList = (props: ApproverListProps) => {
  const classes = useStyles();

  return (
    <List className={classes.root}>
      {props.approvers.map((approver, idx) => (
        <ListItem
          alignItems="flex-start"
          disableGutters
          key={approver.loginName}
        >
          <ListItemText
            primary={
              <ApproverItem
                approverName={getStaffInfoDisplayName(approver)}
                approvalStatus={approver.approvalStatus}
                actionTime={approver.actionDateTime || ""}
                holdReason={props.holdReason}
                name={props.name}
                index={idx}
              />
            }
          />
        </ListItem>
      ))}
    </List>
  );
};

export default memo(ApproverList);
