import React from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Container, FormLabel, Grid, GridList, GridListTile, TextField} from "@material-ui/core";
import TravelPlan from "./TravelPlan";
import SectionTitle from "./SectionTitle";
import {TravelAndEntertainmentVo, TravelPlanVo} from "../../../services";
import {getStaffInfoDisplayName} from "../../../app/constants";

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
  button: {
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
  }
}));

interface ITravelPlansProps {
  plans: TravelPlanVo[];
  currency?: string;
  te: TravelAndEntertainmentVo;
}

const PlansSection: React.FC<ITravelPlansProps> = props => {
  const classes = useStyles();
  const { currency, plans, te } = props;
  const plansTotal = plans && plans.length > 0 ? plans.length : 0;
  const cols = plansTotal > 2 ? 3 : 2;
  const planWidth: {
    xs: 4 | 6 | 12;
    sm: 4 | 6 | 12;
    md: 4 | 6 | 12;
    xl: 4 | 6 | 12;
  } =
    plansTotal === 1
      ? { xs: 6, sm: 6, md: 6, xl: 6 }
      : { xs: 12, sm: 6, md: 4, xl: 4 };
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
              <TextField
                  fullWidth
                  inputProps={{
                    readOnly: true
                  }}
                  margin="dense"
                  variant="outlined"
                  value={te ? getStaffInfoDisplayName(te.coverDutyVo) : undefined}
              />
            </Grid>
          </Grid>
          {plans.map((plan, index) => {
            return (
              <Grid
                item
                xs={planWidth.xs}
                sm={planWidth.sm}
                md={planWidth.md}
                xl={planWidth.xl}
                key={"travelplan-" + index}
              >
                <TravelPlan
                  currency={currency}
                  index={index}
                  plan={plan}
                  removable={index > 0}
                  te={te}
                />
              </Grid>
            );
          })}
        </GridList>
      </Container>
    </div>
  );
};
export default PlansSection;
