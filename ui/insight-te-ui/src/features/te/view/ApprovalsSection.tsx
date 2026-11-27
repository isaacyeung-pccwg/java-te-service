import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Container, FormLabel, Grid, InputAdornment, Paper, TextField, Tooltip, Typography} from "@material-ui/core";
import SectionTitle from "./SectionTitle";
import {TravelAndEntertainmentVo} from "../../../services";
import ApproverList from "./ApproverList";
import {GenericCodeVo} from "../../../services/models";
import {
  DEFAULT_CURRENCY_LOCALE,
  hasAccessOfAnyGroup,
  hasAccessOfPrerelease,
  REMINDER_ENTERTAINMENT,
  TE_STATUS
} from "../../../app/constants";
import {useSelector} from "react-redux";
import {RootState} from "../../../app/rootReducer";
import IconButton from "@material-ui/core/IconButton";
import {HelpOutline} from "@material-ui/icons";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    display: "flex",
    flexWrap: "wrap",
    width: "100%",
    paddingTop: theme.spacing(2),
    marginBottom: theme.spacing(5),
    borderTop: "2px solid #c5c5c5"
  },
  warningBox: {
    width: "80%",
    margin: "0 auto",
    padding: 10
  },
  sectionTitle: {
    color: "#464649"
  },
  holdReason: {
    width: "100%"
  },
  holdReasonHeader: {
    fontSize: "80%"
  },
  warningBoxContainer: {
    padding: 5,
  }
}));

type ApprovalsSectionProps = {
  currency?: string;
  te: TravelAndEntertainmentVo;
};
const ApprovalsSection = (props: ApprovalsSectionProps) => {
  const classes = useStyles();
  const { currency, te } = props;
  const balance = te.balance || 0;
  const relatedTotal = te.relatedTEs
    ? te.relatedTEs.reduce((previous, current) => {
        return (
          previous +
          (current.status && current.status.codeValue !== TE_STATUS.cancelled && current.status.codeValue !== TE_STATUS.denied
            ? current.balance || 0
            : 0)
        );
      }, 0)
    : 0;
  const approvedRelatedTotal = te.relatedTEs
    ? te.relatedTEs.reduce((previous, current) => {
        return (
          previous +
          (current.status && current.status.codeValue === TE_STATUS.approved
            ? current.balance || 0
            : 0)
        );
      }, 0)
    : 0;
  const grandTotal = te.masterTE
    ? (te.masterTE.balance || 0) + approvedRelatedTotal
    : (te.balance || 0) + approvedRelatedTotal;

  const {
    currentUser,
    smts
  } = useSelector((state: RootState) => {
    return { ...state.te.config, currentUser: state.te.currentUser };
  });    

  const isSMT = !!smts && !!te?.requesterVo?.loginName && smts.includes(te?.requesterVo?.loginName);

  /*const reminderText = isSMT ?
  "It is optional for SMT members to select a functional approver." :
  "Only SMT members may select Marc Halbfinger as functional approver. However, ALL T&Es will be directed to CEO approver.";*/
  
  const reminderText = isSMT ?
    "It is optional for SMT members to select a functional approver." :
    "Only SMT members may select CEO as functional approver.";

  return (
      <React.Fragment>
        <div className={classes.root}>
          <Container maxWidth="xl">
            <Grid container spacing={3}>
              <Grid container item sm={12} md={5}>
                <Grid container item spacing={3} xs={12}>
                  <Grid item xs={12}>
                    <SectionTitle>
                      Totals
                    </SectionTitle>
                  </Grid>
                </Grid>
                <Grid container item xs={6} alignItems="center">
                  <FormLabel htmlFor="totalBalance">Total Balance</FormLabel>
                </Grid>
                <Grid item xs={6}>
                  <TextField
                      InputProps={{
                        readOnly: true,
                        style: { textAlign: "right" },
                        endAdornment: (
                            <InputAdornment position="end"> {currency || ""}</InputAdornment>
                        )
                      }}
                      margin="dense"
                      variant="outlined"
                      value={balance.toLocaleString(DEFAULT_CURRENCY_LOCALE, {
                        minimumFractionDigits: 2
                      })}
                  />
                </Grid>
                <Grid container item xs={6} alignItems="center">
                  <FormLabel htmlFor="sumOfAdditional">
                    Sum of Additional T&amp;Es
                  </FormLabel>
                  <Tooltip
                    title={
                      <React.Fragment>
                        Sum of Approved Additional T&amp;Es (Excluded cancelled and denied T&amp;Es)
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
                  <TextField
                      name="sumOfAdditional"
                      InputProps={{
                        readOnly: true,
                        style: { textAlign: "right" },
                        endAdornment: (
                            <InputAdornment position="end"> {currency || ""}</InputAdornment>
                        )
                      }}
                      margin="dense"
                      variant="outlined"
                      value={relatedTotal.toLocaleString(DEFAULT_CURRENCY_LOCALE, {
                        minimumFractionDigits: 2
                      })}
                  />
                </Grid>
                <Grid container item xs={6} alignItems="center">
                  <FormLabel htmlFor="grandTotal">Grand Total</FormLabel>
                  <Tooltip
                    title={
                      <React.Fragment>
                        Sum of Approved Master and Additional T&E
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
                  <TextField
                      name="grandTotal"
                      InputProps={{
                        readOnly: true,
                        style: { textAlign: "right" },
                        endAdornment: (
                            <InputAdornment position="end"> {currency || ""}</InputAdornment>
                        )
                      }}
                      margin="dense"
                      variant="outlined"
                      value={grandTotal.toLocaleString(DEFAULT_CURRENCY_LOCALE, {
                        minimumFractionDigits: 2
                      })}
                  />
                </Grid>
              </Grid>
            </Grid>
          </Container>
        </div>
        <div className={classes.root}>
          <Container maxWidth="xl">
            <Grid container spacing={3}>
              <Grid container item xs={12}>
                <Grid item xs={12} className={classes.warningBoxContainer}>
                  <Paper className={classes.warningBox}>
                    <Typography
                      variant="body1"
                      align="left"
                      color="error"
                      component="p"
                    >
                      <span>***{reminderText}</span>
                    </Typography>
                  </Paper>
                </Grid>
                <Grid item xs={12} className={classes.warningBoxContainer}>
                  <Paper className={classes.warningBox}>
                    <Typography
                      variant="body1"
                      align="left"
                      color="error"
                      component="p"
                    >
					  <span>***All T&E involving business entertainment or meals with customer(s) must receive prior approval from both CEO and Finance delegate (who should be selected as the second functional approver).<br/>(Please refer to <a href="https://docs.google.com/spreadsheets/d/1Tc0Xm9ThgRZDURovX_C8D3J4SUDcXPaus8ZnEosbM5g/edit?gid=228241457#gid=228241457" target="_blank">BR PR and Payment Approver guideline</a> for Finance delegate selection)</span>
                    </Typography>
                  </Paper>
                </Grid>
              </Grid>
              <Grid container item xs={12} spacing={3}>
                <Grid container item xs={12}>
                  <SectionTitle className={classes.sectionTitle}>
                    Approvals
                  </SectionTitle>
                </Grid>
                <Grid container item xs={12}>
                  <ApproverList
                    approvers={te && te.approvers ? te.approvers : []}
                    holdReason={te.holdReason}
                    name="Approvers"
                  />
                </Grid>
                <Grid container item xs={12}>
                  <ApproverList
                      approvers={
                        te && te.salesApproverVo ? [te.salesApproverVo] : []
                      }
                      holdReason={te.holdReason}
                      name="Regional Sales Head"
                  />
                </Grid>
                <Grid container item xs={12}>
                  <ApproverList
                    approvers={te && te.ceoApproverVo ? [te.ceoApproverVo] : []}
                    holdReason={te.holdReason}
                    name="CEO Approval"
                  />
                </Grid>
                {hasAccessOfPrerelease(currentUser) && te.groupApproval && te.groupApproverVo && <Grid container item xs={12}>
                  <ApproverList
                    approvers={te && te.groupApproverVo ? [te.groupApproverVo] : []}
                    holdReason={te.holdReason}
                    name="Group Approval"
                  />
                </Grid>}
              </Grid>
            </Grid>
          </Container>
        </div>
      </React.Fragment>
  );
};

export default memo(ApprovalsSection);
