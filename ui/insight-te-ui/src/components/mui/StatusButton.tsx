import React, {memo} from "react";
import {Button} from "@material-ui/core";
import {STATUS_COLORS} from "../../app/constants";

interface IStatusButtonProps {
  backgroundColor: string;
  children: string;
}
const StatusButton = (props: IStatusButtonProps) => {
  const { backgroundColor, children } = props;
  const color = STATUS_COLORS[children.toLowerCase()];
  return <Button style={{ backgroundColor, color }}>{children}</Button>;
};
export default memo(StatusButton);
