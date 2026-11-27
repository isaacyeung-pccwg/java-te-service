import React from "react";
import renderer from "react-test-renderer";
import Loading from "../Loading";

it("renders without crashing", () => {
  const component = renderer.create(<Loading timeout={20} />);
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
