import React, {memo, useEffect, useRef, useState} from "react";

import {createStyles, makeStyles, Theme} from "@material-ui/core/styles";
import CircularProgress from "@material-ui/core/CircularProgress";
import {Card, CardActions, CardContent, Typography} from "@material-ui/core";
import BlueButton from "./BlueButton";

const useStyles = makeStyles((theme: Theme) =>
  createStyles({
    root: {
      width: "100%",
      display: "flex",
      textAlign: "center",
      flexDirection: "column",
      alignItems: "center",
      marginTop: theme.spacing(2),
      marginBottom: theme.spacing(2)
    },
    progress: {
      marginLeft: "auto",
      marginRight: "auto"
    },
    card: {
      minWidth: 275
    },
    bullet: {
      display: "inline-block",
      margin: "0 2px",
      transform: "scale(0.8)"
    },
    title: {
      fontSize: 14
    }
  })
);

type LoadingProps = {
  timeout?: number;
};
const Loading = (props: LoadingProps) => {
  const classes = useStyles();

  const [state, setState] = useState<boolean>(false);
  const timeoutRef = useRef<any>(null);

  useEffect(() => {
    if (timeoutRef.current) {
      clearTimeout(timeoutRef.current!);
    }
    timeoutRef.current = setTimeout(() => {
      timeoutRef.current = null;
      setState(true);
    }, props.timeout || 30000);
    return () => {
      if (timeoutRef.current) {
        clearTimeout(timeoutRef.current!);
      }
    };
  }, [props.timeout]);
  return state ? (
    <div className={classes.root}>
      <Card className={classes.card}>
        <CardContent>
          <Typography className={classes.title} color="error" gutterBottom>
            Ooops, sorry, something went wrong and timed out.
          </Typography>
        </CardContent>
        <CardActions>
          <BlueButton
            color="primary"
            size="small"
            style={{ marginLeft: "auto" }}
            onClick={() => {
              window.location.reload();
            }}
          >
            Refresh this Page
          </BlueButton>
        </CardActions>
      </Card>
    </div>
  ) : (
    <div className={classes.root}>
      <CircularProgress className={classes.progress} />
      <span>Please wait while we are loading the data for you ~</span>
    </div>
  );
};

export default memo(Loading);
