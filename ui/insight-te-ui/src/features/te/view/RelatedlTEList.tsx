import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {Grid} from "@material-ui/core";
import {RelatedTravelAndEntertainmentVo} from "../../../services";
import {openNewWindow} from "../../../app/constants";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    width: "100%"
  },
  inline: {
    display: "inline"
  },
  link: {
    color: "blue",
    cursor: "pointer",
    padding: 8,
    textDecoration: "none",
    "&:hover": {
      textDecoration: "underline",
      textDecorationColor: "blue"
    }
  }
}));

type RelatedlTEListProps = {
  title: string;
  tes: RelatedTravelAndEntertainmentVo[];
};
const RelatedlTEList = (props: RelatedlTEListProps) => {
  const classes = useStyles();
  const { title, tes } = props;
  return (
    <Grid container className={classes.root}>
      {tes && tes.length > 0
        ? tes.map((te, index) => (
            <Grid container item xs={12} key={te.id}>
              <Grid item xs={4} />
              <Grid item xs={4} />
              <Grid item xs={1} style={{ textAlign: "right" }}>
                {index === 0 ? title : ""}
              </Grid>
              <Grid item xs={1} style={{ textAlign: "right" }}>
                <span
                  className={classes.link}
                  onClick={() => openNewWindow(`te/${te.id}`, te.refNo || "")}
                >
                  {te.refNo}
                </span>
              </Grid>
              <Grid item xs={2}>
                {te.status ? te.status.description : ""}
              </Grid>
            </Grid>
          ))
        : null}
    </Grid>
  );
};

export default memo(RelatedlTEList);
