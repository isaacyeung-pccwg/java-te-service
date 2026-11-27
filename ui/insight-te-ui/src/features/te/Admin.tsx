import React, {memo} from "react";
import {useDispatch, useSelector} from "react-redux";
import BlueButton from "../../components/mui/BlueButton";
import {clearCache} from "./teSlice";
import {AppBar, Toolbar, Typography} from "@material-ui/core";
import Grid from "@material-ui/core/Grid";
import Container from "@material-ui/core/Container";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {hasAccessOfAllTab} from "../../app/constants";
import {RootState} from "../../app/rootReducer";
import preval from 'preval.macro';
import DateFnsUtils from "@date-io/date-fns";

const buildDate = preval`module.exports = new Date().toString()`

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    flexGrow: 1,
  },
  filtersSection: {
    marginTop: theme.spacing(3),
    marginBottom: theme.spacing(3),
  },
  link: {
    color: "white",
    textDecoration: "none",
    "&:hover": {
      textDecoration: "none",
      textDecorationColor: "white",
    },
    "&:focus": {
      textDecoration: "none",
      textDecorationColor: "white",
    },
    "&:active": {
      textDecoration: "none",
      textDecorationColor: "white",
    },
  },
  toolbar: theme.mixins.toolbar,
}));

const Admin: React.FC = () => {
  const classes = useStyles();
  const dispatch = useDispatch();
  const currentUser = useSelector((state: RootState) => {
    return state.te.currentUser;
  });
  const DateUtils = new DateFnsUtils();

  return (
    <div className="App">
      <AppBar position="fixed">
        <Toolbar>
          <Typography variant="h6">Travel & Entertainment - Admin</Typography>
        </Toolbar>
      </AppBar>
      <div className={classes.toolbar}></div>
      <Grid container spacing={0}>
        <Grid item xs={12} className={classes.filtersSection}>
          <Container maxWidth="xl">
            Build Date: {buildDate}
          </Container>
        </Grid>
        <Grid item xs={12}>
          <Container maxWidth="xl">
            Current User: {currentUser?.loginName}
          </Container>
        </Grid>
        <Grid item xs={12}>
          <Container maxWidth="xl">
            Current User Group: {currentUser?.groups?.map(g => <div>{g.id}</div>)}
          </Container>
        </Grid>
        <Grid item xs={12} className={classes.filtersSection}>
          { hasAccessOfAllTab(currentUser) && <Container maxWidth="xl">
            <BlueButton
              onClick={() => dispatch(clearCache())}
            >
              Clear Cache
            </BlueButton>
          </Container>}
        </Grid>
      </Grid>

    </div>
  );
};

export default memo(Admin);