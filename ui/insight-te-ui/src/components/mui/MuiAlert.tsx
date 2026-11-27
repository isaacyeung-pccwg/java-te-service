import React, {memo, ReactNode} from "react";
import clsx from "clsx";
import CheckCircleIcon from "@material-ui/icons/CheckCircle";
import ErrorIcon from "@material-ui/icons/Error";
import InfoIcon from "@material-ui/icons/Info";
import CloseIcon from "@material-ui/icons/Close";
import WarningIcon from "@material-ui/icons/Warning";
import {amber, blue, green} from "@material-ui/core/colors";
import IconButton from "@material-ui/core/IconButton";
import SnackbarContent from "@material-ui/core/SnackbarContent";
import {makeStyles, Theme} from "@material-ui/core/styles";

const variantIcon = {
  success: CheckCircleIcon,
  warning: WarningIcon,
  error: ErrorIcon,
  info: InfoIcon
};

const useStyles = makeStyles((theme: Theme) => ({
  success: {
    backgroundColor: green[600]
  },
  error: {
    backgroundColor: theme.palette.error.dark
  },
  info: {
    backgroundColor: blue[400]
  },
  warning: {
    backgroundColor: amber[700]
  },
  icon: {
    fontSize: 20
  },
  closeButton: {
    marginLeft: "auto"
  },
  iconVariant: {
    opacity: 0.9,
    marginRight: theme.spacing(1)
  },
  message: {
    display: "block",
    width: "100%"
  },
  title: {
    display: "flex",
    alignItems: "center"
  },
  content: {
    display: "block",
    width: "100%"
  }
}));

export interface Props {
  className?: string;
  message?: ReactNode;
  onClose?: () => void;
  variant: keyof typeof variantIcon;
}

export const MuiAlert = (props: Props) => {
  const classes = useStyles();
  const { className, message, onClose, variant, ...other } = props;
  const Icon = variantIcon[variant];

  return (
    <SnackbarContent
      className={clsx(classes[variant], className)}
      aria-describedby="client-snackbar"
      message={
        <div className={classes.message}>
          <div className={classes.title}>
            <Icon className={clsx(classes.icon, classes.iconVariant)} />
            <IconButton
              key="close"
              aria-label="close"
              color="inherit"
              onClick={onClose}
              className={classes.closeButton}
            >
              <CloseIcon className={classes.icon} />
            </IconButton>
          </div>
          <div className={classes.content}>{message}</div>
        </div>
      }
      {...other}
    />
  );
};

export default memo(MuiAlert);
