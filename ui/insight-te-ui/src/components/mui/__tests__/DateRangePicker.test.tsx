import React from "react";
import renderer from "react-test-renderer";
import DateRangePicker from "../DateRangePicker";
import DateFnsUtils from "@date-io/date-fns";
import { MuiPickersUtilsProvider } from "@material-ui/pickers";

it("renders without crashing", () => {
  const component = renderer.create(
    <MuiPickersUtilsProvider utils={DateFnsUtils}>
      <DateRangePicker
        value={[new Date(), new Date()]}
        onChange={value => {
          //console.log(value);
        }}
      />
    </MuiPickersUtilsProvider>
  );
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
