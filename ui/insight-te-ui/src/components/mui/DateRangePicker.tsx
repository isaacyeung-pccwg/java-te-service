import React, {memo, useContext, useEffect, useState} from "react";
import {DatePicker, DatePickerProps, MuiPickersContext} from "@material-ui/pickers";
import {useStyles as dayStyles} from "@material-ui/pickers/views/Calendar/Day";
import clsx from "clsx";
import {MaterialUiPickersDate} from "@material-ui/pickers/typings/date";

type DateRangePickerProps = {
  value?: Date[];
  onChange: (value: Date[]) => void;
  labelFunc?: (dates: Date[], invalidLabel: string) => string;
} & Omit<DatePickerProps, "onChange" | "value">;

const DateRangePicker = (props: DateRangePickerProps) => {
  const {
    value,
    onChange,
    labelFunc,
    format,
    emptyLabel,
    autoOk,
    onClose,
    ...others
  } = props;

  const classes = dayStyles();
  const [isOpen, setIsOpen] = useState(false);

  const [begin, setBegin] = useState(
    value && value[0]
      ? typeof value[0] === "string"
        ? new Date(value[0])
        : value[0]
      : null
  );
  const [end, setEnd] = useState(
    value && value[1]
      ? typeof value[1] === "string"
        ? new Date(value[1])
        : value[1]
      : null
  );
  const [hover, setHover] = useState<MaterialUiPickersDate>();
  const utils = useContext(MuiPickersContext);

  useEffect(() => {
    if (
      value === undefined ||
      (value[0] === undefined && value[1] === undefined)
    ) {
      setBegin(null);
      setEnd(null);
    }
  }, [value]);

  const min =
    begin && end
      ? Math.min(begin.getTime(), end.getTime())
      : begin && hover
      ? Math.min(begin.getTime(), hover.getTime())
      : end && hover
      ? Math.min(end.getTime(), hover.getTime())
      : undefined;
  const max =
    begin && end
      ? Math.max(begin.getTime(), end.getTime())
      : begin && hover
      ? Math.max(begin.getTime(), hover.getTime())
      : end && hover
      ? Math.max(end.getTime(), hover.getTime())
      : undefined;

  const renderDay = (
    day: MaterialUiPickersDate,
    selectedDate: MaterialUiPickersDate,
    dayInCurrentMonth: boolean,
    dayComponent: JSX.Element
  ) => {
    return React.cloneElement(dayComponent, {
      onClick: (e: MouseEvent) => {
        e.stopPropagation();
        if (!begin) setBegin(day);
        else if (!end) {
          setEnd(day);
          if (autoOk) {
            onChange([begin, day as Date].sort());
            setIsOpen(false);
          }
        } else {
          setBegin(day);
          setEnd(null);
        }
      },
      onMouseEnter: (e: MouseEvent) => {
        if (day) {
          setHover(day);
        }
      },
      className: clsx(classes.day, {
        [classes.hidden]: dayComponent.props.hidden,
        [classes.current]: dayComponent.props.current,
        [classes.dayDisabled]: dayComponent.props.disabled,
        [classes.daySelected]:
          day &&
          min &&
          day.getTime() >= min &&
          (day && max && day.getTime() <= max)
      })
    });
  };

  const formatDate = (date: MaterialUiPickersDate) => {
    return utils ? utils.format(date, format || utils.dateFormat) : null;
  };

  return (
    <DatePicker
      {...others}
      open={isOpen}
      onOpen={() => setIsOpen(true)}
      onClose={() => {
        onChange([begin as Date, end as Date].sort());
        if (onClose) onClose();
        setIsOpen(false);
      }}
      value={begin}
      renderDay={renderDay}
      onChange={date => {}}
      labelFunc={(date, invalid) => {
        const range = [begin as Date, end as Date];
        range.sort((a: Date, b: Date) => {
          if (a && b) {
            return a.getTime() - b.getTime();
          } else {
            return 0;
          }
        });
        return labelFunc
          ? labelFunc([begin as Date, end as Date].sort(), invalid)
          : date && begin && end
          ? `${formatDate(range[0])} - ${formatDate(range[1])}`
          : emptyLabel || "";
      }}
    />
  );
};

export default memo(DateRangePicker);
