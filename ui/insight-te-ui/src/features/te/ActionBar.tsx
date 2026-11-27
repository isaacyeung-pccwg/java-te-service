import React, {memo} from "react";
import clsx from "clsx";
import {createMuiTheme, makeStyles, MuiThemeProvider, Theme} from "@material-ui/core/styles";
import {ButtonGroup} from "@material-ui/core";
import SaveIcon from "@material-ui/icons/Save";
import PrintIcon from "@material-ui/icons/Print";
import CheckIcon from "@material-ui/icons/Check";
import BlockIcon from "@material-ui/icons/Block";
import CloseIcon from "@material-ui/icons/Close";
import ThumbUpIcon from "@material-ui/icons/ThumbUp";
import ThumbDownIcon from "@material-ui/icons/ThumbDown";
import PauseIcon from "@material-ui/icons/Pause";
import BlueButton from "../../components/mui/BlueButton";
import {useSelector} from "react-redux";
import GreyButton from "../../components/mui/GreyButton";
import ModalDialog from "../../components/mui/ModalDialog";
import {RootState} from "../../app/rootReducer";
import {useForm} from "react-final-form";
import {useModal} from "react-modal-hook";
import {
  convertValidationErrosToApiError,
  GROUP_APPR_REMINDER,
  hasAccessOfPrerelease,
  openNewWindow,
  openPrintWindowByRefNo,
  prepareFormValuesForSubmit,
  useReduxDispatch,
  validateTravelAndEntertainmentVo
} from "../../app/constants";
import {
  approveTEPromise,
  cancelTEPromise,
  createTEPromise,
  denyTEPromise, fetchTEById,
  holdTEPromise,
  submitTEPromise,
  updateTEPromise
} from "./teSlice";
import {TravelAndEntertainmentVo} from "../../services/models";
import {useHistory} from "react-router";
import {AddCircleOutline} from "@material-ui/icons";
import {addNotification} from "../notification/notificationSlice";

const theme = createMuiTheme({
  overrides: {
    MuiButton: {
      root: {
        textTransform: "none",
      }
    },
  },
  typography: {
    button: {
      textTransform: "none"
    }
  }
});

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    position: "fixed",
    right: theme.spacing(1),
    top: theme.spacing(1),
    marginRight: theme.spacing(1),
    marginTop: theme.spacing(1),
    zIndex: 1100
  },
  fab: {
    margin: theme.spacing(1)
  },
  extendedIcon: {
    marginRight: theme.spacing(1)
  },
  leftIcon: {
    marginRight: theme.spacing(1)
  },
  iconSmall: {
    fontSize: 20
  }
}));

type ActionBarProps = {
  teId: number;
  masterTeId?: number;
  refNo: string;
  availableActions: string[];
  groupApproval?: boolean;
};

const ActionBar = (props: ActionBarProps) => {
  const classes = useStyles();
  const dispatch = useReduxDispatch();
  const form = useForm();
  const history = useHistory();
  const { teId, availableActions, groupApproval } = props;

  const { actioning, smts } = useSelector((state: RootState) => {
    return {
      actioning:
        props.teId === undefined || props.teId <= 0
          ? state.te.actioning[0]
          : state.te.actioning[props.teId],
      smts: state.te.config.smts    
    };
  });

  const currentUser = useSelector(
    (state: RootState) => {
      return state.te.currentUser;
    }
  );

  const groupApprReminder =
    groupApproval && hasAccessOfPrerelease(currentUser) ? GROUP_APPR_REMINDER : "";

  const [showSaveDialog, hideSaveDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Save Request"
        question="Are you sure you are going to save this request ?"
        onClose={answer => {
          hideSaveDialog();
          if (answer === 1) {
            if (form) {
              const promise = form.submit();
              if (promise !== undefined) {
                promise.then(errors => {
                  if (errors && Object.keys(errors).length > 0) {
                    dispatch(
                      addNotification({
                        message:
                          "There are form validation errors. Please make sure you have input all mandatory fields.",
                        variant: "error",
                        details: convertValidationErrosToApiError(errors)
                      })
                    );
                    return errors;
                  } else {
                    const te = prepareFormValuesForSubmit(form.getState().values) as TravelAndEntertainmentVo;
                    if (te.id === undefined || te.id <= 0) {
                      return dispatch(createTEPromise(te)).then(te => {
                        history.push(`/edit/${te.id}`);
                      });
                    } else {
                      return dispatch(updateTEPromise(props.teId, te)).then(te => {
                          history.push(`/edit/${te.id}`);
                      });
                    }
                  }
                });
              }
            }
          }
        }}
        onExited={onExited}
      />
    ),
    [form]
  );

  const [showSubmitDialog, hideSubmitDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Submit Request"
        question={`${groupApprReminder}Are you sure to submit?`}
        onClose={answer => {
          hideSubmitDialog();
          if (answer === 1) {
            if (form) {
                const te = prepareFormValuesForSubmit(form.getState().values) as TravelAndEntertainmentVo;
              form.submit();
              const errors = validateTravelAndEntertainmentVo(te, currentUser, smts);
              if (Object.keys(errors).length > 0) {
                return errors;
              }
              if (form.getState().valid) {
                if (te.id !== undefined && te.id > 0) {
                  return dispatch(submitTEPromise(te.id, te)).then(() => {
                    dispatch(fetchTEById(teId));
                  });
                }
              }
            }
          }
        }}
        onExited={onExited}
      />
    ),
    [groupApprReminder, form]
  );

  const [showCancelDialog, hideCancelDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Cancel Request"
        question="Are you sure you are going to cancel this request ?"
        onClose={answer => {
          hideCancelDialog();
          if (answer === 1) {
              if (teId) {
                  return dispatch(cancelTEPromise(teId)).then(() => {
                    dispatch(fetchTEById(teId));
                  });
              }
          }
        }}
        onExited={onExited}
      />
    ),
    [teId]
  );

  const [showApproveDialog, hideApproveDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Approve Request"
        question={`${groupApprReminder}Are you sure to approve?`}
        onClose={answer => {
          hideApproveDialog();
          if (answer === 1) {
            if (teId) {
              return dispatch(approveTEPromise(teId)).then(() => {
                dispatch(fetchTEById(teId));
              });
            }
          }
        }}
        onExited={onExited}
      />
    ),
    [groupApprReminder, teId]
  );

  const [showDenyDialog, hideDenyDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Deny Request"
        question="Are you sure you are going to deny this request ?"
        onClose={answer => {
          hideDenyDialog();
          if (answer === 1) {
            if (teId) {
              return dispatch(denyTEPromise(teId)).then(() => {
                dispatch(fetchTEById(teId));
              });
            }
          }
        }}
        onExited={onExited}
      />
    ),
    [teId]
  );

  const [showHoldDialog, hideHoldDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Hold Request"
        question="Are you sure you are going to hold this request ?"
        onClose={(answer, reason) => {
          hideHoldDialog();
          if (answer === 1) {
            if (teId) {
              return dispatch(holdTEPromise(teId, reason || "")).then(() => {
                dispatch(fetchTEById(teId));
              });
            }
          }
        }}
        onExited={onExited}
      />
    ),
    [teId]
  );

  const [showExitDialog, hideExitDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Exit Request"
        question="Are you sure you are going to exit this application ?"
        onClose={answer => {
          if (answer === 1) {
            window.close();
          }
          hideExitDialog();
        }}
        onExited={onExited}
      />
    ),
    []
  );

  const [showApproveByGroupDialog, hideApproveByGroupDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Approve Request By Group"
        question={`Are you sure to approve?`}
        onClose={answer => {
          hideApproveByGroupDialog();
          if (answer === 1) {
            if (teId) {
              return dispatch(approveTEPromise(teId)).then(() => {
                dispatch(fetchTEById(teId));
              });
            }
          }
        }}
        onExited={onExited}
      />
    ),
    [teId]
  );

  const [showDenyByGroupDialog, hideDenyByGroupDialog] = useModal(
    ({ in: open, onExited }) => (
      <ModalDialog
        open={open}
        title="Deny Request By Group"
        question="Are you sure you are going to deny this request ?"
        onClose={answer => {
          hideDenyByGroupDialog();
          if (answer === 1) {
            if (teId) {
              return dispatch(denyTEPromise(teId)).then(() => {
                dispatch(fetchTEById(teId));
              });
            }
          }
        }}
        onExited={onExited}
      />
    ),
    [teId]
  );

  return (
    <MuiThemeProvider theme={theme}>
      <div className={classes.root}>
        <ButtonGroup
          size="small"
          color="secondary"
          disabled={
            form.getState().submitting || form.getState().validating || actioning
          }
        >
          {availableActions.indexOf("save") >= 0 && (
            <BlueButton
              variant="contained"
              size="small"
              onClick={() => showSaveDialog()}
            >
              <SaveIcon className={clsx(classes.leftIcon, classes.iconSmall)} />
              Save
            </BlueButton>
          )}
          {availableActions.indexOf("print") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => openPrintWindowByRefNo(props.refNo, "_blank")}
            >
              <PrintIcon className={clsx(classes.leftIcon, classes.iconSmall)} />
              Print
            </GreyButton>
          )}
          {availableActions.indexOf("submit") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => showSubmitDialog()}
            >
              <CheckIcon className={clsx(classes.leftIcon, classes.iconSmall)} />
              Submit
            </GreyButton>
          )}
          {availableActions.indexOf("createSub") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() =>
                openNewWindow(`newsub/${props.teId || ""}`, "New T&E Request")
              }
            >
              <AddCircleOutline
                className={clsx(classes.leftIcon, classes.iconSmall)}
              />
              New Additional T&amp;E
            </GreyButton>
          )}
          {availableActions.indexOf("cancel") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => showCancelDialog()}
            >
              <BlockIcon className={clsx(classes.leftIcon, classes.iconSmall)} />
              Cancel
            </GreyButton>
          )}
          {availableActions.indexOf("approve") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => showApproveDialog()}
            >
              <ThumbUpIcon
                className={clsx(classes.leftIcon, classes.iconSmall)}
              />
              Approve
            </GreyButton>
          )}
          {availableActions.indexOf("deny") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => showDenyDialog()}
            >
              <ThumbDownIcon
                className={clsx(classes.leftIcon, classes.iconSmall)}
              />
              Deny
            </GreyButton>
          )}
          {availableActions.indexOf("hold") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => showHoldDialog()}
            >
              <PauseIcon className={clsx(classes.leftIcon, classes.iconSmall)} />
              Hold
            </GreyButton>
          )}
          {availableActions.indexOf("approveByGroup") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => showApproveByGroupDialog()}
            >
              <ThumbUpIcon
                className={clsx(classes.leftIcon, classes.iconSmall)}
              />
              Approved by Group
            </GreyButton>
          )}
          {availableActions.indexOf("denyByGroup") >= 0 && (
            <GreyButton
              disabled={props.teId === undefined || props.teId <= 0}
              variant="contained"
              size="small"
              onClick={() => showDenyByGroupDialog()}
            >
              <ThumbDownIcon
                className={clsx(classes.leftIcon, classes.iconSmall)}
              />
              Denied by Group
            </GreyButton>
          )}
          {availableActions.indexOf("exit") >= 0 && (
            <GreyButton
              variant="contained"
              size="small"
              onClick={() => {
                if (form && form.getState() && form.getState().dirty) {
                  showExitDialog();
                } else {
                  window.close();
                }
              }}
            >
              <CloseIcon className={clsx(classes.leftIcon, classes.iconSmall)} />
              Exit
            </GreyButton>
          )}
        </ButtonGroup>
      </div>
    </MuiThemeProvider>
  );
};
export default memo(ActionBar);
