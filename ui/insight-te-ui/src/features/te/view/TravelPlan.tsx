import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Checkbox, FormLabel, Grid, InputAdornment, TextField, Tooltip} from "@material-ui/core";
import Card from "@material-ui/core/Card";
import CardHeader from "@material-ui/core/CardHeader";
import CardContent from "@material-ui/core/CardContent";
import Typography from "@material-ui/core/Typography";
import {red} from "@material-ui/core/colors";
import Divider from "@material-ui/core/Divider";
import {TravelAndEntertainmentVo, TravelPlanVo} from "../../../services";
import {formatAmount, formatDateRange, hasAccessOfPrerelease, TRAVEL_POLICY_URL} from "../../../app/constants";
import IconButton from "@material-ui/core/IconButton";
import {HelpOutline} from "@material-ui/icons";
import {Rating} from "@material-ui/lab";
import {useSelector} from "react-redux";
import {RootState} from "../../../app/rootReducer";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    display: "flex",
    flexWrap: "wrap"
  },
  formControl: {
    minWidth: 180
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
  te: TravelAndEntertainmentVo;
}

const TravelPlan: React.FC<ITravelPlanProps> = props => {
  const classes = useStyles();
  const { currency, plan, index, te } = props;
  const { labelGridWidth, fieldGridWidth } = {
    labelGridWidth: 6 as 6,
    fieldGridWidth: 6 as 6
  };

  const currentUser = useSelector(
    (state: RootState) => {
      return state.te.currentUser;
    }
  );

  return (
    <Card className={classes.card}>
      <CardHeader title={"Destination " + (index + 1)} />
      <CardContent>
        <Typography variant="h6" color="textSecondary" component="p">
          Details
        </Typography>
        <Grid container spacing={2}>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <Grid item className={classes.label}>
              <FormLabel required>Travel dates</FormLabel>
            </Grid>
          </Grid>
          <Grid container item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true
              }}
              margin="dense"
              variant="outlined"
              value={
                plan && plan.dateRange
                  ? `${formatDateRange(plan.dateRange[0])} - ${formatDateRange(
                      plan.dateRange[1]
                    )}`
                  : ""
              }
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="joiningEvent" required>
              Joining Event
            </FormLabel>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <Checkbox
              name="joiningEvent"
              checked={plan && plan.event !== undefined}
              readOnly
              value="Joining Event ?"
            />
          </Grid>
          {plan && plan.event && (
            <Grid
              container
              item
              xs={labelGridWidth}
              alignItems="center"
              justify="flex-start"
            >
              <FormLabel htmlFor="testinput" required>
                Event Name
              </FormLabel>
            </Grid>
          )}
          {plan && plan.event && (
            <Grid item xs={fieldGridWidth}>
              <TextField
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
                value={plan && plan.event ? plan.event.eventName : ""}
              />
            </Grid>
          )}
          {plan && plan.event && (
            <Grid
              container
              item
              xs={labelGridWidth}
              alignItems="center"
              justify="flex-start"
            >
              <FormLabel htmlFor="testinput" required>
                Join Reason
              </FormLabel>
            </Grid>
          )}
          {plan && plan.event && (
            <Grid item xs={fieldGridWidth}>
              <TextField
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
                value={plan && plan.event ? plan.event.joinReasonText : ""}
              />
            </Grid>
          )}
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput" required={!plan.event}>
              Reason For Travel
            </FormLabel>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true
              }}
              margin="dense"
              multiline
              variant="outlined"
              value={plan ? plan.reason : ""}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput" required>
              Country of Destination
            </FormLabel>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true
              }}
              margin="dense"
              variant="outlined"
              value={plan ? plan.destText : ""}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">City</FormLabel>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true
              }}
              margin="dense"
              variant="outlined"
              value={plan ? plan.cityName || "" : ""}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <Grid item className={classes.label}>
              <FormLabel htmlFor="testinput">Travel Time</FormLabel>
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
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true
              }}
              margin="dense"
              variant="outlined"
              value={plan ? plan.flightHour : "0"}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput" required>
              Travel Entitlement
            </FormLabel>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true
              }}
              margin="dense"
              variant="outlined"
              value={te.travelClass}
            />
          </Grid>
          {hasAccessOfPrerelease(currentUser) &&
          <React.Fragment>
            <Grid container item xs={6} alignItems="center" justify="flex-start">
              <FormLabel htmlFor="hotelStar" required>
                Hotel Star
              </FormLabel>
            </Grid>
            <Grid item xs={6}>
              <Rating
                name={`travelPlans[${props.index}].hotelStar`}
                precision={0.5}
                value={plan.hotelStar ? plan.hotelStar : 0}
              />
            </Grid>
          </React.Fragment>}
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <Grid item className={classes.label}>
              <FormLabel htmlFor="testinput" required>
                Contact Details
              </FormLabel>
            </Grid>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true
              }}
              margin="dense"
              variant="outlined"
              value={plan ? plan.contact : ""}
            />
          </Grid>
        </Grid>
        <br />
        <Typography variant="h6" color="textSecondary" component="p">
          Expenses
        </Typography>
        <Divider />
        <br />
        <Grid container spacing={2}>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">Travel Fare</FormLabel>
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
                <HelpOutline style={{ color: "#bac6cc" }} />
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true,
                style: { textAlign: "right" }
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">{currency || ""}</InputAdornment>
                )
              }}
              margin="dense"
              variant="outlined"
              value={formatAmount(plan ? plan.airFare : 0)}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">Hotel</FormLabel>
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
                <HelpOutline style={{ color: "#bac6cc" }} />
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true,
                style: { textAlign: "right" }
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">{currency || ""}</InputAdornment>
                )
              }}
              margin="dense"
              variant="outlined"
              value={formatAmount(plan ? plan.hotelAndTax : 0)}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">Additional transport</FormLabel>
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
                <HelpOutline style={{ color: "#bac6cc" }} />
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true,
                style: { textAlign: "right" }
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">{currency || ""}</InputAdornment>
                )
              }}
              margin="dense"
              variant="outlined"
              value={formatAmount(plan ? plan.otherTravelFare : 0)}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">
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
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true,
                style: { textAlign: "right" }
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">{currency || ""}</InputAdornment>
                )
              }}
              margin="dense"
              variant="outlined"
              value={formatAmount(plan ? plan.entertainment : 0)}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">Total daily expenses</FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  Include the <strong>total sum</strong> of daily expenses for
                  the duration of the trip. Refer to the{" "}
                  <a
                    href={TRAVEL_POLICY_URL}
                    target="_blank"
                    rel="noopener noreferrer"
                  >
                    daily expenses guide
                  </a>{" "}
                  based on destination country.
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{ color: "#bac6cc" }} />
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true,
                style: { textAlign: "right" }
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">{currency || ""}</InputAdornment>
                )
              }}
              margin="dense"
              variant="outlined"
              value={formatAmount(plan ? plan.dailyRegularExpense : 0)}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">Other<sup>#</sup></FormLabel>
            <Tooltip
              title={
                <React.Fragment>
                  <h3>May include</h3>
                  <span>Conference passes</span>
                  <br />
                  <span>Training fees</span>
                  <br />
                  <span>Please provide an explanation below</span>
                </React.Fragment>
              }
              placement="top"
              interactive
            >
              <IconButton>
                <HelpOutline style={{ color: "#bac6cc" }} />
              </IconButton>
            </Tooltip>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true,
                style: { textAlign: "right" }
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">{currency || ""}</InputAdornment>
                )
              }}
              margin="dense"
              variant="outlined"
              value={formatAmount(plan ? plan.otherExpense : 0)}
            />
          </Grid>
          <Grid
            container
            item
            xs={labelGridWidth}
            alignItems="center"
            justify="flex-start"
          >
            <FormLabel htmlFor="testinput">{`Total destination ${index +
              1}`}</FormLabel>
          </Grid>
          <Grid item xs={fieldGridWidth}>
            <TextField
              fullWidth
              inputProps={{
                readOnly: true,
                style: { textAlign: "right" }
              }}
              InputProps={{
                endAdornment: (
                  <InputAdornment position="end">{currency || ""}</InputAdornment>
                )
              }}
              margin="dense"
              variant="outlined"
              value={formatAmount(plan ? plan.totalCost : 0)}
            />
          </Grid>
        </Grid>
      </CardContent>
    </Card>
  );
};

export default memo(TravelPlan);
