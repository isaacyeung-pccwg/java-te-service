import React, {memo, useEffect} from "react";
import RequestsTable from "./RequestsTable";
import {Grid} from "@material-ui/core";
import {fetchTEListByConditions} from "../teSlice";
import {useReduxDispatch} from "../../../app/constants";

const ActionItemsTab = (props: { index: number }) => {
  const dispatch = useReduxDispatch();
  useEffect(() => {
    (() => {
      if (props.index === 0) {
        dispatch(fetchTEListByConditions(props.index));
      }
    })();
  }, [dispatch, props.index]);

  return (
    <Grid container spacing={2}>
      <Grid item xs={12}>
        <RequestsTable index={props.index} />
      </Grid>
    </Grid>
  );
};
export default memo(ActionItemsTab);
