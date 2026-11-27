import React, {useMemo} from "react";
import clsx from "clsx";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Box, Container, FormLabel, Grid, GridList, GridListTile} from "@material-ui/core";
import AddIcon from "@material-ui/icons/Add";
import {Field, useForm} from "react-final-form";
import TravelPlan from "./TravelPlan";
import SectionTitle from "./SectionTitle";
import {StaffInfoVo, TravelPlanVo} from "../../../services";
import BlueLabelButton from "../../../components/mui/BlueLabelButton";
import {blue} from "@material-ui/core/colors";
import ComboBoxWrapper from "../../../components/form/ComboBoxWrapper";
import {getStaffInfoDisplayName} from "../../../app/constants";
import {createFilterOptions} from "@material-ui/lab";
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
    margin: theme.spacing(1),
    minWidth: 240
  },
  selectEmpty: {
    marginTop: theme.spacing(2)
  },
  addAnotherDestinationButton: {
    border: "none",
    color: "gray",
    fontSize: "1.5em",
    fontWeight: "bold",
    "&:hover": {
      color: blue[500],
      border: `1px solid ${blue[500]}`
    },
    margin: theme.spacing(1)
  },
  leftIcon: {
    marginRight: theme.spacing(1)
  },
  rightIcon: {
    marginLeft: theme.spacing(1)
  },
  iconSmall: {
    fontSize: 20
  },
  textAlignRight: {
    textAlign: "right"
  },
  sectionTitle: {
    color: "#464649"
  },
  alertContent: {
    width: "100%"
  }
}));

interface ITravelPlansProps {
  plans: TravelPlanVo[];
  currency?: string;
  readonly?: boolean;
}

const PlansSection: React.FC<ITravelPlansProps> = props => {
  const classes = useStyles();
  const { currency, plans, readonly } = props;
  const config = useSelector((state: RootState) => {
    return state.te.config;
  });

  const currentUser = useSelector((state: RootState) => {
    return state.te.currentUser;
  });

  const form = useForm();
  const AddTravelPlanButton = useMemo(
    () =>
      React.forwardRef((linkProps, ref) => (
        <Box className={classes.textAlignRight}>
          <BlueLabelButton
            variant="outlined"
            size="large"
            className={classes.addAnotherDestinationButton}
            fullWidth
            onClick={() => {
              form.mutators.addTravelPlan();
            }}
          >
            <AddIcon className={clsx(classes.leftIcon, classes.iconSmall)} />
            Add another destination
          </BlueLabelButton>
        </Box>
      )),
    [classes, form.mutators]
  );

  const cols = plans.length > 2 ? 3 : 2;

  return (
    <div className={classes.root}>
      <Container maxWidth="xl">
        <GridList cols={cols} cellHeight="auto" spacing={24}>
          <GridListTile key="Subheader" cols={cols} style={{ height: "auto" }}>
            <SectionTitle className={classes.sectionTitle}>
              Travel Plans
            </SectionTitle>
          </GridListTile>
          <Grid container item alignItems="center" xs={12}>
            <Grid item xs={6}>
              <FormLabel htmlFor="coverDutyName" required>
                Who will perform your regular duties for the duration of this
                travel period ?
              </FormLabel>
            </Grid>
            <Grid item xs={4}>
              <Field
                name="coverDutyName"
                id="coverDutyName"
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
                  form.change("coverDuty", value ? value.loginName : null);
                  form.change("coverDutyVo", value ? value : null);
                  form.change("coverDutyName", getStaffInfoDisplayName(value));
                }}
                options={config.allStaffs}
                filterOptions={createFilterOptions({
                  ignoreAccents: true,
                  ignoreCase: true,
                  matchFrom: "any",
                  stringify: (option: StaffInfoVo) =>
                    getStaffInfoDisplayName(option)
                })}
              />
            </Grid>
          </Grid>
          {plans.map((plan, index) => {
            return (
              <Grid
                item
                xs={12}
                sm={6}
                md={plans.length > 2 ? 4 : 6}
                xl={plans.length > 2 ? 4 : 6}
                key={"travelplan-" + index}
              >
                <TravelPlan
                  index={index}
                  plan={plan}
                  removable={index > 0}
                  currency={currency}
                  readonly={readonly}
                />
              </Grid>
            );
          })}
          {plans.length < 3 && (
            <Grid item xs={12} sm={6} md={4} xl={4} key={"travelplan-empty"}>
              <Container maxWidth="lg">
                <AddTravelPlanButton />
              </Container>
            </Grid>
          )}
        </GridList>
      </Container>
    </div>
  );
};
export default PlansSection;
