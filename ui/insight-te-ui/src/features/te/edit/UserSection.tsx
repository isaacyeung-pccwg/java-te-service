import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import "../../../bootstrap-grid.min.css";
import {Container, FormLabel, Grid} from "@material-ui/core";
import SectionTitle from "./SectionTitle";
import {StaffInfoVo, TravelAndEntertainmentVo} from "../../../services";
import StatusBackgroundLabel from "../../../components/mui/StatusBackgroundLabel";
import ComboBoxWrapper from "../../../components/form/ComboBoxWrapper";
import {createFilterOptions} from "@material-ui/lab";
import {Field, useForm} from "react-final-form";
import {useSelector} from "react-redux";
import {RootState} from "../../../app/rootReducer";
import {getStaffInfoDisplayName} from "../../../app/constants";
import TextFieldWrapper from "../../../components/form/TextFieldWrapper";
import RelatedlTEList from "../view/RelatedlTEList";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    width: "100%",
    paddingTop: theme.spacing(2),
    paddingBottom: theme.spacing(2)
  },
  formControl: {
    margin: theme.spacing(1),
    minWidth: 240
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
  }
}));

type UserSectionProps = {
  te: TravelAndEntertainmentVo;
  readonly?: boolean;
};

const UserSection = (props: UserSectionProps) => {
  const classes = useStyles();
  const form = useForm();
  const { te, readonly } = props;
  const { config } = useSelector((state: RootState) => {
    return { ...state.te };
  });

  return (
    <div className={classes.root}>
      <Container maxWidth="xl">
        <Grid container spacing={2}>
          {te.masterTE && te.masterTE.id && (
            <RelatedlTEList title="Master T&E" tes={[te.masterTE]} />
          )}
          {te && te.otrefNo && (
            <Grid container item xs={12} alignItems="center">
              <h2>{te.otrefNo}</h2>
              <StatusBackgroundLabel
                status={te.formStatusVo}
                style={{ marginLeft: "20px" }}
              />
            </Grid>
          )}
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
              <Field
                name="requesterName"
                id="requesterName"
                component={ComboBoxWrapper}
                disabled={readonly}
                getOptionLabel={(option: StaffInfoVo | string) => {
                  if (typeof option === "string") {
                    return option;
                  } else {
                    return getStaffInfoDisplayName(option);
                  }
                }}
                allowNull={true}
                format={value => value || null}
                style={{ width: "100%" }}
                onChange={(
                  event: React.ChangeEvent<{}>,
                  value: StaffInfoVo
                ) => {
                  form.change("requester", value ? value.loginName : null);
                  form.change("requesterVo", value ? value : null);
                  form.change("requesterName", getStaffInfoDisplayName(value));
                  form.change("localCcy", value?.payCurr);
                }}
                options={config.allStaffs || []}
                filterOptions={createFilterOptions({
                  ignoreAccents: true,
                  ignoreCase: true,
                  matchFrom: "any",
                  stringify: (option: StaffInfoVo) =>
                    getStaffInfoDisplayName(option)
                })}
              />
            </div>
            <div className="col-6 col-md-1" />
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="requesterVo.titleText">Position</FormLabel>
            </div>
            <div className="col-6 col-md-2">
              <Field
                name="requesterVo.titleText"
                id="requesterVo.titleText"
                component={TextFieldWrapper}
                fullWidth
                InputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
              />
            </div>
            <div className="col-6 col-md-1" />
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="office">Office Location</FormLabel>
            </div>
            <div className="col-6 col-md-2">
              <Field
                name="requesterVo.officeLocationText"
                component={TextFieldWrapper}
                fullWidth
                InputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
              />
            </div>
            <div className="col-6 col-md-1" />
          </div>
          <div className="row">
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="department">Department</FormLabel>
            </div>
            <div className="col-6 col-md-2">
              <Field
                name="requesterVo.departmentText"
                component={TextFieldWrapper}
                fullWidth
                InputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
              />
            </div>
            <div className="col-6 col-md-1" />
            <div className="col-6 col-md-1 align-self-center">
              <FormLabel htmlFor="company">Company</FormLabel>
            </div>
            <div className="col-6 col-md-6">
              <Field
                name="requesterVo.companyText"
                component={TextFieldWrapper}
                fullWidth
                InputProps={{
                  readOnly: true
                }}
                margin="dense"
                variant="outlined"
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
