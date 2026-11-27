import React, {Fragment, memo, useEffect, useRef, useState} from "react";
import {Button, Grid, Typography} from "@material-ui/core";

export const SessionNotificationMessage = (props: { timeout: number }) => {
  const { timeout } = props;

  const [state, setState] = useState<number>(timeout);
  const timeoutRef = useRef<any>(null);

  useEffect(() => {
    timeoutRef.current = setTimeout(() => {
      const value = state - 1;

      setState(value > 0 ? value : 0);
      if (value <= 0 && timeoutRef.current) {
        clearTimeout(timeoutRef.current!);
      }
    }, 1000);
    return () => {
      if (timeoutRef.current) {
        clearTimeout(timeoutRef.current!);
      }
    };
  });

  return (
    <div>
      {state > 0 && (
        <Fragment>
          <Grid container item xs={12}>
            <Typography variant="body1" component="p">
              Your login session is going to timeout roughly in{" "}
              <strong>{state}</strong> seconds due to no interaction with
              backend server.
            </Typography>
          </Grid>
          <Grid container item xs={12}>
            <Typography variant="body1" component="p">
              Please make sure to save your application in case of losing the
              input data.
            </Typography>
          </Grid>
        </Fragment>
      )}
      {state <= 0 && (
        <Fragment>
          <Grid container item xs={12}>
            <Typography variant="body1" component="p">
              {`Your login session has expired.`}
            </Typography>
          </Grid>
          <Grid container item xs={12}>
            <Button
              color="primary"
              onClick={() => {
                window.location.reload();
              }}
              variant="outlined"
            >
              Login
            </Button>
          </Grid>
        </Fragment>
      )}
    </div>
  );
};

export default memo(SessionNotificationMessage);
