import React, {Fragment, memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Container, Grid, Typography} from "@material-ui/core";
import SectionTitle from "./view/SectionTitle";
import {TRAVEL_POLICY_URL} from "../../app/constants";
import {FormSpy} from "react-final-form";
import {TravelAndEntertainmentVo} from "../../services/models";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    display: "flex",
    flexWrap: "wrap",
    width: "100%",
    paddingTop: theme.spacing(2),
    paddingBottom: theme.spacing(3),
    borderTop: "2px solid #c5c5c5"
  },
  formControl: {
    margin: theme.spacing(1),
    minWidth: 240
  },
  selectEmpty: {
    marginTop: theme.spacing(2)
  },
  sectionTitle: {
    color: "#464649"
  },
  rowOdd: {
    backgroundColor: "rgba(216,216,216,0.2)"
  }
}));

type NotesSectionProps = {
  te: TravelAndEntertainmentVo;
};

const NotesSection = (props: NotesSectionProps) => {
  const classes = useStyles();
  const {te} = props;

  return (
    <div className={classes.root}>
      <FormSpy
        subscription={{values: true}}
        render={props => {
          return (
            <Container maxWidth="xl">
              <Grid container spacing={3}>
                <Grid container item spacing={3} xs={12}>
                  <Grid item xs={12}>
                    <SectionTitle className={classes.sectionTitle}>
                      Entitlement Summary
                    </SectionTitle>
                  </Grid>
                  <Grid item xs={12}>
                    Please ensure you have read and complied with the{" "}
                    <a
                      href={TRAVEL_POLICY_URL}
                      target="_blank"
                      rel="noopener noreferrer"
                    >
                      HR Business Travel Policy
                    </a>
                  </Grid>
                  <Grid container item xs={12} sm={12} spacing={2}>
                    <Fragment>
                      <Grid item xs={3}></Grid>
                      <Grid item xs={3}>
                        Broadband 1, 2 and 3
                      </Grid>
                      <Grid item xs={3}>
                        Broadband 4
                      </Grid>
                      <Grid item xs={3}>
                        Executive and Non-Executive Directors
                      </Grid>
                    </Fragment>
                    <Fragment>
                      <Grid item xs={3} className={classes.rowOdd}>
                        <Typography
                          variant="body2"
                          style={{paddingLeft: 10}}
                        >
                          Flights
                        </Typography>
                      </Grid>
                      <Grid item xs={3} className={classes.rowOdd}>
                        All flights - Standard Economy Class. Premium economy is not allowed.
                      </Grid>
                      <Grid item xs={3} className={classes.rowOdd}>
                        Business Class for long-haul flights that are more than 8 hours (exclusive of transit time), Standard Economy Class for
                        shorter flights.
                      </Grid>
                      <Grid item xs={3} className={classes.rowOdd}>
                        Business Class
                      </Grid>
                    </Fragment>
                    <Fragment>
                      <Grid item xs={3}>
                        <Typography
                          variant="body2"
                          style={{paddingLeft: 10}}
                        >
                          Train/Ferries
                        </Typography>
                      </Grid>
                      <Grid item xs={3}>
                        Economy Class
                      </Grid>
                      <Grid item xs={3}>
                        Economy Class
                      </Grid>
                      <Grid item xs={3}>
                        Economy Class
                      </Grid>
                    </Fragment>
                    <Fragment>
                      <Grid item xs={3} className={classes.rowOdd}>
                        <Typography
                          variant="body2"
                          style={{paddingLeft: 10}}
                        >
                          Hotels
                        </Typography>
                      </Grid>
                      <Grid item xs={3} className={classes.rowOdd}>
                        Standard Room at Three Star hotel
                      </Grid>
                      <Grid item xs={3} className={classes.rowOdd}>
                        Standard Room at Three Star hotel
                      </Grid>
                      <Grid item xs={3} className={classes.rowOdd}>
                        Standard Room at Three Star hotel
                      </Grid>
                    </Fragment>
                  </Grid>
                  <Grid item xs={12} sm={12}>
                    <strong>
                      In-House Travel Agent (Club Travel) – Service Scope
                    </strong>
                    <ul>
                      <li>Booking of outbound flights from Hong Kong</li>
                      <li>Booking of hotels in Hong Kong</li>
                      <li>
                        Arrange business-related meetings and/or travel
                        arrangements e.g. incentive trips, incentive dinner,
                        booking of hotels in Hong Kong for conference, etc
                      </li>
                    </ul>
                    <strong>
                      Important information about hotel accommodation
                    </strong>
                    <ul>
                      <li>
                        Room Type is either standard room or the lowest class of hotel room type
                      </li>
                      <li>
                        For staff travelling to Hong Kong: Preferred hotel list should be used and booking through
                        Club Travel (refer to Section 2.2 of Business Travel Policy) For staff travelling to other
                        locations: Quotations by appointed travel agents or choose lower cost from at least 2 options.
                      </li>
                      <li>
                        Licensed service apartment (with proof) is allowed as far as the cost is cheaper than hotel
                        and practicable.
                      </li>
                    </ul>
                    <strong>
                      Local business transportation for international travel
                    </strong>
                    <ul>
                      <li>Public transportation & taxi between business locations is subject to the followings:
                        <ol>
                          <li>Overseas colleagues travelling in HK: No taxi claims from 7am - 10pm. Public transport is
                            encouraged.
                          </li>
                          <li>International travel in places other than HK: Taxi costs for overseas project must be
                            pre-approved by project leader assigned by respective BU Head.
                          </li>
                          <li>No reimbursement for car rental is allowed unless for non-local transportation i.e. Car
                            rental can be used only for cross-country/interstate/interprovincial transfer. There must be
                            business needs like guest pick up and its cost effectiveness must be justified. Prior
                            approval by management at SVP or above is needed.
                          </li>
                        </ol>
                      </li>
                      <li>Use of personal car:
                        <ol>
                          <li>No gas, parking or toll fee claims for personal own cars will be reimbursed, except for
                            the case if use of personal own car for business is allowed with specific prior approval
                            from management at SVP or above. Such exception is only expected for short trip or short
                            period of time for which no other means of public transportation is available.
                          </li>
                        </ol>
                      </li>
                    </ul>
                  </Grid>
                </Grid>
              </Grid>
            </Container>
          );
        }}
      />
    </div>
  );
};
export default memo(NotesSection);
