import React, {memo} from "react";
import {makeStyles, Theme} from "@material-ui/core/styles";
import {List, ListItem, ListItemText} from "@material-ui/core";

const useStyles = makeStyles((theme: Theme) => ({
  root: {
    width: "100%"
  },
  inline: {
    display: "inline"
  }
}));

type ErrorsListProps = {
  errors?: { [key: string]: string };
};

type KeyFactory = (previousKey: string, currentKey: string) => string;

function flatten(
  ob: { [key: string]: any },
  keyFactory: KeyFactory | null = null
): { [key: string]: any } {
  if (keyFactory === null) {
    keyFactory = (previousKey, currentKey) => previousKey + "." + currentKey;
  }
  const toReturn: { [key: string]: string } = {};
  for (const i in ob) {
    if (!ob.hasOwnProperty(i)) {
      continue;
    }
    if (typeof ob[i] === "object") {
      const flatObject = flatten(ob[i]);
      for (const x in flatObject) {
        if (!flatObject.hasOwnProperty(x)) {
          continue;
        }
        toReturn[keyFactory(i, x)] = flatObject[x];
      }
    } else {
      toReturn[i] = ob[i];
    }
  }
  return toReturn;
}

const ErrorsList = (props: ErrorsListProps) => {
  const classes = useStyles();
  const errors = props.errors ? flatten(props.errors) : {};
  return (
    <List className={classes.root}>
      {Object.entries(errors).map(entry => {
        return (
          <ListItem alignItems="flex-start" disableGutters key={entry[0]}>
            <ListItemText primary={entry[1] || ""} />
          </ListItem>
        );
      })}
    </List>
  );
};

export default memo(ErrorsList);
