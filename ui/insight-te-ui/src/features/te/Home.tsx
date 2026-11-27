import React, {useEffect} from "react";
import Container from "@material-ui/core/Container";
import Grid from "@material-ui/core/Grid";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {AppBar, Toolbar, Typography} from "@material-ui/core";
import {Link} from "react-router-dom";
import RequestsFilterTabs from "./list/RequestsFilterTabs";
import {fetchAppConfig} from "./teSlice";
import {useDispatch} from "react-redux";
import BlueButton from "../../components/mui/BlueButton";
import {openNewWindow} from "../../app/constants";
import preval from 'preval.macro';

const buildDate = preval`module.exports = new Date().toString()`

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    flexGrow: 1
  },
  filtersSection: {
    marginTop: theme.spacing(3),
    marginBottom: theme.spacing(3)
  },
  link: {
    color: "white",
    textDecoration: "none",
    "&:hover": {
      textDecoration: "none",
      textDecorationColor: "white"
    },
    "&:focus": {
      textDecoration: "none",
      textDecorationColor: "white"
    },
    "&:active": {
      textDecoration: "none",
      textDecorationColor: "white"
    }
  },
  toolbar: theme.mixins.toolbar
}));

const Home: React.FC = () => {
  const classes = useStyles();
  const dispatch = useDispatch();

  useEffect(() => {
    dispatch(fetchAppConfig());
  });

  return (
    <div className="App">
      <AppBar position="fixed">
        <Toolbar>
          <Link className={classes.link} to="/">
            <Typography variant="h6">Travel &amp; Entertainment</Typography>
          </Link>
          <span style={{display: "none"}}>{buildDate}</span>
          <BlueButton
            style={{ marginLeft: "auto" }}
            onClick={() => openNewWindow(`new`, "New T&E Request")}
          >
            New TE Request
          </BlueButton>
        </Toolbar>
      </AppBar>
      <div className={classes.toolbar} />
      <Grid container spacing={0}>
        <Grid item xs={12} className={classes.filtersSection}>
          <Container maxWidth="xl">
            <RequestsFilterTabs />
          </Container>
        </Grid>
      </Grid>
    </div>
  );
};

export default Home;
