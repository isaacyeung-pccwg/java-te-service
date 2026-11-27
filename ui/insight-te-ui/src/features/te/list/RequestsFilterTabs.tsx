import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import Tabs from "@material-ui/core/Tabs";
import Tab from "@material-ui/core/Tab";
import Typography from "@material-ui/core/Typography";
import Box from "@material-ui/core/Box";
import ActionItemsTab from "./ActionItemsTab";
import MyRequestsTab from "./MyRequestsTab";
import IncomingRequestsTab from "./IncomingRequestsTab";
import AllUsersTab from "./AllUsersTab";
import {hasAccessOfAllTab, hasAccessOfIncomingTab, useReduxDispatch} from "../../../app/constants";
import {useSelector} from "react-redux";
import {RootState} from "../../../app/rootReducer";
import {fetchTEListByConditions} from "../teSlice";

function a11yProps(index: any) {
  return {
    id: `simple-tab-${index}`,
    "aria-controls": `simple-tabpanel-${index}`
  };
}

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    flexGrow: 1,
    backgroundColor: theme.palette.background.paper
  },
  panel: {
    border: "1px solid #ddd",
    borderTop: "none"
  },
  instructions: {
    textAlign: "center",
    marginTop: theme.spacing(4),
    marginBottom: theme.spacing(4)
  }
}));

const tabBorderColor = "#ddd";
const tabBackgroundColor = "white";
const tabTextColor = "black";
const tabSelectedBgColor = "white";
const tabSelectedTextColor = "black";

const useTabsStyles = makeStyles(() => ({
  indicator: {
    display: "none"
  },
  flexContainer: {
    borderBottomWidth: "1px",
    borderBottomStyle: "solid",
    borderBottomColor: tabBorderColor
  }
}));

const useTabStyles = makeStyles((theme: Theme) => {
  const defaultMinWidth = {
    md: 120
  };
  const bgColor = tabBackgroundColor;
  return {
    root: {
      opacity: 1,
      overflow: "initial",
      paddingLeft: theme.spacing(2),
      paddingRight: theme.spacing(2),
      borderTop: "none",
      borderLeft: "none",
      borderRight: "none",
      borderBottom: "none",
      borderTopLeftRadius: theme.spacing(1),
      borderTopRightRadius: theme.spacing(1),
      color: tabTextColor,
      backgroundColor: bgColor,
      fontSize: "1.25em",
      transition: "0s",
      [theme.breakpoints.up("md")]: {
        minWidth: defaultMinWidth.md
      },
      "&:before": {
        transition: "0.2s"
      },
      "&:not(:first-of-type)": {
        "&:before": {
          content: '" "',
          position: "absolute" as "absolute",
          left: 0,
          display: "block",
          height: 20,
          width: 1,
          zIndex: 1,
          marginTop: theme.spacing(0.5),
          backgroundColor: tabBackgroundColor
        }
      },
      "& + $selected:before": {
        opacity: 0
      },
      "&:hover": {
        "&:not($selected)": {
          backgroundColor: bgColor
        },
        "&::before": {
          opacity: 0
        },
        "& + $root:before": {
          opacity: 0
        }
      }
    },
    selected: {
      backgroundColor: tabSelectedBgColor,
      color: tabSelectedTextColor,
      "& + $root": {
        zIndex: 1
      },
      "& + $root:before": {
        opacity: 0
      },
      borderWidth: "1px",
      borderStyle: "solid",
      borderColor: tabBorderColor,
      borderBottom: "none",
      marginBottom: "-1px"
    },
    wrapper: {
      zIndex: 2,
      marginTop: theme.spacing(0.5),
      textTransform: "initial"
    }
  };
});

const RequestsFilterTabs = () => {
  const dispatch = useReduxDispatch();
  const classes = useStyles();
  const [value, setValue] = React.useState(0);
  const tabsStyles = useTabsStyles();
  const tabStyles = useTabStyles({
    disableRipple: true
  });

  const { currentUser, query } = useSelector((root: RootState) => {
    return root.te;
  });

  function handleChange(event: React.ChangeEvent<{}>, newValue: number) {
    setValue(newValue);
  }

  return (
    <div className={classes.root}>
      <Tabs classes={tabsStyles} value={value} onChange={handleChange}>
        <Tab classes={tabStyles} label="Action Items" {...a11yProps(0)} onClick={() => {
          dispatch(fetchTEListByConditions(0));
        }} />
        <Tab classes={tabStyles} label="My Requests" {...a11yProps(1)} />
        <Tab
          classes={tabStyles}
          label="Incoming Requests"
          {...a11yProps(2)}
          style={{
            display: hasAccessOfIncomingTab(currentUser) ? "block" : "none"
          }}
        />
        <Tab
          classes={tabStyles}
          label="All Users"
          {...a11yProps(3)}
          style={{
            display: hasAccessOfAllTab(currentUser) ? "block" : "none"
          }}
        />
      </Tabs>
      <Typography component="div" role="tabpanel" className={classes.panel}>
        <Box p={3} style={{ display: value === 0 ? "block" : "none" }}>
          <ActionItemsTab index={0} />
        </Box>
        <Box p={3} style={{ display: value === 1 ? "block" : "none" }}>
          {value === 1 ? <MyRequestsTab index={1} /> : null}
        </Box>
        {hasAccessOfIncomingTab(currentUser) && (
          <Box p={3} style={{ display: value === 2 ? "block" : "none" }}>
            {value === 2 ? <IncomingRequestsTab index={2} /> : null}
          </Box>
        )}
        {hasAccessOfAllTab(currentUser) && (
          <Box p={3} style={{ display: value === 3 ? "block" : "none" }}>
            {value === 3 ? <AllUsersTab index={3} /> : null}
          </Box>
        )}
      </Typography>
      {!query[1].started && (
        <Box
          component="div"
          className={classes.instructions}
          style={{ display: value === 1 ? "block" : "none" }}
        >
          <Typography variant="subtitle1" gutterBottom>
            Enter your search critera above and click Search.
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            Your can view all TEs submitted by you by clicking Search without
            selecting any critera. Please note this may take several minutes
          </Typography>
        </Box>
      )}
      {hasAccessOfIncomingTab(currentUser) && !query[2].started && (
        <Box
          component="div"
          className={classes.instructions}
          style={{ display: value === 2 ? "block" : "none" }}
        >
          <Typography variant="subtitle1" gutterBottom>
            Enter your search critera above and click Search.
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            Your can view all TEs submitted to you by clicking Search without
            selecting any critera. Please note this may take several minutes
          </Typography>
        </Box>
      )}
      {hasAccessOfAllTab(currentUser) && !query[3].started && (
        <Box
          component="div"
          className={classes.instructions}
          style={{ display: value === 3 ? "block" : "none" }}
        >
          <Typography variant="subtitle1" gutterBottom>
            Enter your search critera above and click Search.
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            Your can view all TEs by clicking Search without selecting any
            critera. Please note this may take several minutes
          </Typography>
        </Box>
      )}
    </div>
  );
};

export default memo(RequestsFilterTabs);
