import React, {memo} from "react";
import {FormControlProps} from "@material-ui/core/FormControl";
import {FieldRenderProps} from "react-final-form";
import Autocomplete from "@material-ui/lab/Autocomplete/Autocomplete";
import TextField from "@material-ui/core/TextField";
import {CircularProgress} from "@material-ui/core";

interface ComboBoxWrapperProps
  extends FieldRenderProps<string, HTMLDivElement> {
  label?: string;
  formControlProps?: FormControlProps;
  defaultValue?: any;
  options?: any[];
  getOptionLabel?: (option: any) => string;
  loading?: boolean;
  onChange?: (event: React.ChangeEvent<{}>, value: any) => void;
  optionsPromise?: () => Promise<any[]>;
  multiple?: boolean;
}

const ComboBoxWrapper: React.FC<ComboBoxWrapperProps> = ({
  input: { ...restInput },
  label,
  meta,
  defaultValue,
  options,
  getOptionLabel,
  formControlProps,
  onChange,
  optionsPromise,
  multiple,
  ...rest
}) => {
  const showError =
    ((meta.submitError && !meta.dirtySinceLastSubmit) || meta.error) &&
    meta.touched;

  const [open, setOpen] = React.useState(false);
  const [opts, setOpts] = React.useState<any[] | undefined>(options);
  const loading = open && !opts;

  React.useEffect(() => {
    if (!loading) {
      return undefined;
    }
    if (open && optionsPromise) {
      (async () => {
        const data = await optionsPromise();
        setOpts(data);
      })();
    }

    return () => {};
  }, [loading, open, optionsPromise]);

  React.useEffect(() => {
    if (options) {
      setOpts(options);
    }
    if (!open && optionsPromise) {
      setOpts(undefined);
    }
  }, [open, options, optionsPromise]);

  return (
    <Autocomplete
      {...rest}
      {...restInput}
      autoHighlight
      defaultValue={defaultValue}
      open={open}
      onOpen={evt => {
        setOpen(true);
      }}
      onClose={() => {
        setOpen(false);
      }}
      getOptionLabel={getOptionLabel}
      options={opts || []}
      loading={loading}
      renderInput={params => {
        return (
          <TextField
            {...params}
            InputProps={{
              ...params.InputProps,
              endAdornment: (
                <React.Fragment>
                  {loading ? (
                    <CircularProgress color="inherit" size={20} />
                  ) : null}
                  {params.InputProps.endAdornment}
                </React.Fragment>
              )
            }}
            helperText={showError ? meta.error || meta.submitError : undefined}
            error={showError}
            label={label}
            variant="outlined"
            fullWidth
            margin="dense"
          />
        );
      }}
      onChange={onChange}
      multiple={false}
    />
  );
};

export default memo(ComboBoxWrapper);
