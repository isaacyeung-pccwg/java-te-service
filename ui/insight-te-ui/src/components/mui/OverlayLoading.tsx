import {fade, Theme, useTheme} from "@material-ui/core/styles";
import {CircularProgress} from "@material-ui/core";
import React from "react";

export const OverlayLoading = (props: { theme?: Theme }) => {
  const defaultTheme = useTheme();

  return (
    <div
      style={{
        display: "table",
        width: "100%",
        height: "100%",
        backgroundColor: fade(
          (props.theme || defaultTheme).palette.background.paper,
          0.7
        )
      }}
    >
      <div
        style={{
          display: "table-cell",
          width: "100%",
          height: "100%",
          verticalAlign: "middle",
          textAlign: "center"
        }}
      >
        <CircularProgress />
      </div>
    </div>
  );
};
