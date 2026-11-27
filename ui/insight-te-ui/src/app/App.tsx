import React from "react";
import "./App.css";
import {History} from "history";
import {SnackbarProvider} from "notistack";
import routes from "../routes";
import withTheme from "./withTheme";
import {ConnectedRouter} from "connected-react-router";
import {useReduxDispatch} from "./constants";
import {fetchAppConfig, fetchCurrentUserPromise} from "../features/te/teSlice";

interface IAppProps {
  history: History;
}

const App: React.FC<IAppProps> = props => {
  const dispatch = useReduxDispatch();
  dispatch(fetchCurrentUserPromise());
  dispatch(fetchAppConfig());

  return (
    <SnackbarProvider
      anchorOrigin={{ horizontal: "right", vertical: "bottom" }}
      maxSnack={3}
    >
      <ConnectedRouter history={props.history}>{routes()}</ConnectedRouter>
    </SnackbarProvider>
  );
};

export default withTheme(App);
