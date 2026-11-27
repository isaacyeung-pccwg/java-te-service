import React, {memo, useState} from "react";
import Button from "@material-ui/core/Button";
import Dialog, {DialogProps} from "@material-ui/core/Dialog";
import DialogActions from "@material-ui/core/DialogActions";
import DialogContent from "@material-ui/core/DialogContent";
import DialogContentText from "@material-ui/core/DialogContentText";
import DialogTitle from "@material-ui/core/DialogTitle";
import {Grid, TextField} from "@material-ui/core";
import {ErrorOutline} from "@material-ui/icons";
import {makeStyles} from "@material-ui/core/styles";

interface ModalDialogProps extends DialogProps {
  open: boolean;
  title: string;
  question: string;
  onClose: (answer: number, reason?: string) => void;
}

const useStyles = makeStyles((theme) => ({
  error: {
    color: "red",
    padding: 20,
  },
}));

const ModalDialog = (props: ModalDialogProps) => {
  const classes = useStyles();
  const { open, title, question, onClose, ...rest } = props;
  const [reason, setReason] = useState<string>("");
  const [error, setError] = useState<string | undefined>(undefined);
  const handleClose = (value: number) => {
    if (value && question.includes("hold") && !reason) {
      setError("Please input hold reason.")
    } else {
      onClose(value, reason);
    }
  };

  return (
    <Dialog
      {...rest}
      fullScreen={false}
      open={open}
      onClose={handleClose}
      BackdropProps={{ style: { backgroundColor: "transparent" } }}
      maxWidth="xl"
      PaperProps={{ tabIndex: -1 }}
      aria-labelledby="modal-title"
    >
      <DialogTitle id="modal-title">{title}</DialogTitle>
      <DialogContent>
        <DialogContentText>{question}</DialogContentText>
        {question.includes("hold") && (
          <DialogContent dividers={true}>
            <TextField
              id="standard-multiline-flexible"
              fullWidth
              label="Hold Reason"
              rowsMax="4"
              value={reason}
              required={true}
              onChange={(event: React.ChangeEvent<HTMLInputElement>) => {
                setReason(event.target.value);
              }}
            />
            {error && <Grid xs={12} container
                            direction="row"
                            alignItems="center" className={classes.error}><ErrorOutline
              style={{marginRight: 10}}/>{error}</Grid>}
          </DialogContent>
        )}
      </DialogContent>
      <DialogActions>
        <Button onClick={() => handleClose(1)} color="primary">
          Yes
        </Button>
        <Button onClick={() => handleClose(0)} color="primary" autoFocus>
          No
        </Button>
      </DialogActions>
    </Dialog>
  );
};

export default memo(ModalDialog);
