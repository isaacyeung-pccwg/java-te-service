import React, {memo} from "react";
import Select from "@material-ui/core/Select";
import FormControl, {FormControlProps} from "@material-ui/core/FormControl";
import InputLabel from "@material-ui/core/InputLabel";
import FormHelperText from "@material-ui/core/FormHelperText";
import {FieldRenderProps} from "react-final-form";

interface MultiSelectFieldWrapperProps
  extends FieldRenderProps<string[], HTMLElement> {
  label?: string;
  formControlProps?: FormControlProps;
  onChange?: (
    event: React.ChangeEvent<{
      name?: string | undefined;
      value: unknown;
    }>,
    child: React.ReactNode
  ) => void;
}

const MultiSelectFieldWrapper: React.SFC<MultiSelectFieldWrapperProps> = ({
  input: { name, value, ...restInput },
  meta,
  label,
  formControlProps,
  onChange,
  ...rest
}) => {
  if (!Array.isArray(value)) {
    value = [];
  }
  const showError =
    ((meta.submitError && !meta.dirtySinceLastSubmit) || meta.error) &&
    meta.touched;

  return (
    <FormControl {...formControlProps} error={showError}>
      {label ? <InputLabel htmlFor={name}>{label}</InputLabel> : null}
      <Select
        {...rest}
        {...restInput}
        name={name}
        onChange={onChange}
        value={value}
        multiple
      />
      {showError && (
        <FormHelperText>{meta.error || meta.submitError}</FormHelperText>
      )}
    </FormControl>
  );
};

export default memo(MultiSelectFieldWrapper);
