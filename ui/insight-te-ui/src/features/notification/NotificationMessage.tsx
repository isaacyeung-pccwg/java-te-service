import React, {ReactElement, useState} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {useSnackbar, VariantType} from "notistack";
import Collapse from "@material-ui/core/Collapse";
import Paper from "@material-ui/core/Paper";
import Typography from "@material-ui/core/Typography";
import Card from "@material-ui/core/Card";
import IconButton from "@material-ui/core/IconButton";
import CloseIcon from "@material-ui/icons/Close";
import ExpandMoreIcon from "@material-ui/icons/ExpandMore";
import clsx from "clsx";
import {ApiError} from "../../services/models/ApiError";
import {CardHeader} from "@material-ui/core";
import ErrorsList from "./ErrorsList";

const useStyles = makeStyles((theme: Theme) => ({
  card: {
    maxWidth: 400,
    minWidth: 344,
    width: 344
  },
  typography: {
    maxWidth: 344,
    fontWeight: "bold"
  },
  actionRoot: {
    padding: "8px 8px 8px 16px",
    backgroundColor: "#fddc6c"
  },
  variantSuccess: {
    padding: "8px 8px 8px 16px",
    backgroundColor: "#43a047" // green
  },
  variantError: {
    padding: "8px 8px 8px 16px",
    backgroundColor: "#d32f2f" // dark red
  },
  variantInfo: {
    padding: "8px 8px 8px 16px",
    backgroundColor: "#2979ff" // nice blue
  },
  variantWarning: {
    padding: "8px 8px 8px 16px",
    backgroundColor: "#ffa000" // amber
  },
  icons: {
    marginRight: theme.spacing(1)
  },
  expand: {
    padding: "8px 8px",
    transform: "rotate(0deg)",
    transition: theme.transitions.create("transform", {
      duration: theme.transitions.duration.shortest
    })
  },
  expandOpen: {
    transform: "rotate(180deg)"
  },
  collapse: {
    padding: 16
  },
  checkIcon: {
    fontSize: 20,
    color: "#b3b3b3",
    paddingRight: 4
  },
  button: {
    padding: 0,
    textTransform: "none"
  },
  cardHeader: {
    padding: theme.spacing()
  }
}));

type NotificationMessageProps = {
  id: number | string;
  variant: VariantType;
  message: string;
  details?: ApiError;
  node?: ReactElement;
  dismissible?: boolean;
};
const NotificationMessage = React.forwardRef(
  (props: NotificationMessageProps, ref) => {
    const classes = useStyles();
    const { node } = props;
    const dismissible = !!props.dismissible;

    const { closeSnackbar } = useSnackbar();
    const [expanded, setExpanded] = useState(false);

    let root = classes.actionRoot;
    switch (props.variant) {
      case "error":
        root = classes.variantError;
        break;
      case "info":
        root = classes.variantInfo;
        break;
      case "success":
        root = classes.variantSuccess;
        break;
      case "warning":
        root = classes.variantWarning;
        break;
      default:
    }
    const handleExpandClick = () => {
      setExpanded(!expanded);
    };

    const handleDismiss = () => {
      closeSnackbar(props.id);
    };

    const errors = (
      <ErrorsList errors={props.details ? props.details.errors : {}} />
    );

    return (
      <Card classes={{ root: root }} className={classes.card} ref={ref}>
        <CardHeader
          className={classes.cardHeader}
          action={
            <div className={classes.icons}>
              {((props.details && props.details.message) ||
                (props.node && dismissible)) && (
                <IconButton
                  aria-label="Show more"
                  className={clsx(classes.expand, {
                    [classes.expandOpen]: expanded
                  })}
                  onClick={handleExpandClick}
                >
                  <ExpandMoreIcon />
                </IconButton>
              )}
              {dismissible && (
                <IconButton className={classes.expand} onClick={handleDismiss}>
                  <CloseIcon />
                </IconButton>
              )}
            </div>
          }
          title={
            <Typography variant="subtitle2" className={classes.typography}>
              {props.message}
            </Typography>
          }
          subheader={
            props.details && props.details.timestamp
              ? props.details.timestamp
              : ""
          }
        />
        <Collapse in={expanded || !dismissible} timeout="auto" unmountOnExit>
          <Paper className={classes.collapse}>
            <Typography gutterBottom variant="subtitle1">
              {props.details ? props.details.message : ""}
            </Typography>
            {node || errors}
          </Paper>
        </Collapse>
      </Card>
    );
  }
);

export default NotificationMessage;
