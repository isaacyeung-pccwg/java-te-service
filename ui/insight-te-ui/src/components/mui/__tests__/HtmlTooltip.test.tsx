import React from "react";
import renderer from "react-test-renderer";
import Label from "../Label";

it("renders without crashing", () => {
  const component = renderer.create(
    <Label
      text="test"
      backgroundColor="red"
      fontSize="10px"
      textColor="black"
    />
  );
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
