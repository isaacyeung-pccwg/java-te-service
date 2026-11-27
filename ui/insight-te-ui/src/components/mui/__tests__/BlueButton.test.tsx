import React from "react";
import renderer from "react-test-renderer";
import BlueButton from "../BlueButton";

it("renders without crashing", () => {
  const component = renderer.create(<BlueButton>test</BlueButton>);
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
