import React, {memo} from "react";
import FormControl, {FormControlProps} from "@material-ui/core/FormControl";
import InputLabel from "@material-ui/core/InputLabel";
import FormHelperText from "@material-ui/core/FormHelperText";
import {FieldRenderProps} from "react-final-form";
import {TextareaAutosize} from "@material-ui/core";

interface TextareaFieldWrapperProps
  extends FieldRenderProps<string, HTMLTextAreaElement> {
  label?: string;
  formControlProps?: FormControlProps;
}

const TextareaFieldWrapper: React.SFC<TextareaFieldWrapperProps> = ({
  input: { name, value, onBlur, onFocus, ...restInput },
  meta,
  label,
  formControlProps,
  ...rest
}) => {
  const showError =
    ((meta.submitError && !meta.dirtySinceLastSubmit) || meta.error) &&
    meta.touched;

  return (
    <FormControl {...formControlProps} error={showError}>
      {label ? <InputLabel htmlFor={name}>{label}</InputLabel> : null}
      <TextareaAutosize
        {...rest}
        {...restInput}
        name={name}
        value={value}
        onBlur={(event: React.FocusEvent<HTMLTextAreaElement>) => {
          onBlur(event as React.FocusEvent<HTMLTextAreaElement>);
        }}
        onFocus={(event: React.FocusEvent<HTMLTextAreaElement>) => {
          onFocus(event as React.FocusEvent<HTMLTextAreaElement>);
        }}
      />
      {showError && (
        <FormHelperText>{meta.error || meta.submitError}</FormHelperText>
      )}
    </FormControl>
  );
};

export default memo(TextareaFieldWrapper);
