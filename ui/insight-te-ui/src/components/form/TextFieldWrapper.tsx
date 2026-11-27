import React, {memo} from "react";
import {FieldRenderProps} from "react-final-form";
import TextField from "@material-ui/core/TextField";

interface TextFieldWrapperProps extends FieldRenderProps<
  any,
  HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement
> {
  maxLength?: number,
};

const TextFieldWrapper: React.ComponentType<
  TextFieldWrapperProps & {
    onValueChange?: (
      event: React.ChangeEvent<HTMLInputElement>,
      value: any
    ) => void;
  }
> = ({
  input: { name, value, ...restInput },
  meta,
  onValueChange,
  maxLength,
  ...rest
}) => {
  const showError =
    ((meta.submitError && !meta.dirtySinceLastSubmit) || meta.error) &&
    meta.touched;

  const inputProps = maxLength ? {
    maxLength: maxLength,
    ...restInput
  } : {
    ...restInput
  }

  return (
    <TextField
      {...rest}
      name={name}
      helperText={showError ? meta.error || meta.submitError : undefined}
      error={showError}
      inputProps={{
        maxLength: maxLength,
        ...restInput
      }}
      onChange={e => {
        if (onValueChange) {
          onValueChange(
            e as React.ChangeEvent<HTMLInputElement>,
            e.currentTarget.value
          );
        }
      }}
      value={value}
    />
  );
};

export default memo(TextFieldWrapper);
