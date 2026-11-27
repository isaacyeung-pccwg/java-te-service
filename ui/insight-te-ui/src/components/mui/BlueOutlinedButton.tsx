import {withStyles} from "@material-ui/core/styles";
import {Button} from "@material-ui/core";
import {blue} from "@material-ui/core/colors";
import {memo} from "react";

const BlueOutlinedButton = withStyles(theme => ({
  root: {
    border: `1px solid ${blue[500]}`,
    color: blue[500],
    fontWeight: "bold"
  }
}))(Button);

export default memo(BlueOutlinedButton);
