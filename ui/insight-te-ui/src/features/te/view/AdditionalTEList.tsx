import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {List, ListItem} from "@material-ui/core";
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
    textDecoration: "none"
  }
}));

type AdditionalTEListProps = {
  tes: RelatedTravelAndEntertainmentVo[];
};
const AdditionalTEList = (props: AdditionalTEListProps) => {
  const classes = useStyles();
  return (
    <List className={classes.root}>
      {props.tes.map(te => (
        <ListItem
          alignItems="flex-start"
          disableGutters
          key={te.id}
          onClick={() => openNewWindow(`te/${te.id}`, te.refNo || "")}
          style={{ cursor: "pointer" }}
        >
          {te.refNo}
        </ListItem>
      ))}
    </List>
  );
};

export default memo(AdditionalTEList);
