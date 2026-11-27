import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Container, FormLabel, Grid, TextField, Tooltip} from "@material-ui/core";
import SectionTitle from "./SectionTitle";
import {TravelAndEntertainmentVo} from "../../../services/models";
import Typography from "@material-ui/core/Typography";
import IconButton from "@material-ui/core/IconButton";
import {HelpOutline} from "@material-ui/icons";
import {hasAccessOfPrerelease, requireHotelJust} from "../../../app/constants";
import {useSelector} from "react-redux";
import {RootState} from "../../../app/rootReducer";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    display: "flex",
    flexWrap: "wrap",
    width: "100%",
    paddingTop: theme.spacing(2),
    paddingBottom: theme.spacing(2),
    borderTop: "2px solid #c5c5c5"
  },
  formControl: {
    minWidth: 240
  },
  textArea: {
    width: "100%",
    "&:focus": {
      outline: "none !important",
      border: "1px solid #660066",
      boxShadow: "0 0 5px #ba68c8"
    }
  },
  textRigt: {
    textAlign: "right"
  },
  sectionTitle: {
    color: "#464649"
  },
  groupApprovalSectionTitle: {
    color: "#660066",
    fontWeight: "bold",
  },
  groupApprovalTitle: {
    color: "#660066",
  },
  groupApproval: {
    backgroundColor: "rgb(239, 229, 239)",
    paddingTop: 20,
    paddingBottom: 20,
    border: "1px solid #660066",
    marginTop: 20,
    marginBottom: 20,
  },
}));

type JustificationSectionProps = {
  te: TravelAndEntertainmentVo;
};

const JustificationsSection = (props: JustificationSectionProps) => {
  const { te } = props;
  const classes = useStyles();

  const currentUser = useSelector(
    (state: RootState) => {
      return state.te.currentUser;
    }
  );

  return (
    <div className={classes.root}>
      <Container maxWidth="xl">
        <Grid container spacing={3}>
          <Grid container item spacing={0} xs={12}>
            <Grid item xs={12}>
              <SectionTitle className={classes.sectionTitle}>
                Justifications
              </SectionTitle>
            </Grid>
          </Grid>
          <Grid container item spacing={0} xs={12} sm={5}>
            <Grid item xs={12}>
              <FormLabel>Justification for Other Expenses<sup>#</sup></FormLabel>
            </Grid>
            <Grid item xs={12}>
              <TextField
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                multiline
                variant="outlined"
                value={te ? te.othrExpDesc : ""}
              />
            </Grid>
          </Grid>
          <Grid container item spacing={0} xs={12} sm={1} />
          <Grid container item spacing={0} xs={12} sm={5}>
            <Grid item xs={12}>
              <FormLabel>Additional Remarks</FormLabel>
            </Grid>
            <Grid item xs={12}>
              <TextField
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                multiline
                variant="outlined"
                value={te ? te.addRemark : ""}
              />
            </Grid>
          </Grid>
        </Grid>
      </Container>
      {hasAccessOfPrerelease(currentUser) && <Container maxWidth="xl" className={classes.groupApproval}>
          <Grid container spacing={3}>
            <Grid container item spacing={0} xs={12}>
              <Grid item xs={12}>
                <SectionTitle className={classes.groupApprovalSectionTitle}>
                  Group Approval Required
                  <Tooltip
                    title={
                      <React.Fragment>
                        <Typography color="inherit">Additional Transport</Typography>
                        <p>Traveller must seek prior approval by Group MD and Group CFO if:</p>
                        <ul>
                          <li>Upgrade the flight class</li>
                          <li>Upgrade the hotel room</li>
                          <li>Taxi for Local or Business Travel</li>
                          <li>Mileage (over 300km per day)</li>
                        </ul>
                      </React.Fragment>
                    }
                    placement="top"
                    interactive
                  >
                    <IconButton>
                      <HelpOutline style={{ color: "#660066" }} />
                    </IconButton>
                  </Tooltip>
                </SectionTitle>
              </Grid>
            </Grid>
            <Grid container item spacing={0} xs={12} sm={5}>
              <Grid item xs={12}>
                <FormLabel className={classes.groupApprovalTitle}>Travel Fare</FormLabel>
                <Tooltip
                  title={
                    <React.Fragment>
                      <Typography color="inherit">Travel Fare</Typography>
                      Justification for Business Travel - Business / First Class Request
                    </React.Fragment>
                  }
                  placement="top"
                  interactive
                >
                  <IconButton>
                    <HelpOutline style={{ color: "#660066" }} />
                  </IconButton>
                </Tooltip>
              </Grid>
              <Grid item xs={12}>
                <TextField
                  fullWidth
                  inputProps={{
                    readOnly: true
                  }}
                  margin="dense"
                  multiline
                  variant="outlined"
                  value={te ? te.travelFareJust : ""}
                />
              </Grid>
            </Grid>
            <Grid container item spacing={0} xs={12} sm={1} />
            <Grid container item spacing={0} xs={12} sm={5}>
              <Grid item xs={12}>
                <FormLabel className={classes.groupApprovalTitle} required={requireHotelJust(te)}>Hotel</FormLabel>
                <Tooltip
                  title={
                    <React.Fragment>
                      <Typography color="inherit">Hotel</Typography>
                      Justification for upgrade the hotel room
                    </React.Fragment>
                  }
                  placement="top"
                  interactive
                >
                  <IconButton>
                    <HelpOutline style={{ color: "#660066" }} />
                  </IconButton>
                </Tooltip>
              </Grid>
              <Grid item xs={12}>
                <TextField
                  fullWidth
                  inputProps={{
                    readOnly: true
                  }}
                  margin="dense"
                  multiline
                  variant="outlined"
                  value={te ? te.hotelJust : ""}
                />
              </Grid>
            </Grid>
            <Grid container item spacing={0} xs={12} sm={5}>
              <Grid item xs={12}>
                <FormLabel className={classes.groupApprovalTitle}>Additional Transport</FormLabel>
                <Tooltip
                  title={
                    <React.Fragment>
                      <Typography color="inherit">Additional Transport</Typography>
                      Justification for Taxi for Local or Business Travel and Mileage (over 300km per day)
                    </React.Fragment>
                  }
                  placement="top"
                  interactive
                >
                  <IconButton>
                    <HelpOutline style={{ color: "#660066" }} />
                  </IconButton>
                </Tooltip>
              </Grid>
              <Grid item xs={12}>
                <TextField
                  fullWidth
                  inputProps={{
                    readOnly: true
                  }}
                  margin="dense"
                  multiline
                  variant="outlined"
                  value={te ? te.addTptJust : ""}
                />
              </Grid>
            </Grid>
          </Grid>
        </Container>}
    </div>
  );
};

export default memo(JustificationsSection);
