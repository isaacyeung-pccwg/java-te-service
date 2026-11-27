import React from "react";
import renderer from "react-test-renderer";
import BlueLabelButton from "../BlueLabelButton";

it("renders without crashing", () => {
  const component = renderer.create(<BlueLabelButton>test</BlueLabelButton>);
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
