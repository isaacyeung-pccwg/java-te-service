import React from "react";
import renderer from "react-test-renderer";
import BlueOutlinedButton from "../BlueOutlinedButton";

it("renders without crashing", () => {
  const component = renderer.create(
    <BlueOutlinedButton>test</BlueOutlinedButton>
  );
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
