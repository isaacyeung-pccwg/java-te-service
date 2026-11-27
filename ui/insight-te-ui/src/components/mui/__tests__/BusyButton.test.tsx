import React from "react";
import renderer from "react-test-renderer";
import BusyButton from "../BusyButton";

it("renders without crashing", () => {
  const component = renderer.create(<BusyButton busy={false}>test</BusyButton>);
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();

  tree!.props.busy = true;
  tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
