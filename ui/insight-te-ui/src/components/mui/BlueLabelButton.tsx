import {withStyles} from "@material-ui/core/styles";
import {Button} from "@material-ui/core";
import {blue} from "@material-ui/core/colors";
import {memo} from "react";

const BlueLabelButton = withStyles(theme => ({
  root: {
    border: "none",
    color: blue[500],
    fontWeight: "bold",
    "&:hover": {
      border: `1px solid ${blue[500]}`
    }
  }
}))(Button);

export default memo(BlueLabelButton);
