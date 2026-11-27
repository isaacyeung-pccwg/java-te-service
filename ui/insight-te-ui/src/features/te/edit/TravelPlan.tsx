import React, {memo, useState} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Checkbox, FormLabel, Grid, InputAdornment, Tooltip} from "@material-ui/core";
import Card from "@material-ui/core/Card";
import CardHeader from "@material-ui/core/CardHeader";
import CardContent from "@material-ui/core/CardContent";
import IconButton from "@material-ui/core/IconButton";
import Typography from "@material-ui/core/Typography";
import {red} from "@material-ui/core/colors";
import CalendarToday from "@material-ui/icons/CalendarToday";
import Timelapse from "@material-ui/icons/Timelapse";
import PhoneRounded from "@material-ui/icons/PhoneRounded";
import Divider from "@material-ui/core/Divider";
import DateFnsUtils from "@date-io/date-fns";
import DeleteForeverIcon from "@material-ui/icons/DeleteForever";
import {MuiPickersUtilsProvider} from "@material-ui/pickers";
import ModalDialog from "../../../components/mui/ModalDialog";
import {Field, FieldRenderProps, useForm} from "react-final-form";
import SelectFieldWrapper from "../../../components/form/SelectFieldWrapper";
import TextFieldWrapper from "../../../components/form/TextFieldWrapper";
import {useModal} from "react-modal-hook";
import {CountryVo, EventVo, GenericCodeVo, TravelPlanVo} from "../../../services";
import {RootState} from "../../../app/rootReducer";
import {useSelector} from "react-redux";
import {
  formatAmount,
  formatEventName,
  formatTravelPlanDateRange,
  hasAccessOfPrerelease,
  TRAVEL_POLICY_URL
} from "../../../app/constants";
import ComboBoxWrapper from "../../../components/form/ComboBoxWrapper";
import {createFilterOptions} from "@material-ui/lab";
import {HelpOutline} from "@material-ui/icons";
import DatePickerWrapper from "../../../components/form/DatePickerWrapper";
import RatingWrapper from "../../../components/form/RatingWrapper";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    display: "flex",
    flexWrap: "wrap"
  },
  formControl: {
    minWidth: 240
  },
  selectEmpty: {
    marginTop: theme.spacing(2)
  },
  card: {
    minWidth: 200,
    border: "2px solid #c5c5c5",
    borderRadius: 8
  },
  avatar: {
    backgroundColor: red[500]
  },
  textAlignRight: {
    textAlign: "right"
  },
  label: {
    paddingTop: theme.spacing(2)
  },
}));

interface ITravelPlanProps {
  index: number;
  plan: TravelPlanVo;
  removable: boolean;
  currency?: string;
  readonly?: boolean;
}

const TravelPlan: React.FC<ITravelPlanProps> = props => {
  const classes = useStyles();
  const config = useSelector((state: RootState) => {
    return state.te.config;
  });
  const form = useForm();
  const [showConfirmModal, hideConfirmModal] = useModal(
    ({in: open, onExited}) => (
      <ModalDialog
        open={open}
        title="Delete Travel Plan"
        question="Are you sure you are going to delete this travel plan ?"
        onClose={answer => {
          if (answer === 1) {
            form.mutators.removeTravelPlan(props.index);
          }
          hideConfirmModal();
        }}
        onExited={onExited}
      />
    ),
    [form, props]
  );
  const [endDateMin, setEndDateMin] = React.useState<Date | undefined>(undefined);
  const { plan } = props;
  const eventOptions = [...(config.availableEventsList !== undefined ? config.availableEventsList : []), {
    name: "Others"
  } as EventVo];
  const [showOtherEventName, setShowOtherEventName] = useState<boolean>(plan.event ? !!(!plan.event.eventID && plan.event.eventName) : false);

  const currentUser = useSelector(
    (state: RootState) => {
      return state.te.currentUser;
    }
  );

  return (
    <Card className={classes.card}>
      <CardHeader
        action={
          <div>
            {props.removable ? (
              <IconButton
                aria-label="remove"
                onClick={() => {
                  showConfirmModal();
                }}
                style={{color: "red"}}
                title="Delete"
              >
                <DeleteForeverIcon/>
              </IconButton>
            ) : null}
          </div>
        }
        title={"Destination " + (props.index + 1)}
      />
      <CardContent>
        <Typography variant="h6" color="textSecondary" component="p">
          Details
        </Typography>
        <Grid container spacing={2}>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <Grid item className={classes.label}>
              <FormLabel required>Date From</FormLabel>
            </Grid>
          </Grid>
          <Grid container item xs={6}>
            <MuiPickersUtilsProvider utils={DateFnsUtils}>
              <Field
                name={`travelPlans[${props.index}].fromDate`}
                component={DatePickerWrapper}
                disabled={props.readonly}
                onChange={(value: Date) => {
                  form.change(
                    `travelPlans[${props.index}].fromDate`,
                    value
                  );
                  form.change(
                    `travelPlans[${props.index}].from`,
                    formatTravelPlanDateRange(value)
                  );
                  setEndDateMin(value)
                }}
                refuse={/[^\d]+/gi}
                allowNull={true}
                required
                dateFormat="dd-MMM-yyyy"
                emptyLabel="Please choose the starting date"
                autoOk={true}
                variant="inline"
                inputVariant="outlined"
                margin="dense"
                formControlProps={{fullWidth: true}}
                invalidDateMessage="Please input a valid starting date"
                minDateMessage=""
                InputProps={{
                  endAdornment: (
                    <InputAdornment position="end">
                      <CalendarToday />
                    </InputAdornment>
                  )
                }}
              />
            </MuiPickersUtilsProvider>
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <Grid item className={classes.label}>
              <FormLabel required>Date To</FormLabel>
            </Grid>
          </Grid>
          <Grid container item xs={6}>
            <MuiPickersUtilsProvider utils={DateFnsUtils}>
              <Field
                name={`travelPlans[${props.index}].toDate`}
                component={DatePickerWrapper}
                disabled={props.readonly}
                onChange={(value: Date) => {
                  form.change(
                    `travelPlans[${props.index}].toDate`,
                    value
                  );
                  form.change(
                    `travelPlans[${props.index}].to`,
                    formatTravelPlanDateRange(value)
                  );
                }}
                allowNull={true}
                required
                dateFormat="dd-MMM-yyyy"
                emptyLabel="Please choose the ending date"
                autoOk={true}
                variant="inline"
                inputVariant="outlined"
                margin="dense"
                formControlProps={{fullWidth: true}}
                minDate={
                  endDateMin
                }
                invalidDateMessage="Please input a valid ending date"
                minDateMessage=""
                InputProps={{
                  endAdornment: (
                    <InputAdornment position="end">
                      <CalendarToday />
                    </InputAdornment>
                  )
                }}
              />
            </MuiPickersUtilsProvider>
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor={`travelPlans[${props.index}].joiningEvent`}>
              Joining Event
            </FormLabel>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].joiningEvent`}
              type="checkbox"
              render={({
                         input: {name, checked, onChange, value, ...restInput}
                       }: FieldRenderProps<boolean, HTMLInputElement>) => {
                return (
                  <Checkbox
                    name={name}
                    inputProps={restInput}
                    onChange={onChange}
                    value={value}
                    color="primary"
                    checked={checked}
                  />
                );
              }}
              checked={
                form.getFieldState(`joinEvents[${props.index}]`) &&
                form.getFieldState(`joinEvents[${props.index}]`)!.value.checked
              }
            />
          </Grid>
          {form &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`) &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`)!
            .value && (
            <Grid
              container
              item
              xs={6}
              alignItems="center"
              justify="flex-start"
            >
              <FormLabel
                htmlFor={`travelPlans[${props.index}].eventName`}
                required
              >
                Event Name
              </FormLabel>
            </Grid>
          )}
          {form &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`) &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`)!
            .value && (
            <Grid item xs={6}>
              <Field
                name={`travelPlans[${props.index}].eventName`}
                component={ComboBoxWrapper}
                disabled={
                  props.readonly ||
                  !form ||
                  !form.getFieldState(
                    `travelPlans[${props.index}].joiningEvent`
                  ) ||
                  !form.getFieldState(
                    `travelPlans[${props.index}].joiningEvent`
                  )!.value
                }
                allowNull={true}
                format={value => value || null}
                options={eventOptions}
                getOptionLabel={(option: EventVo | string) => {
                  return typeof option === "string"
                    ? option
                    : formatEventName(option);
                }}
                style={{width: "100%"}}
                onChange={(event: React.ChangeEvent<{}>, value: EventVo | undefined) => {
                  if (value) {
                    if (value.id) {
                      form.change(
                        `travelPlans[${props.index}].eventName`,
                        value && value.id ? formatEventName(value) : null
                      );
                      form.change(
                        `travelPlans[${props.index}].event.eventID`,
                        value && value.id ? value.id : null
                      );
                      form.change(
                        `joinEvents[${props.index}].eventID`,
                        value && value.id ? value.id : null
                      );
                      form.change(
                        `travelPlans[${props.index}].joinReason`,
                        value.reasonCode
                      );
                      form.change(
                        `travelPlans[${props.index}].joinReasonDescription`,
                        config.availableJoinEventReasonList?.find(g => g.codeValue === value.reasonCode)?.description
                      );
                      form.change(
                        `travelPlans[${props.index}].event.joinReasonCode`,
                        value.reasonCode
                      );
                      form.change(
                        `joinEvents[${props.index}].joinReasonCode`,
                        value.reasonCode
                      );
                      form.change(
                        `joinEvents[${props.index}].joinReasonText`,
                        config.availableJoinEventReasonList?.find(g => g.codeValue === value.reasonCode)?.description
                      );
                      form.change(
                        `travelPlans[${props.index}].reason`,
                        value.reasonOther
                      );
                      form.change(
                        `travelPlans[${props.index}].dest`,
                        value.countryID
                      );
                      form.change(
                        `travelPlans[${props.index}].destName`,
                        config.availableCountryList?.find(c => c.id === value.countryID)?.countryName
                      );
                      form.change(
                        `travelPlans[${props.index}].city`,
                        value.city
                      );
                      setShowOtherEventName(false)
                    } else {
                      form.change(
                        `travelPlans[${props.index}].eventName`, value.name
                      );
                      form.change(
                        `travelPlans[${props.index}].event.eventID`, null
                      );
                      form.change(
                        `joinEvents[${props.index}].eventID`, null
                      );
                      form.change(
                        `travelPlans[${props.index}].event.joinReasonCode`,
                        null
                      );
                      form.change(
                        `joinEvents[${props.index}].joinReasonCode`,
                        null
                      );
                      form.change(
                        `joinEvents[${props.index}].joinReasonText`,
                        null
                      );
                      form.change(
                        `travelPlans[${props.index}].reason`,
                        null
                      );
                      form.change(
                        `travelPlans[${props.index}].dest`,
                        null
                      );
                      form.change(
                        `travelPlans[${props.index}].destName`,
                        null
                      );
                      form.change(
                        `travelPlans[${props.index}].city`,
                        null
                      );

                      setShowOtherEventName(true)
                    }
                  } else {
                    form.change(
                      `travelPlans[${props.index}].eventName`, null
                    );
                    form.change(
                      `travelPlans[${props.index}].event.eventID`, null
                    );
                    form.change(
                      `joinEvents[${props.index}].eventID`, null
                    );
                    form.change(
                      `travelPlans[${props.index}].event.joinReasonCode`,
                      null
                    );
                    form.change(
                      `joinEvents[${props.index}].joinReasonCode`,
                      null
                    );
                    form.change(
                      `joinEvents[${props.index}].joinReasonText`,
                      null
                    );
                    form.change(
                      `travelPlans[${props.index}].reason`,
                      null
                    );
                    form.change(
                      `travelPlans[${props.index}].dest`,
                      null
                    );
                    form.change(
                      `travelPlans[${props.index}].destName`,
                      null
                    );
                    form.change(
                      `travelPlans[${props.index}].city`,
                      null
                    );
                    setShowOtherEventName(false)
                  }

                }}
                filterOptions={createFilterOptions({
                  ignoreAccents: true,
                  ignoreCase: true,
                  matchFrom: "any",
                  stringify: (option: EventVo) => formatEventName(option)
                })}
              />
            </Grid>
          )}
          {showOtherEventName &&
            <React.Fragment>
              <Grid container item xs={6} alignItems="center" justify="flex-start">
                <FormLabel
                  htmlFor={`joinEvents[${props.index}].eventName`}
                  required={showOtherEventName}
                >
                  Other Event Name
                </FormLabel>
              </Grid>
              <Grid item xs={6}>
                <Field
                  name={`joinEvents[${props.index}].eventName`}
                  component={TextFieldWrapper}
                  multiline
                  fullWidth
                  variant="outlined"
                  margin="dense"
                  maxLength={255}
                />
              </Grid>
            </React.Fragment>
          }
          {form &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`) &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`)!
            .value && (
            <Grid
              container
              item
              xs={6}
              alignItems="center"
              justify="flex-start"
            >
              <FormLabel
                htmlFor={`travelPlans[${props.index}].joinReasonDescription`}
                required
              >
                Join Reason
              </FormLabel>
            </Grid>
          )}
          {form &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`) &&
          form.getFieldState(`travelPlans[${props.index}].joiningEvent`)!
            .value && (
            <Grid item xs={6}>
              <Field
                name={`travelPlans[${props.index}].joinReasonDescription`}
                component={ComboBoxWrapper}
                disabled={
                  props.readonly ||
                  !form ||
                  !form.getFieldState(
                    `travelPlans[${props.index}].joiningEvent`
                  ) ||
                  !form.getFieldState(
                    `travelPlans[${props.index}].joiningEvent`
                  )!.value
                }
                allowNull={true}
                format={value => value || null}
                options={config.availableJoinEventReasonList || []}
                getOptionLabel={(option: GenericCodeVo | string) => {
                  return typeof option === "string"
                    ? option
                    : option.description;
                }}
                style={{width: "100%"}}
                onChange={(
                  event: React.ChangeEvent<{}>,
                  value: GenericCodeVo
                ) => {
                  form.change(
                    `travelPlans[${props.index}].joinReason`,
                    value ? value.codeValue : null
                  );
                  form.change(
                    `travelPlans[${props.index}].joinReasonDescription`,
                    value && value.id ? value.description : null
                  );
                  form.change(
                    `travelPlans[${props.index}].event.joinReasonCode`,
                    value && value.codeValue ? value.codeValue : null
                  );
                  form.change(
                    `joinEvents[${props.index}].joinReasonCode`,
                    value && value.codeValue ? value.codeValue : null
                  );
                  form.change(
                    `joinEvents[${props.index}].joinReasonText`,
                    value && value.description ? value.description : null
                  );
                }}
                filterOptions={createFilterOptions({
                  ignoreAccents: true,
                  ignoreCase: true,
                  matchFrom: "any",
                  stringify: (option: GenericCodeVo) =>
                    option.description || ""
                })}
              />
            </Grid>
          )}
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel
              htmlFor={`travelPlans[${props.index}].reason`}
              required={
                !(
                  form &&
                  form.getFieldState(
                    `travelPlans[${props.index}].joiningEvent`
                  ) &&
                  form.getFieldState(
                    `travelPlans[${props.index}].joiningEvent`
                  )!.value
                )
              }
            >
              Reason For Travel
            </FormLabel>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].reason`}
              component={TextFieldWrapper}
              multiline
              fullWidth
              variant="outlined"
              margin="dense"
              maxLength={80}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel
              htmlFor={`travelPlans[${props.index}].destName`}
              required
            >
              Destination
            </FormLabel>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].destName`}
              component={ComboBoxWrapper}
              disabled={props.readonly}
              allowNull={true}
              format={value => value || null}
              options={config.availableCountryList || []}
              getOptionLabel={(option: CountryVo | string) => {
                if (typeof option === "string") {
                  return option;
                } else {
                  return option ? option.countryName : "";
                }
              }}
              style={{width: "100%"}}
              onChange={(event: React.ChangeEvent<{}>, value: CountryVo) => {
                form.change(
                  `travelPlans[${props.index}].dest`,
                  value ? value.id : null
                );
                form.change(
                  `travelPlans[${props.index}].destName`,
                  value ? value.countryName : null
                );
              }}
            />
          </Grid>
          <Grid
            container
            item
            xs={6}
            alignItems="center"
            justify="flex-start"
          />
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].city`}
              component={TextFieldWrapper}
              disabled={props.readonly}
              fullWidth
              id={`travelPlans[${props.index}].city`}
              label="Cities ..."
              variant="outlined"
              margin="dense"
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <Grid item className={classes.label}>
              <FormLabel htmlFor={`travelPlans[${props.index}].flightHour`}>
                Travel Time
              </FormLabel>
              <Tooltip
                title={
                  <React.Fragment>
                    exclusive of transit time
                  </React.Fragment>
                }
                placement="top"
                interactive
              >
                <IconButton>
                  <HelpOutline style={{color: "#bac6cc"}}/>
                </IconButton>
              </Tooltip>
            </Grid>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].flightHour`}
              component={TextFieldWrapper}
              fullWidth
              variant="outlined"
              margin="dense"
              type="number"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end"> Hours</InputAdornment>
                ),
                startAdornment: (
                  <IconButton>
                    <Timelapse/>
                  </IconButton>
                )
              }}
              format={formatAmount}
              formatOnBlur={true}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor="travelClass" required>
              Travel Entitlement
            </FormLabel>
          </Grid>
          <Grid item xs={6}>
            <Field
              name="travelClass"
              component={SelectFieldWrapper}
              formControlProps={{fullWidth: true}}
              native
              variant="outlined"
              margin="dense"
            >
              <option value=""/>
              {config && config.availableTravelEntitlements
                ? config.availableTravelEntitlements.map(item => {
                  return (
                    <option key={item} value={item}>
                      {item}
                    </option>
                  );
                })
                : null}
            </Field>
          </Grid>
          {hasAccessOfPrerelease(currentUser) &&
            <React.Fragment>
              <Grid container item xs={6} alignItems="center" justify="flex-start">
                <FormLabel htmlFor="hotelStar" required>
                  Hotel Star
                </FormLabel>
              </Grid>
              <Grid item xs={6}>
                <Field
                  name={`travelPlans[${props.index}].hotelStar`}
                  component={RatingWrapper}
                  formControlProps={{fullWidth: true}}
                  native
                  variant="outlined"
                  margin="dense"
                  onValueChange={(event: React.ChangeEvent<{}>, value: number) => {
                    form.change(
                      `travelPlans[${props.index}].hotelStar`,
                      value
                    );
                  }}
                >
                </Field>
                <div>({plan && plan.hotelStar ? plan.hotelStar : 0} stars)</div>
              </Grid>
            </React.Fragment>}
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <Grid item className={classes.label}>
              <FormLabel htmlFor="testinput" required>
                Contact Details
              </FormLabel>
            </Grid>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].contact`}
              component={TextFieldWrapper}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                startAdornment: (
                  <IconButton>
                    <PhoneRounded/>
                  </IconButton>
                )
              }}
            />
          </Grid>
        </Grid>
        <Typography variant="h6" color="textSecondary" component="p">
          Expenses
        </Typography>
        <Divider/>
        <Grid container spacing={2}>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor={`travelPlans[${props.index}].airFare`}>
              Travel Fare
            </FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  <Typography color="inherit">Airfares</Typography>
                  <h3>Broadband 1, 2 and 3</h3>
                  <span>All flights - Standard Economy Class.</span>
                  <br/>
                  <span>Premium economy is not allowed.</span>
                  <h3>Broadband 4</h3>
                  <span>Business Class for long-haul flights that are more than 8 hours</span>
                  <br/>
                  <span>Standard Economy Class for shorter flights.</span>
                  <h3>Directors</h3>
                  <span>Business Class</span>
                  <br/>
                  <h3>Trains/ferries</h3>
                  <span>All Staff Economy Class</span>
                  <p>
                    If fares for multiple destinations are included on a single ticket, include the full amount in
                    Destination 1.
                  </p>
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{color: "#bac6cc"}}/>
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].airFare`}
              component={TextFieldWrapper}
              format={formatAmount}
              formatOnBlur={true}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                    {props.currency || ""}
                  </InputAdornment>
                )
              }}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor={`travelPlans[${props.index}].hotelAndTax`}>
              Hotel
            </FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  <h3>Hotels</h3>
                  <span>
                    Standard Room at Three Star hotel
                  </span>
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{color: "#bac6cc"}}/>
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].hotelAndTax`}
              component={TextFieldWrapper}
              format={formatAmount}
              formatOnBlur={true}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                    {props.currency || ""}
                  </InputAdornment>
                )
              }}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor={`travelPlans[${props.index}].otherTravelFare`}>
              Additional transport
            </FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  <div></div>
                  <h3>May include</h3>
                  <span>Local Public transport</span>
                  <br/>
                  <span>Airport transfers</span>
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{color: "#bac6cc"}}/>
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].otherTravelFare`}
              component={TextFieldWrapper}
              format={formatAmount}
              formatOnBlur={true}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                     {props.currency || ""}
                  </InputAdornment>
                )
              }}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor={`travelPlans[${props.index}].entertainment`}>
              Entertainment (external parties)
            </FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  <h3>Entertainment</h3>
                  <span>Meals and entertainment costs incurred solely for internal staff events would not be reimbursed.</span>
                  <br/><br/>
                  <span>All business meal claims with customers must be reviewed and approved by BU Head and Group CFO or delegates.</span>
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{color: "#bac6cc"}}/>
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].entertainment`}
              component={TextFieldWrapper}
              format={formatAmount}
              formatOnBlur={true}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                     {props.currency || ""}
                  </InputAdornment>
                )
              }}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel
              htmlFor={`travelPlans[${props.index}].dailyRegularExpense`}
            >
              Total daily expenses
            </FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  Include the <strong>total sum</strong> of daily expenses for
                  the duration of the trip.
                  <p>
                    Refer to the{" "}
                    <a
                      href={TRAVEL_POLICY_URL}
                      target="_blank"
                      rel="noopener noreferrer"
                    >
                      daily expenses guide
                    </a>{" "}
                    based on destination country.
                  </p>
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{color: "#bac6cc"}}/>
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].dailyRegularExpense`}
              component={TextFieldWrapper}
              format={formatAmount}
              formatOnBlur={true}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                     {props.currency || ""}
                  </InputAdornment>
                )
              }}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor={`travelPlans[${props.index}].otherExpense`}>
              Other<sup>#</sup>
            </FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  <h3>May include</h3>
                  <span>Conference passes</span>
                  <br/>
                  <span>Training fees</span>
                  <br/>
                  <span>Please provide an explanation below</span>
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{color: "#bac6cc"}}/>
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].otherExpense`}
              component={TextFieldWrapper}
              format={formatAmount}
              formatOnBlur={true}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"}
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                     {props.currency || ""}
                  </InputAdornment>
                )
              }}
            />
          </Grid>
          <Grid container item xs={6} alignItems="center" justify="flex-start">
            <FormLabel htmlFor={`travelPlans[${props.index}].totalCost`}>
              {`Total destination ${props.index + 1}`}
            </FormLabel>
          </Grid>
          <Grid item xs={6}>
            <Field
              name={`travelPlans[${props.index}].totalCost`}
              component={TextFieldWrapper}
              disabled
              format={formatAmount}
              fullWidth
              variant="outlined"
              margin="dense"
              hiddenLabel
              inputProps={{
                style: {textAlign: "right"},
                readOnly: true
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                     {props.currency || ""}
                  </InputAdornment>
                )
              }}
            />
          </Grid>
        </Grid>
      </CardContent>
    </Card>
  );
};

export default memo(TravelPlan);
