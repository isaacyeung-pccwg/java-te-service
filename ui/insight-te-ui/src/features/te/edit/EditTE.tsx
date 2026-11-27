import React, {memo, useEffect, useState} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import UserSection from "./UserSection";
import PlansSection from "./PlansSection";
import JustificationsSection from "./JustificationsSection";
import ApprovalsSection from "./ApprovalsSection";
import ActionBar from "../ActionBar";
import {AppBar, Toolbar, Typography} from "@material-ui/core";
import {Link} from "react-router-dom";
import {useSelector} from "react-redux";
import {fetchTEByIdPromise, initializeNewTE} from "../teSlice";
import {RootState} from "../../../app/rootReducer";
import {Form} from "react-final-form";
import {
  DEFAULT_INITIAL_TRAVEL_PLAN,
  focusOnError,
  getAvailableActions,
  isReadonly,
  prepareFormValuesFromTE,
  travelPlanCalculator,
  useReduxDispatch,
  validateTravelAndEntertainmentVo,
} from "../../../app/constants";
import {RelatedTravelAndEntertainmentVo, TravelAndEntertainmentVo} from "../../../services/models";
import {TravelPlanVo} from "../../../services";
import Loading from "../../../components/mui/Loading";
import NotesSection from "../NotesSection";
import ProgressLoading from "../../../components/mui/ProgressLoading";
import {SubmissionErrors} from "final-form";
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
  fieldset: {
    width: "100%",
    border: "none"
  },
  toolbar: theme.mixins.toolbar
}));

interface ITEProps {
  id?: number;
  masterId?: number;
  readonly?: boolean;
  availableActions: string[];
}

const EditTE: React.FC<ITEProps> = props => {
  const { id, masterId, availableActions } = props;
  const classes = useStyles();
  const dispatch = useReduxDispatch();

  const te = useSelector(
    (state: RootState) => {
      return state.te.tes[id === undefined || id <= 0 ? 0 : id];
    }
  );

  const currentUser = useSelector(
      (state: RootState) => {
        return state.te.currentUser;
      }
  );

  const actioning = useSelector(
      (state: RootState) => {
        return id === undefined || id <= 0
            ? state.te.actioning[0]
            : state.te.actioning[id];
      }
  );

  const config = useSelector(
      (state: RootState) => {
        return state.te.config;
      }
  );

  const [state, setState] = useState<boolean>(false);
  const [readonly, setReadonly] = useState<boolean>(
    isReadonly(currentUser, te)
  );

  const smts = config.smts;

  useEffect(() => {
    if (currentUser && id) {
      dispatch(fetchTEByIdPromise(id)).then(() => {
        setState(true);
      });
    } else if (currentUser && masterId !== undefined && masterId > 0) {
      dispatch(fetchTEByIdPromise(masterId)).then(master => {
        dispatch(
          initializeNewTE({
            masterTE: {
              id: masterId,
              refNo: master.otrefNo,
              status: master.formStatusVo
            } as RelatedTravelAndEntertainmentVo
          })
        );
        setState(true);
      });
    } else {
      dispatch(initializeNewTE({ masterTE: undefined }));
      setState(true);
    }

  }, [dispatch, id, currentUser, masterId]);

  useEffect(() => {
    setReadonly(currentUser === undefined);
  }, [currentUser, te]);

  const onSubmit = async (
    values: TravelAndEntertainmentVo
  ): Promise<SubmissionErrors> => {
    return validateTravelAndEntertainmentVo(values, currentUser, smts);
  };

  return (
    <div>
      <AppBar position="fixed">
        <Toolbar>
          <Link className={classes.link} to="/">
            <Typography variant="h6">
              Travel &amp; Entertainment{" "}
              {te && te.id ? `/ TE${te.id}` : "/ New Request"}
            </Typography>
          </Link>
        </Toolbar>
      </AppBar>
      <div className={classes.toolbar}></div>
      {state ? (
        <Form
          initialValues={prepareFormValuesFromTE(te, config)}
          decorators={[travelPlanCalculator, focusOnError]}
          validateOnBlur={true}
          onSubmit={onSubmit}
          mutators={{
            addTravelPlan: (args, state, tools) => {
              tools.changeValue(state, "travelPlans", (old: TravelPlanVo[]) => {
                return [...old, DEFAULT_INITIAL_TRAVEL_PLAN];
              });
            },
            removeTravelPlan: (args, state, tools) => {
              tools.changeValue(state, "travelPlans", (old: TravelPlanVo[]) => {
                if (args && args[0])
                  return [...old].filter(
                    (plan, idx) => (args[0] as number) !== idx
                  );
              });
            },
            calculateTravelPlanTotalCost: (args, state, tools) => {
              tools.changeValue(state, "travelPlans", (old: TravelPlanVo[]) => {
                return [...old, DEFAULT_INITIAL_TRAVEL_PLAN];
              });
            }
          }}
          render={({
            handleSubmit,
            form,
            submitting,
            pristine,
            validating,
            values
          }) => (
            <form
              className={classes.root}
              autoComplete="off"
              onSubmit={handleSubmit}
            >

              <fieldset className={classes.fieldset} disabled={readonly}>
                <ActionBar
                  teId={te && te.id ? te.id : 0}
                  refNo={te && te.otrefNo ? te.otrefNo : ""}
                  masterTeId={masterId}
                  availableActions={getAvailableActions(
                    availableActions,
                    currentUser,
                    te
                  )}
                  groupApproval={!!(values.addTptJust || values.hotelJust || values.travelFareJust)}
                />
                <UserSection te={values} readonly={readonly} />
                <PlansSection
                  currency={values.localCcy}
                  plans={values.travelPlans || []}
                  readonly={readonly}
                />
                <JustificationsSection te={values as TravelAndEntertainmentVo} />
                <ApprovalsSection
                  currency={values.localCcy}
                  readonly={readonly}
                  values={values as TravelAndEntertainmentVo}
                />
                <EventLogSection te={values as TravelAndEntertainmentVo} viewOnly={readonly} />
                <NotesSection te={values} />
              </fieldset>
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

export default memo(EditTE);
