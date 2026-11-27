import React from "react";
import renderer from "react-test-renderer";
import GreyButton from "../GreyButton";

it("renders without crashing", () => {
  const component = renderer.create(<GreyButton>test</GreyButton>);
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
