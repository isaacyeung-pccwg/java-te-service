import React, {memo} from "react";
import {FieldRenderProps} from "react-final-form";
import Rating from "@material-ui/lab/Rating";

type RatingWrapperProps = FieldRenderProps<
  any,
  HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement
  >;

const RatingWrapper: React.ComponentType<
  RatingWrapperProps & {
  onValueChange?: (
    event: React.ChangeEvent<{}>,
    value: any
  ) => void;
}
  > = ({
         input: { name, value, ...restInput },
         meta,
         onValueChange,
       }) => {

  return (
    <Rating
      name={name}
      precision={0.5}
      value={value}
      onChange={(event, value) => {
        if (onValueChange && event && value) {
          onValueChange(event, value)
        }
      }}
    />
  );
};

export default memo(RatingWrapper);
