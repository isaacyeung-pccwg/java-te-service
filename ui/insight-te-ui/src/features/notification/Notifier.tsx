import React, {useEffect, useRef, useState} from "react";
import {useSelector} from "react-redux";
import {RootState} from "../../app/rootReducer";
import {useSnackbar} from "notistack";
import {Button} from "@material-ui/core";
import NotificationMessage from "./NotificationMessage";
import SessionNotificationMessage from "../../components/mui/SessionNotificationMessage";

const Notifier = (props: { threshold?: number }) => {
  const threshold = props.threshold || 120;

  const { session, notifications } = useSelector((rootState: RootState) => {
    return { ...rootState.insight, ...rootState.notification };
  });

  const [state, setState] = useState<number[]>([]);

  const [timer, setTimer] = useState<number>(session.timeOutSeconds);
  const [timestamp, setTimestamp] = useState<number>(session.timestamp);
  const timeoutRef = useRef<any>(null);
  const [timeoutWarningKey, setTimeoutWarningKey] = useState<
    number | undefined
  >(undefined);
  const [timeoutErrorKey, setTimeoutErrorKey] = useState<number | undefined>(
    undefined
  );

  const snackbar = useSnackbar();
  const storeDisplayed = (key: number) => {
    setState([...state, key]);
  };

  useEffect(() => {
    notifications.forEach(({ key, message, details, variant, dismissed }) => {
      if (dismissed) {
        snackbar.closeSnackbar(key);
        return;
      }
      // Do nothing if snackbar is already displayed
      if (state.includes(key)) return;
      // Display snackbar using notistack
      snackbar.enqueueSnackbar(message, {
        key,
        persist: false,
        variant: variant,
        content: key => (
          <NotificationMessage
            id={key!}
            variant={variant}
            message={message || ""}
            details={details}
            dismissible={true}
          />
        ),
        action: key => (
          <Button
            color="secondary"
            onClick={() => snackbar.closeSnackbar(key)}
            variant="outlined"
          >
            Dismiss
          </Button>
        )
      });
      // Keep track of snackbars that we've displayed
      storeDisplayed(key);
    });
  });

  useEffect(() => {
    if (timeoutRef && timeoutRef.current && timestamp !== session.timestamp) {
      clearTimeout(timeoutRef.current!);
      setTimer(session.timeOutSeconds);
      setTimestamp(session.timestamp);
      if (timeoutWarningKey) {
        snackbar.closeSnackbar(timeoutWarningKey);
        setTimeoutWarningKey(undefined);
      }
    }
  }, [
    timestamp,
    session.timestamp,
    session.timeOutSeconds,
    timeoutWarningKey,
    snackbar
  ]);

  useEffect(() => {
    timeoutRef.current = setTimeout(() => {
      const value = timer - 1;
      setTimer(value > 0 ? value : 0);
      if (value > 0 && value < threshold && !timeoutWarningKey) {
        const msg = "Your login session is going to expire soon !";
        const key = new Date().getTime();
        setTimeoutWarningKey(key);
        const variant = "warning";
        snackbar.enqueueSnackbar(msg, {
          key,
          persist: true,
          variant,
          content: key => (
            <NotificationMessage
              id={key!}
              variant={variant}
              message={msg}
              node={<SessionNotificationMessage timeout={timer - 1} />}
              dismissible={false}
            />
          ),
          action: key => (
            <Button
              color="secondary"
              onClick={() => {
                snackbar.closeSnackbar(key);
              }}
              variant="outlined"
            >
              Extend
            </Button>
          )
        });
      }
      if (value <= 0 && timeoutRef.current) {
        clearTimeout(timeoutRef.current!);

        if (!timeoutErrorKey) {
          const msg = "Your login session has expired !";
          const key = new Date().getTime();
          setTimeoutErrorKey(key);
          const variant = "error";
          snackbar.enqueueSnackbar(msg, {
            key,
            persist: true,
            variant,
            content: key => (
              <NotificationMessage
                id={key!}
                variant={variant}
                message={msg}
                node={<SessionNotificationMessage timeout={timer - 1} />}
                dismissible={false}
              />
            ),
            action: key => (
              <Button
                color="secondary"
                onClick={() => {
                  snackbar.closeSnackbar(key);
                  window.location.reload();
                }}
                variant="outlined"
              >
                Login
              </Button>
            )
          });
        } 

        if (timeoutWarningKey) {
          snackbar.closeSnackbar(timeoutWarningKey);
          setTimeoutWarningKey(undefined);
        }
      }
    }, 1000);
    return () => {
      if (timeoutRef.current) {
        clearTimeout(timeoutRef.current!);
      }
    };
  });

  return null;
};

export default Notifier;
