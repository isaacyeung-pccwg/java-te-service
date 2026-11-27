import React from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Container, Grid} from "@material-ui/core";
import Paper from "@material-ui/core/Paper";
import Table from "@material-ui/core/Table";
import TableRow from "@material-ui/core/TableRow";
import TableCell from "@material-ui/core/TableCell";
import TableHead from "@material-ui/core/TableHead";
import TableBody from "@material-ui/core/TableBody";
import TableContainer from "@material-ui/core/TableContainer";
import {EventLogVo, TravelAndEntertainmentVo} from "../../../services/models";
import EventLog from "./EventLog";
import SectionTitle from "../view/SectionTitle";
import CreateEventLog from "../CreateEventLog";
import {isTeStakeholder} from "../../../app/constants";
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
  resizeFont: {
    fontSize: 13 + "px !important"
  },
  sectionBreak: {
    paddingTop: 20,
    paddingBottom: 20,
    borderTop: "2px solid #c5c5c5"
  },
  table: {
    minWidth: 650
  },
  sectionTitle: {
    color: "#464649"
  },
  bold: {
    fontWeight: "bold",
    borderBottom: "2px solid black",
  }
}));

interface IEventLogSectionProps {
  te?: TravelAndEntertainmentVo;
  viewOnly: boolean;
}

const EventLogSection: React.FC<IEventLogSectionProps> = props => {
  const classes = useStyles();
  const {te, viewOnly} = props;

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
                Event Logs / Attachments
                {isTeStakeholder(te, currentUser) && !viewOnly && te?.id && <span style={{paddingLeft: 10}}><CreateEventLog teId={te.id} /></span>}
              </SectionTitle>
            </Grid>
          </Grid>
          <Grid container item spacing={0} xs={12}>
            {!te?.id && "Please save the T&E request before adding Event Log"}
            {te?.id && !!te?.eventLogVos?.length && <TableContainer component={Paper}
              style={{
                margin: "0 auto",
                height: 400,
                overflowY: "auto",
                position: "relative",
              }}
            >
              <Table
                className={classes.table}
                size="small"
                aria-label="a dense table"
                stickyHeader={true}
              >
                <TableHead>
                  <TableRow>
                    <TableCell align="left" className={classes.bold}>
                      No.
                    </TableCell>
                    <TableCell align="left" className={classes.bold}>
                      Create Date
                    </TableCell>
                    <TableCell align="left" className={classes.bold}>
                      Type
                    </TableCell>
                    <TableCell align="left" className={classes.bold}>
                      Description
                    </TableCell>
                    <TableCell align="left" className={classes.bold}>
                      File Attachment
                    </TableCell>
                    <TableCell align="left" className={classes.bold}>
                      Create User
                    </TableCell>
                  </TableRow>
                </TableHead>
                <TableBody>
                  {te?.eventLogVos?.map((log: EventLogVo, index: number) =>
                    <EventLog key={index} index={index} log={log} />)
                  }
                </TableBody>
              </Table>
            </TableContainer>}
            {!!(te?.eventLogVos?.length === 0) && <span>No event logs/attachments</span>}
          </Grid>
        </Grid>
      </Container>
    </div>
  );
};
export default EventLogSection;