import React from "react";
import {HashRouter, Route, RouteComponentProps, Switch} from "react-router-dom";
import Home from "../features/te/Home";
import ViewTE from "../features/te/view/ViewTE";
import EditTE from "../features/te/edit/EditTE";
import Notifier from "../features/notification/Notifier";
import {SESSION_WARNING_THRESHOLD_SECONDS} from "../app/constants";
import TEHoc from "../features/te/TEHoc";
import Admin from "../features/te/Admin";

const routes = () => {
  return (
    <div>
      <Notifier threshold={SESSION_WARNING_THRESHOLD_SECONDS} />
      <HashRouter>
        <Switch>
          <Route exact path="/" component={Home} />
          <Route exact path="/search" component={Home} />
          <Route
            exact
            path="/new"
            render={(props: RouteComponentProps<{ teId: string }>) => {
              return (
                <EditTE
                  availableActions={[
                    "save",
                    "print",
                    "cancel",
                    "submit",
                    "exit"
                  ]}
                />
              );
            }}
          />
          <Route
            exact
            path="/newsub/:teId"
            render={(props: RouteComponentProps<{ teId: string }>) => {
              const id = parseInt(props.match.params.teId);
              return (
                <EditTE
                  masterId={id}
                  availableActions={[
                    "save",
                    "print",
                    "cancel",
                    "submit",
                    "exit"
                  ]}
                />
              );
            }}
          />
          <Route
            path="/te/:teId"
            render={(props: RouteComponentProps<{ teId: string }>) => {
              const id = parseInt(props.match.params.teId);
              return <TEHoc teId={id} />;
            }}
          />
          <Route
            path="/viewonly/:teId"
            render={(props: RouteComponentProps<{ teId: string }>) => {
              const id = parseInt(props.match.params.teId);
              return (
                <ViewTE
                  teId={id}
                  availableActions={["print", "exit"]}
                  viewonly={true}
                />
              );
            }}
          />
          <Route
            exact
            path="/edit/:teId"
            render={(props: RouteComponentProps<{ teId: string }>) => {
              const id = parseInt(props.match.params.teId);
              return <TEHoc teId={id} />;
            }}
          />
          <Route exact path="/admin" component={Admin} />
          <Route component={Home} />
        </Switch>
      </HashRouter>
    </div>
  );
};

export default routes;
