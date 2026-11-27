import React, {memo} from "react";
import FormControl, {FormControlProps} from "@material-ui/core/FormControl";
import FormHelperText from "@material-ui/core/FormHelperText";
import {FieldRenderProps} from "react-final-form";
import DateRangePicker from "../mui/DateRangePicker";

interface DateRangePickerWrapperProps
  extends FieldRenderProps<Date[], HTMLElement> {
  dateFormat?: string;
  formControlProps?: FormControlProps;
  onChange?: (value: Date[]) => void;
}

const DateRangePickerWrapper: React.SFC<DateRangePickerWrapperProps> = ({
  input: { name, value, ...restInput },
  meta,
  dateFormat,
  formControlProps,
  onChange,
  ...rest
}) => {
  const showError =
    ((meta.submitError && !meta.dirtySinceLastSubmit) || meta.error) &&
    meta.touched;
  return (
    <FormControl {...formControlProps} error={showError}>
      <DateRangePicker
        {...rest}
        {...restInput}
        format={dateFormat}
        name={name}
        onChange={value => {
          if (onChange) onChange(value);
        }}
        value={value}
      />
      {showError && (
        <FormHelperText>{meta.error || meta.submitError}</FormHelperText>
      )}
    </FormControl>
  );
};

export default memo(DateRangePickerWrapper);
