import React, {memo} from "react";
import {createStyles, makeStyles, Theme} from "@material-ui/core/styles";
import {TooltipProps} from "@material-ui/core/Tooltip";
import {Tooltip} from "@material-ui/core";

const useStyles = makeStyles((theme: Theme) =>
  createStyles({
    root: {
      flexGrow: 1
    },
    tooltip: {
      backgroundColor: "white",
      color: "black",
      maxWidth: 220,
      fontSize: theme.typography.pxToRem(12),
      border: "1px solid #dadde9"
    }
  })
);

const HtmlTooltip = (props: TooltipProps) => {
  const classes = useStyles();
  const { children, ...rest } = props;

  return (
    <Tooltip {...rest} className={classes.tooltip}>
      {children}
    </Tooltip>
  );
};
export default memo(HtmlTooltip);
