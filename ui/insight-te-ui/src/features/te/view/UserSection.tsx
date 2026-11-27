import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import "../../../bootstrap-grid.min.css";
import {formatDateTime, getStaffInfoDisplayName, hasAccessOfPrerelease} from "../../../app/constants";
import {Container, FormLabel, Grid, Paper, TextField} from "@material-ui/core";
import {StaffInfoVo, TravelAndEntertainmentVo} from "../../../services";
import RelatedlTEList from "./RelatedlTEList";
import SectionTitle from "./SectionTitle";
import StatusBackgroundLabel from "../../../components/mui/StatusBackgroundLabel";
import {useSelector} from "react-redux";
import {RootState} from "../../../app/rootReducer";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    width: "100%",
    paddingTop: theme.spacing(2),
    paddingBottom: theme.spacing(2)
  },
  formControl: {
    margin: theme.spacing(1),
    minWidth: 320
  },
  selectEmpty: {
    marginTop: theme.spacing(2)
  },
  textRight: {
    textAlign: "right"
  },
  padding2: {
    paddingTop: theme.spacing(2)
  },
  marginTop2: {
    marginTop: theme.spacing(2)
  },
  sectionTitle: {
    color: "#464649"
  },
  groupApprovalReminder: {
    margin: 10,
    padding: 20,
    fontSize: "120%",
    color: "white",
    backgroundColor: "red",
  },
}));

type UserSectionProps = {
  te: TravelAndEntertainmentVo;
  requesterOptions?: StaffInfoVo[];
};

const UserSection = (props: UserSectionProps) => {
  const classes = useStyles();
  const { te } = props;

  const currentUser = useSelector(
    (state: RootState) => {
      return state.te.currentUser;
    }
  );

  return (
    <div className={classes.root}>
      <Container maxWidth="xl">
        <Grid container spacing={2}>
          <Grid container item xs={12} key={te.id}>
            <Grid item xs={4}>
              Request Date: {formatDateTime(te.reqDate)}
            </Grid>
            <Grid item xs={4} />
            <Grid item xs={1} />
            <Grid item xs={1} />
            <Grid item xs={2} />
          </Grid>
        </Grid>
        {te.masterTE && (
          <RelatedlTEList title="Master T&E" tes={[te.masterTE]} />
        )}
        {te.relatedTEs && te.relatedTEs.length > 0 && (
          <RelatedlTEList
            title="Additional T&amp;Es"
            tes={te.relatedTEs.filter(t => t.id !== te.id)}
          />
        )}
        <Grid container item xs={12} alignItems="center">
          <h2>{te.otrefNo}</h2>
          <StatusBackgroundLabel
            status={te.formStatusVo}
            style={{ marginLeft: "20px" }}
          />
        </Grid>
        <Grid container spacing={2}>
          <Grid container item xs={12} alignItems="center">
            <SectionTitle className={classes.sectionTitle}>
              Requester details
            </SectionTitle>
          </Grid>
        </Grid>
        <div className="container-fluid">
          <div className="row">
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="requester">Name</FormLabel>
            </div>
            <div className="col-6  col-md-2">
              <TextField
                name="requester"
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
                value={getStaffInfoDisplayName(te.requesterVo)}
              />
            </div>
            <div className="col-6 col-md-1" />
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="position">Position</FormLabel>
            </div>
            <div className="col-6 col-md-2">
              <TextField
                name="position"
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
                value={
                  te.requesterVo && te.requesterVo.titleText
                    ? te.requesterVo.titleText
                    : ""
                }
              />
            </div>
            <div className="col-6 col-md-1" />
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="office">Office Location</FormLabel>
            </div>
            <div className="col-6 col-md-2">
              <TextField
                name="office"
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
                value={
                  te.requesterVo && te.requesterVo.officeLocationText
                    ? te.requesterVo.officeLocationText
                    : ""
                }
              />
            </div>
            <div className="col-6 col-md-1" />
          </div>
          <div className="row">
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="department">Department</FormLabel>
            </div>
            <div className="col-6 col-md-2">
              <TextField
                name="department"
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
                value={
                  te.requesterVo && te.requesterVo.departmentText
                    ? te.requesterVo.departmentText
                    : ""
                }
              />
            </div>
            <div className="col-6 col-md-1" />
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="company">Company</FormLabel>
            </div>
            <div className="col-6 col-md-6">
              <TextField
                name="company"
                fullWidth
                inputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
                value={
                  te.requesterVo && te.requesterVo.companyText
                    ? te.requesterVo.companyText
                    : ""
                }
              />
            </div>
            <div className="col-6 col-md-1" />
          </div>
        </div>
      </Container>
    </div>
  );
};

export default memo(UserSection);
