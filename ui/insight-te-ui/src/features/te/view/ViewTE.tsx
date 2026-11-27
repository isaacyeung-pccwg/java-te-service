import React, {memo, useEffect, useState} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import UserSection from "./UserSection";
import PlansSection from "./PlansSection";
import NotesSection from "../NotesSection";
import JustificationsSection from "./JustificationsSection";
import ApprovalsSection from "./ApprovalsSection";
import ActionBar from "../ActionBar";
import {AppBar, Toolbar, Typography} from "@material-ui/core";
import {Link} from "react-router-dom";
import {useSelector} from "react-redux";
import {fetchTEByIdPromise} from "../teSlice";
import {RootState} from "../../../app/rootReducer";
import {DEFAULT_LOCAL_CURRENCY, getAvailableActions, useReduxDispatch} from "../../../app/constants";
import Loading from "../../../components/mui/Loading";
import {Form} from "react-final-form";
import {TravelAndEntertainmentVo} from "../../../services/models";
import ProgressLoading from "../../../components/mui/ProgressLoading";
import EventLogSection from "../list/EventLogSection";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    display: "flex",
    flexWrap: "wrap",
    width: "100%"
  },
  formControl: {
    margin: theme.spacing(1),
    minWidth: 240
  },
  filtersSection: {
    marginTop: 20
  },
  link: {
    color: "white",
    textDecoration: "none",
    "&:hover": {
      textDecoration: "none",
      textDecorationColor: "white"
    },
    "&:focus": {
      textDecoration: "none",
      textDecorationColor: "white"
    },
    "&:active": {
      textDecoration: "none",
      textDecorationColor: "white"
    }
  },
  toolbar: theme.mixins.toolbar
}));

interface ITEProps {
  teId: number;
  availableActions: string[];
  viewonly?: boolean;
}

const ViewTE: React.FC<ITEProps> = props => {
  const { teId, availableActions, viewonly } = props;
  const classes = useStyles();
  const dispatch = useReduxDispatch();

  const [state, setState] = useState<boolean>(false);

  useEffect(() => {
    if (teId && !state) {
      dispatch(fetchTEByIdPromise(teId)).then(() => {
        setState(true);
      });
    }
  }, [dispatch, state, teId]);

  const te = useSelector(
    (state: RootState) => {
      return state.te.tes[teId === undefined || teId <= 0 ? 0 : teId];
    }
  );

  const currentUser = useSelector(
    (state: RootState) => {
      return state.te.currentUser;
    }
  );

  const actioning = useSelector(
    (state: RootState) => {
      return teId === undefined || teId <= 0
        ? state.te.actioning[0]
        : state.te.actioning[teId];
    }
  );

  return (
    <div>
      <AppBar position="fixed">
        <Toolbar>
          <Link
            className={classes.link}
            to={`/${viewonly ? "viewonly" : "te"}/${teId}`}
            onClick={event => {
              window.location.reload();
              return false;
            }}
          >
            <Typography variant="h6">
              Travel &amp; Entertainment{" "}
              {te && te.otrefNo ? `/ ${te.otrefNo}` : ""}
            </Typography>
          </Link>
        </Toolbar>
      </AppBar>
      <div className={classes.toolbar} />
      {state ? (
        <Form
          onSubmit={(values: TravelAndEntertainmentVo) => {}}
          render={({ submitting }) => (
            <form>
              <ActionBar
                teId={te && te.id ? te.id : 0}
                refNo={te && te.otrefNo ? te.otrefNo : ""}
                availableActions={getAvailableActions(
                  availableActions,
                  currentUser,
                  te
                )}
                groupApproval={te.groupApproval}
              />
              <UserSection te={te || {}} />
              <PlansSection
                currency={
                  te.localCcy
                }
                plans={te && te.travelPlans ? te.travelPlans : []}
                te={te}
              />
              <JustificationsSection te={te || {}} />
              <ApprovalsSection
                currency={
                  te.localCcy
                }
                te={te || {}}
              />
              <EventLogSection te={te} viewOnly={false} />
              <NotesSection te={te || {}} />
              <ProgressLoading show={submitting || actioning} />
            </form>
          )}
        />
      ) : (
        <Loading />
      )}
    </div>
  );
};

export default memo(ViewTE);
