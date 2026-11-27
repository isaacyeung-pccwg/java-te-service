import React, {memo} from "react";
import Label from "./Label";
import {STATUS_COLORS} from "../../app/constants";
import {GenericCodeVo} from "../../services/models";

interface IStatusLabelProps {
  status?: GenericCodeVo;
}
const StatusLabel = (props: IStatusLabelProps) => {
  const { status } = props;
  const color =
    STATUS_COLORS[
      status && status.codeValue ? status.codeValue.toLowerCase() : ""
    ];

  return (
    <Label
      backgroundColor="transparent"
      fontSize="1em"
      textColor={color}
      text={status && status.description ? status.description : ""}
    />
  );
};
export default memo(StatusLabel);
