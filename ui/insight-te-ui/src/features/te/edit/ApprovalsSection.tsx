import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Container, FormLabel, Grid, InputAdornment, Paper, Tooltip, Typography} from "@material-ui/core";
import SectionTitle from "./SectionTitle";
import {Field, useForm} from "react-final-form";
import TextFieldWrapper from "../../../components/form/TextFieldWrapper";
import {ApproverVo, SalesApproverVo, TravelAndEntertainmentVo} from "../../../services/models";
import {
  formatAmount,
  getAvailableApproversPromise, getAvailableSalesHeadPromise,
  getStaffInfoDisplayName,
  hasAccessOfAnyGroup,
  REMINDER_ENTERTAINMENT
} from "../../../app/constants";
import ComboBoxWrapper from "../../../components/form/ComboBoxWrapper";
import {createFilterOptions} from "@material-ui/lab";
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
    borderTop: "2px solid #a1a1a1"
  },
  warningBox: {
    width: "80%",
    margin: "0 auto",
    padding: 10
  }
}));

const ApprovalsSection = (props: { currency?: string; readonly?: boolean; values?: TravelAndEntertainmentVo }) => {
  const classes = useStyles();
  const form = useForm();
  const { currency, readonly, values } = props;

  const {
    currentUser,
    availableSalesHeadList,
    availableApproverList,
    smts
  } = useSelector((state: RootState) => {
    return { ...state.te.config, currentUser: state.te.currentUser };
  });

  const isSMT = !!smts && !!values?.requesterVo?.loginName && smts.includes(values?.requesterVo?.loginName);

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
                  <Field
                    name="totalBalance"
                    component={TextFieldWrapper}
                    format={formatAmount}
                    margin="dense"
                    hiddenLabel
                    InputProps={{
                      style: { textAlign: "right" },
                      readOnly: true,
                      endAdornment: (
                        <InputAdornment position="end"> {currency || ""}</InputAdornment>
                      )
                    }}
                    variant="outlined"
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
                  <Field
                    name="sumOfAdditional"
                    component={TextFieldWrapper}
                    format={formatAmount}
                    margin="dense"
                    hiddenLabel
                    InputProps={{
                      style: { textAlign: "right" },
                      readOnly: true,
                      endAdornment: (
                        <InputAdornment position="end"> {currency || ""}</InputAdornment>
                      )
                    }}
                    variant="outlined"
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
                  <Field
                    name="grandTotal"
                    component={TextFieldWrapper}
                    format={formatAmount}
                    margin="dense"
                    hiddenLabel
                    InputProps={{
                      style: { textAlign: "right" },
                      readOnly: true,
                      endAdornment: (
                        <InputAdornment position="end"> {currency || ""}</InputAdornment>
                      )
                    }}
                    variant="outlined"
                  />
                </Grid>
              </Grid>
            </Grid>
          </Container>
        </div>
        <div className={classes.root}>
          <Container maxWidth="xl">
            <Grid container spacing={3}>
              <Grid container item sm={12} md={4}>
                <Grid container item spacing={3} xs={12}>
                  <Grid item xs={12}>
                    <SectionTitle>
                      Approvals
                    </SectionTitle>
                  </Grid>
                </Grid>
                <Grid container item spacing={0} xs={12} justify="center">
                  <Grid container item xs={6} alignItems="center">
                    <FormLabel htmlFor="approvers[0].name" required={!isSMT}>
                      Approver 1
                    </FormLabel>
                  </Grid>
                  <Grid item xs={6}>
                    <Field
                      name="approvers[0].name"
                      component={ComboBoxWrapper}
                      disabled={readonly}
                      allowNull={true}
                      format={value => value || null}
                      optionsPromise={() =>
                        getAvailableApproversPromise(
                          availableApproverList,
                          currentUser,
                          form.getState().values
                        )
                      }
                      getOptionLabel={(option: ApproverVo | string) => {
                        if (typeof option === "string") {
                          return option;
                        } else {
                          return getStaffInfoDisplayName(option);
                        }
                      }}
                      style={{ width: "100%" }}
                      onChange={(
                        event: React.ChangeEvent<{}>,
                        value: ApproverVo
                      ) => {
                        if (value) {
                          form.change("approvers[0]", value);
                          form.change(
                            "approvers[0].name",
                            getStaffInfoDisplayName(value)
                          );
                        } else {
                          form.change("approvers[0].name", null);
                          form.change("approvers[0]", null);
                        }
                      }}
                      filterOptions={createFilterOptions({
                        ignoreAccents: true,
                        ignoreCase: true,
                        matchFrom: "any",
                        stringify: (option: ApproverVo) =>
                          getStaffInfoDisplayName(option)
                      })}
                    />
                  </Grid>
                  <Grid container item xs={6} alignItems="center">
                    <FormLabel htmlFor="approvers[1].name">Approver 2</FormLabel>
                  </Grid>
                  <Grid item xs={6}>
                    <Field
                      name="approvers[1].name"
                      component={ComboBoxWrapper}
                      disabled={readonly}
                      allowNull={true}
                      format={value => value || null}
                      optionsPromise={() =>
                        getAvailableApproversPromise(
                          availableApproverList,
                          currentUser,
                          form.getState().values
                        )
                      }
                      getOptionLabel={(option: ApproverVo | string) => {
                        if (typeof option === "string") {
                          return option;
                        } else {
                          return getStaffInfoDisplayName(option);
                        }
                      }}
                      style={{ width: "100%" }}
                      onChange={(
                        event: React.ChangeEvent<{}>,
                        value: ApproverVo
                      ) => {
                        if (value) {
                          form.change("approvers[1]", value);
                          form.change(
                            "approvers[1].name",
                            getStaffInfoDisplayName(value)
                          );
                        } else {
                          form.change("approvers[1].name", null);
                          form.change("approvers[1]", null);
                        }
                      }}
                      filterOptions={createFilterOptions({
                        ignoreAccents: true,
                        ignoreCase: true,
                        matchFrom: "any",
                        stringify: (option: ApproverVo) =>
                          getStaffInfoDisplayName(option)
                      })}
                    />
                  </Grid>
                </Grid>
                {!isSMT &&
                <Grid container item spacing={0} xs={12} justify="center">
                  <Grid container item xs={6} alignItems="center">
                    <FormLabel required>Regional Sales Head</FormLabel>
                  </Grid>
                  <Grid item xs={6}>
                    <Field
                      name="salesApproverName"
                      component={ComboBoxWrapper}
                      disabled={readonly}
                      allowNull={true}
                      format={value => value || null}
                      optionsPromise={() =>
                        getAvailableSalesHeadPromise(
                          availableSalesHeadList,
                          currentUser,
                          form.getState().values
                        )
                      }
                      getOptionLabel={(option: SalesApproverVo | string) => {
                        if (typeof option === "string") {
                          return option;
                        } else {
                          return getStaffInfoDisplayName(option);
                        }
                      }}
                      style={{ width: "100%" }}
                      onChange={(
                        event: React.ChangeEvent<{}>,
                        value: SalesApproverVo
                      ) => {
                        form.change(
                          "salesApprover",
                          value ? value.loginName : null
                        );
                        form.change("salesApproverVo", value ? value : null);
                        form.change(
                          "salesApproverName",
                          getStaffInfoDisplayName(value)
                        );
                      }}
                      filterOptions={createFilterOptions({
                        ignoreAccents: true,
                        ignoreCase: true,
                        matchFrom: "any",
                        stringify: (option: SalesApproverVo) =>
                          getStaffInfoDisplayName(option)
                      })}
                    />
                  </Grid>
                </Grid>}
                <Grid container item spacing={0} xs={12} justify="center">
                  <Grid container item xs={6} alignItems="center">
                    <FormLabel>CEO Approval</FormLabel>
                  </Grid>
                  <Grid item xs={6}>
                    <Field
                      name="ceoApproverName"
                      component={TextFieldWrapper}
                      disabled
                      fullWidth
                      inputProps={{
                        readOnly: true
                      }}
                      margin="dense"
                      variant="outlined"
                    />
                  </Grid>
                </Grid>
              </Grid>
              <Grid container item sm={12} md={8}>
                <Grid item xs={12} />
                <Grid item xs={12}>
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
                <Grid item xs={12}>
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
            </Grid>
          </Container>
        </div>
      </React.Fragment>
  );
};

export default memo(ApprovalsSection);
