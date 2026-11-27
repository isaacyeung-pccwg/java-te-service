import {makeStyles} from "@material-ui/core/styles";
import React, {memo} from "react";
import {Button, Chip, Dialog, DialogContent, Grid} from "@material-ui/core";
import {DialogTitle} from "../../components/mui/DialogTitle";

import {EventLogVo} from "../../services/models";
import BlueButton from "../../components/mui/BlueButton";
import {TextareaAutosize} from "@material-ui/core";
import {ErrorOutline} from "@material-ui/icons";
import {useReduxDispatch} from "../../app/constants";
import {isFileExtForbidden, isFileNameForbidden} from "../../app/fileType";
import {OverlayLoading} from "../../components/mui/OverlayLoading";
import {createEventPromise, fetchTEById} from "./teSlice";

interface ICreateEventLogProps {
  teId: number;
}

const useStyles = makeStyles((theme) => ({
  paper: {
    position: 'absolute',
    width: 1000,
    minHeight: 600,
    backgroundColor: theme.palette.background.paper,
    border: '1px solid #000',
    boxShadow: theme.shadows[5],
    padding: theme.spacing(2, 4, 3),
  },
  link: {
    color: "blue",
    cursor: "pointer",
    textDecoration: "none",
    "&:hover": {
      textDecoration: "underline",
      textDecorationColor: "blue",
    },
  },
  icon: {
    cursor: "pointer"
  },
  chip: {
    margin: theme.spacing(0.5),
  },
  error: {
    color: "red",
    padding: 20,
  },
}));

const CreateEventLog: React.FC<ICreateEventLogProps> = props => {
  const {teId} = props;
  const classes = useStyles();
  const dispatch = useReduxDispatch();
  const [open, setOpen] = React.useState(false);
  const [file, setFile] = React.useState<File | undefined>(undefined);
  const [eventLog, setEventLog] = React.useState({
    teId: teId,
  } as EventLogVo);

  const [error, setError] = React.useState<string | undefined>(undefined);
  const [attachmentError, setAttachmentError] = React.useState<string | undefined>(undefined);
  const [loading, setLoading] = React.useState<boolean>(false);

  const reset = () => {
    setError(undefined);
    setEventLog({
      teId: teId,
    } as EventLogVo);
  }

  const handleOpen = () => {
    setOpen(true);
  };

  const handleClose = () => {
    setOpen(false);
  };

  const validate = () => {
    if (file && attachmentError) {
      return false;
    } else if (!eventLog.description && !file) {
      setError("Please input comment/upload an attachment.")
      return false;
    }
    setError(undefined);
    return true;
  }

  let fileChip = null;

  if (file) {
    fileChip =
      <Chip
        label={file.name}
        onDelete={() => setFile(undefined)}
        className={classes.chip}
      />
  }

  return (
    <React.Fragment>
      <BlueButton onClick={handleOpen}>Add Event Log</BlueButton>
      <Dialog fullWidth={true} maxWidth={'lg'} onClose={handleClose} open={open}>
        <DialogTitle onClose={handleClose}>
          Create Event Log
        </DialogTitle>
        <DialogContent>
          {loading && (
            <div
              style={{
                position: "absolute",
                top: 0,
                left: 0,
                height: "100%",
                width: "100%",
                zIndex: 11,
              }}
            >
              <OverlayLoading />
            </div>
          )}
          <Grid container item spacing={2} alignItems="center">
            {error && <Grid xs={12} container
                            direction="row"
                            alignItems="center" className={classes.error}><ErrorOutline
              style={{marginRight: 10}}/>{error}</Grid>}
            <Grid item xs={4}>
              Comments:
            </Grid>
            <Grid item xs={8}>
              <TextareaAutosize
                rows={3}
                style={{
                  marginTop: 5,
                  borderRadius: 4,
                  width: 300,
                }}
                onChange={(
                  event: any
                ) => {
                  const val = event.currentTarget.value as string;
                  setEventLog({
                    ...eventLog,
                    description: val
                  })
                  setError(undefined);
                }}
                value={eventLog.description}
              />

            </Grid>
            <Grid item xs={4}>
              File Attachment:<br />
              (Max. file size 10MB)
            </Grid>
            <Grid item xs={8}>
              <Button
                variant="contained"
                component="label"
              >
                Upload File
                <input
                  type="file"
                  style={{display: "none"}}
                  onChange={(
                    event: React.FormEvent<HTMLInputElement>
                  ) => {
                    if (event && event.currentTarget) {
                      const fileList = event.currentTarget.files;
                      if (fileList && fileList.length) {
                        const file = fileList.item(0);
                        if (file) {
                          if (isFileNameForbidden(file.name)) {
                            setFile(undefined);
                            setAttachmentError(`File name "${file.name}" is not allowed (only a-z, A-Z, 0-9, -, _, . are allowed)`)
                          } else if (isFileExtForbidden(file.name)) {
                            setFile(undefined);
                            setAttachmentError("File type is not allowed")
                          } else if (file.size > 1024 * 1024 * 10) {
                            setFile(undefined);
                            setAttachmentError("Attachment file size cannot be over 10MB")
                          } else {
                            setFile(file);
                            setAttachmentError(undefined);
                            setError(undefined);
                          }
                        }
                      }
                    }
                  }}
                />
              </Button>
              {fileChip}
              {attachmentError && <Grid xs={12} container
                              direction="row"
                              alignItems="center" className={classes.error}><ErrorOutline
                style={{marginRight: 10}}/>{attachmentError}</Grid>}
            </Grid>

            <Grid item xs={4}>
              <BlueButton
                variant="contained"
                size="small"
                onClick={() => {
                  if (validate()) {
                    setLoading(true);
                    dispatch(createEventPromise(teId, eventLog.description, file)).then(() => {
                      reset();
                      setFile(undefined);
                      setLoading(false);
                      handleClose();
                      dispatch(fetchTEById(teId));
                    });
                  }
                }}>Save</BlueButton>
            </Grid>
          </Grid>
        </DialogContent>
      </Dialog>
    </React.Fragment>
  )
};

export default memo(CreateEventLog);