import React, {memo} from "react";
import {createStyles, makeStyles, Theme} from "@material-ui/core/styles";
import {FormLabel, Grid, TextareaAutosize, TextField} from "@material-ui/core";
import {formatActionTime, isValidDateTime} from "../../../app/constants";
import {GenericCodeVo} from "../../../services/models";

const useStyles = makeStyles((theme: Theme) =>
    createStyles({
        root: {
            width: "100%"
        },
        inline: {
            display: "inline"
        },
        holdReason: {
            width: "100%"
        },
        holdReasonHeader: {
            fontSize: "80%"
        }
    })
);

type ApproverItemProps = {
    approverName?: string;
    actionTime?: string;
    approvalStatus?: GenericCodeVo;
    holdReason?: string;
    name?: string;
    index?: number;
};
const ApproverItem = (props: ApproverItemProps) => {
    const classes = useStyles();
    let holdReasonDesc = null;
    if (props.approvalStatus && props.approvalStatus.codeValue === 'H') {
        holdReasonDesc =
            <React.Fragment>
                <span className={classes.holdReasonHeader}>Hold Reason:<br /></span>
                <TextareaAutosize
                    className={classes.holdReason}
                    readOnly={true}
                    rows={4}
                    value={props.holdReason}
                />
            </React.Fragment>
    }

    const name = props.index === 0 ? props.name : ""

    return (
        <Grid container item xs={12}>
            <Grid item xs={3} style={{margin: "auto"}}>
                <FormLabel>{name}</FormLabel>
            </Grid>
            <Grid item xs={3} style={{margin: "auto"}}>
                <TextField
                    inputProps={{
                        readOnly: true
                    }}
                    margin="dense"
                    value={props.approverName}
                />
            </Grid>
            <Grid item xs={3} style={{margin: "auto"}}>
                {`${props.approvalStatus ? props.approvalStatus.description : "Pending"} ${
                    props.actionTime && isValidDateTime(props.actionTime)
                        ? ` on ${formatActionTime(props.actionTime)}`
                        : ""
                    }`}
            </Grid>
            <Grid item xs={3} style={{margin: "auto"}}>
                {holdReasonDesc}
            </Grid>
        </Grid>

    );
};

export default memo(ApproverItem);
