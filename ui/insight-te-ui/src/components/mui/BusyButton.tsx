import {createStyles, makeStyles, Theme} from "@material-ui/core/styles";
import {Button} from "@material-ui/core";
import React, {memo} from "react";
import CircularProgress from "@material-ui/core/CircularProgress";
import {ButtonProps} from "@material-ui/core/Button";

const useStyles = makeStyles((theme: Theme) =>
  createStyles({
    root: {
      display: "flex",
      alignItems: "center"
    },
    wrapper: {
      margin: theme.spacing(1),
      position: "relative"
    },
    buttonProgress: {
      color: theme.palette.primary.main,
      position: "absolute",
      top: "50%",
      left: "50%",
      marginTop: -12,
      marginLeft: -12
    }
  })
);

type BusyButtonProps = {
  busy: boolean;
} & ButtonProps;

const BusyButton = (props: BusyButtonProps) => {
  const { busy, ...buttonProps } = props;
  const classes = useStyles();
  return (
    <div className={classes.root}>
      <div className={classes.wrapper}>
        <Button {...buttonProps} disabled={props.busy}>
          {props.children}
        </Button>
        {busy && (
          <CircularProgress size={24} className={classes.buttonProgress} />
        )}
      </div>
    </div>
  );
};
export default memo(BusyButton);
