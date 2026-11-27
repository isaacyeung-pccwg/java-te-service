import React, {CSSProperties, memo} from "react";
import {STATUS_COLORS} from "../../app/constants";
import {GenericCodeVo} from "../../services/models";
import {makeStyles, Theme} from "@material-ui/core";

const useStyles = (status?: GenericCodeVo) =>
  makeStyles((theme: Theme) => {
    const bgColor = status
      ? STATUS_COLORS[
          status && status.codeValue ? status.codeValue.toLowerCase() : ""
        ]
      : "#ffffff";
    const color = theme.palette.getContrastText(bgColor);
    return {
      root: {
        color: color,
        backgroundColor: bgColor,
        borderRadius: 4,
        padding: theme.spacing(1)
      }
    };
  });

interface IStatusBackgroundLabelProps {
  status?: GenericCodeVo;
  style?: CSSProperties;
}
const StatusBackgroundLabel = (props: IStatusBackgroundLabelProps) => {
  const classes = useStyles(props.status)();
  const { status, ...rest } = props;
  return (
    <h3 className={classes.root} {...rest}>
      {status && status.description ? status.description : ""}
    </h3>
  );
};
export default memo(StatusBackgroundLabel);
