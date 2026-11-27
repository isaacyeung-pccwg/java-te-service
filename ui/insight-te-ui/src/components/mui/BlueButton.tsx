import {withStyles} from "@material-ui/core/styles";
import {Button} from "@material-ui/core";
import {blue} from "@material-ui/core/colors";
import {memo} from "react";

const BlueButton = withStyles(theme => ({
  root: {
    color: theme.palette.getContrastText(blue[500]),
    backgroundColor: blue[500],
    "&:hover": {
      backgroundColor: blue[700]
    }
  }
}))(Button);

export default memo(BlueButton);
