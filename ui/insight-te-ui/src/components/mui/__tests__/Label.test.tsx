import React from "react";
import renderer from "react-test-renderer";
import HtmlTooltip from "../HtmlTooltip";

it("renders without crashing", () => {
  const component = renderer.create(
    <HtmlTooltip title="test">
      <p>test</p>
    </HtmlTooltip>
  );
  let tree = component.toJSON();
  expect(tree).toMatchSnapshot();
});
