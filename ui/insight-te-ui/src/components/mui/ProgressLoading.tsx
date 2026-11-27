import React, {memo} from "react";
import {CircularProgress, Grid, Typography} from "@material-ui/core";
import Dialog from "@material-ui/core/Dialog";
import DialogContent from "@material-ui/core/DialogContent";

export const ProgressLoading = (props: { show?: boolean }) => {
  const { show } = props;
  return (
    <Dialog
      fullScreen={false}
      open={!!show}
      maxWidth="xs"
      disableBackdropClick
      disableEscapeKeyDown
      PaperProps={{ tabIndex: -1 }}
    >
      <DialogContent>
        <Grid container item xs={12}>
          <Typography variant="h5" component="p">
            Processing, please wait &nbsp;
          </Typography>
          <CircularProgress color="primary" style={{ margin: "auto" }} />
        </Grid>
      </DialogContent>
    </Dialog>
  );
};

export default memo(ProgressLoading);
