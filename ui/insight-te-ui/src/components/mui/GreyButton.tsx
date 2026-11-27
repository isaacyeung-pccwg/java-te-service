import {withStyles} from "@material-ui/core/styles";
import {Button} from "@material-ui/core";
import {memo} from "react";

const GreyButton = withStyles(theme => ({
  root: {
    color: theme.palette.getContrastText("#f5f5f5"),
    backgroundColor: "#f5f5f5",
    "&:hover": {
      backgroundColor: "grey"
    }
  }
}))(Button);

export default memo(GreyButton);
