import React, {memo} from "react";

interface ILabelProps {
  text: string;
  backgroundColor: string;
  textColor: string;
  fontSize: string;
}
const Label = (props: ILabelProps) => {
  const styles = {
    color: props.textColor,
    backgroundColor: props.backgroundColor,
    fontSize: props.fontSize,
    fontWeight: "bold" as "bold"
  };
  return <span style={styles}>{props.text}</span>;
};
export default memo(Label);
