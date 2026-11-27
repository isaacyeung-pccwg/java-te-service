import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Grid} from "@material-ui/core";
import {useDispatch, useSelector} from "react-redux";
import {MuiPickersUtilsProvider} from "@material-ui/pickers";
import DateFnsUtils from "@date-io/date-fns";
import {Field, Form} from "react-final-form";
import DateRangePickerWrapper from "../../../components/form/DateRangePickerWrapper";
import SelectFieldWrapper from "../../../components/form/SelectFieldWrapper";
import TextFieldWrapper from "../../../components/form/TextFieldWrapper";
import {formatEventName, sanitiseSearchParameters} from "../../../app/constants";
import {useLocation} from "react-router-dom";
import {ConfigVoAvailableTravelEntitlementsEnum, CountryVo, EventVo, GenericCodeVo, HTTPQuery} from "../../../services";
import {fetchTEListByConditions, updateQueryParameters} from "../teSlice";
import RequestsTable from "./RequestsTable";
import {RootState} from "../../../app/rootReducer";
import {FormApi, setIn, ValidationErrors} from "final-form";
import ComboBoxWrapper from "../../../components/form/ComboBoxWrapper";
import BlueLabelButton from "../../../components/mui/BlueLabelButton";
import BusyButton from "../../../components/mui/BusyButton";
import {blue} from "@material-ui/core/colors";
import clsx from "clsx";
import {createFilterOptions} from "@material-ui/lab";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    display: "flex",
    flexWrap: "wrap",
    width: "100%"
  },
  formControl: {
    minWidth: 120
  },
  searchButton: {
    border: `1px solid ${blue[500]}`,
    color: blue[500],
    fontWeight: "bold"
  }
}));

const MyRequestsTab = (props: { index: number }) => {
  const classes = useStyles();
  const location = useLocation();
  const dispatch = useDispatch();

  const { config, params, started, isTableLoading } = useSelector(
    (state: RootState) => {
      return {
        config: state.te.config,
        params: state.te.query[props.index].params,
        started: state.te.query[props.index].started,
        isTableLoading: state.te.isTableLoading
      };
    }
  );

  const resetValues = {
    id: null,
    country: null,
    countryName: null,
    formStatus: null,
    formStatusName: null,
    eventId: null,
    eventName: null,
    travelClass: null,
    dateFrom: null,
    dateTo: null,
    fromDate: null,
    toDate: null,
    offset: 0
  };

  const initialValues: any = {
    ...params,
    dateRange: [
      params["fromDate"] ? new Date(params["fromDate"] as string) : null,
      params["toDate"] ? new Date(params["toDate"] as string) : null
    ]
  };

  const submitForm = (form: FormApi<HTTPQuery>) => {
    if (form.getState().hasValidationErrors) {
      return;
    }
    dispatch(
      updateQueryParameters(
        location.search,
        sanitiseSearchParameters({
          ...resetValues,
          ...form.getState().values,
          offset: 0
        }),
        props.index
      )
    );
    dispatch(fetchTEListByConditions(props.index));
  }

  return (
    <Form
      initialValues={{ ...initialValues }}
      onSubmit={(values: HTTPQuery) => {}}
      validate={(values: HTTPQuery) => {
        let errors: ValidationErrors = {};
        if (values["id"] && isNaN(parseInt(values["id"] as string))) {
          errors = setIn(
            errors,
            "id",
            "The Reference ID must be an Integer number"
          );
        }
        return errors;
      }}
      render={({ handleSubmit, form, submitting, pristine, values }) => (
        <form
          className={classes.root}
          autoComplete="off"
          onSubmit={handleSubmit}
          onKeyPress={(event: React.KeyboardEvent<{}>) => {
            if (event.key === 'Enter') {
              submitForm(form);
            }
          }}
        >
          <Grid container spacing={2}>
            <Grid container item xs={12} md={4}>
              <Field
                name="id"
                component={TextFieldWrapper}
                label="Reference ID"
                fullWidth
                variant="outlined"
                margin="dense"
              />
            </Grid>
            <Grid container item xs={12} md={4}>
              <Field
                name="countryName"
                component={ComboBoxWrapper}
                label="Any destination country ..."
                allowNull={true}
                format={(value, name) => value || null}
                options={config.availableCountryList || []}
                getOptionLabel={(option: CountryVo | string) => {
                  if (typeof option === "string") {
                    return option;
                  } else {
                    return option ? option.countryName : "";
                  }
                }}
                style={{ width: "100%" }}
                onChange={(event: React.ChangeEvent<{}>, value: CountryVo) => {
                  form.change("country", value ? value.id : null);
                  form.change("countryName", value ? value.countryName : null);
                }}
              />
            </Grid>
            <Grid container item xs={12} md={4}>
              <Field
                name="formStatusName"
                component={ComboBoxWrapper}
                label="Any status ..."
                allowNull={true}
                format={(value, name) => value || null}
                options={config.availableTEStatusList || []}
                getOptionLabel={(option: GenericCodeVo | string) => {
                  if (typeof option === "string") {
                    return option;
                  } else {
                    return option ? option.description : "";
                  }
                }}
                style={{ width: "100%" }}
                onChange={(
                  event: React.ChangeEvent<{}>,
                  value: GenericCodeVo
                ) => {
                  form.change("formStatus", value ? value.codeValue : null);
                  form.change(
                    "formStatusName",
                    value ? value.description : null
                  );
                }}
              />
            </Grid>
            <Grid container item xs={12} md={4}>
              <Field
                name="eventName"
                component={ComboBoxWrapper}
                label="Any event ..."
                allowNull={true}
                format={(value, name) => value || null}
                options={config.availableEventsList || []}
                getOptionLabel={(option: EventVo | string) => {
                  return typeof option === "string"
                    ? option
                    : formatEventName(option);
                }}
                style={{ width: "100%" }}
                onChange={(event: React.ChangeEvent<{}>, value: EventVo) => {
                  form.change("eventId", value ? value.id : null);
                  form.change(
                    "eventName",
                    value && value.id ? formatEventName(value) : null
                  );
                }}
                filterOptions={createFilterOptions({
                  ignoreAccents: true,
                  ignoreCase: true,
                  matchFrom: "any",
                  stringify: (option: EventVo) => formatEventName(option)
                })}
              />
            </Grid>
            <Grid container item xs={12} md={4}>
              <Field
                name="travelClass"
                component={SelectFieldWrapper}
                native
                label="Any entitlement of travel ..."
                formControlProps={{
                  fullWidth: true,
                  margin: "dense",
                  variant: "outlined"
                }}
              >
                <option value=""></option>
                {Object.values(ConfigVoAvailableTravelEntitlementsEnum).map(
                  k => (
                    <option key={k} value={k}>
                      {ConfigVoAvailableTravelEntitlementsEnum[k]}
                    </option>
                  )
                )}
              </Field>
            </Grid>
            <Grid container item xs={12} md={4}>
              <MuiPickersUtilsProvider utils={DateFnsUtils}>
                <Field
                  name="dateRange"
                  component={DateRangePickerWrapper}
                  onChange={(value: Date[]) => {
                    if (value && value.length === 2 && value[0] && value[1]) {
                      form.change("fromDate", value[0] as Date);
                      form.change("toDate", value[1] as Date);
                      form.change("dateRange", value);
                    } else {
                      form.change("fromDate", undefined);
                      form.change("toDate", undefined);
                    }
                  }}
                  label="Any travel period ..."
                  dateFormat="dd/MMM/yyyy"
                  autoOk={true}
                  variant="inline"
                  inputVariant="outlined"
                  margin="dense"
                  formControlProps={{ fullWidth: true }}
                  invalidDateMessage="your input is not a valid date"
                  minDateMessage="date should not be in the past"
                />
              </MuiPickersUtilsProvider>
            </Grid>
            <Grid container item xs={12} md={4}></Grid>
            <Grid
              container
              item
              xs={12}
              alignItems="center"
              justify="flex-end"
            >
              <BusyButton
                busy={isTableLoading[props.index]}
                className={clsx(classes.formControl, classes.searchButton)}
                variant="outlined"
                size="large"
                onClick={() => {
                  submitForm(form);
                }}
              >
                Search
              </BusyButton>
              <BlueLabelButton
                className={classes.formControl}
                onClick={() => {
                  form.reset({});
                  dispatch(
                    updateQueryParameters(
                      location.search,
                      resetValues,
                      props.index
                    )
                  );
                }}
              >
                Reset
              </BlueLabelButton>
            </Grid>
            <Grid item xs={12}>
              {started && <RequestsTable index={props.index} />}
            </Grid>
          </Grid>
        </form>
      )}
    />
  );
};
export default memo(MyRequestsTab);
