import React, {memo} from "react";
import Select from "@material-ui/core/Select";
import FormControl, {FormControlProps} from "@material-ui/core/FormControl";
import InputLabel from "@material-ui/core/InputLabel";
import FormHelperText from "@material-ui/core/FormHelperText";
import {FieldRenderProps} from "react-final-form";
import ReactDOM from "react-dom";

interface SelectFieldWrapperProps
  extends FieldRenderProps<string, HTMLElement> {
  label?: string;
  formControlProps?: FormControlProps;
}

const SelectFieldWrapper: React.SFC<SelectFieldWrapperProps> = ({
  input: { name, value, ...restInput },
  meta,
  label,
  formControlProps,
  ...rest
}) => {
  const [labelWidth, setLabelWidth] = React.useState(0);
  const labelRef = React.useRef(null);
  React.useEffect(() => {
    const labelNode = ReactDOM.findDOMNode(
      labelRef.current
    ) as HTMLLabelElement;
    setLabelWidth(labelNode != null ? labelNode.offsetWidth : 0);
  }, []);

  const showError =
    ((meta.submitError && !meta.dirtySinceLastSubmit) || meta.error) &&
    meta.touched;

  return (
    <FormControl {...formControlProps} error={showError}>
      {label ? (
        <InputLabel htmlFor={name} ref={labelRef}>
          {label}
        </InputLabel>
      ) : null}
      <Select
        {...rest}
        {...restInput}
        name={name}
        value={value}
        labelWidth={labelWidth}
      />
      {showError && (
        <FormHelperText>{meta.error || meta.submitError}</FormHelperText>
      )}
    </FormControl>
  );
};

export default memo(SelectFieldWrapper);
