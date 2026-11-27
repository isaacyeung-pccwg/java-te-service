import te, { initialState, setQueryParameters } from "../teSlice";

describe("te slice reducer", () => {
  it("should handle initial state", () => {
    expect(te(undefined, { type: "any" })).toEqual(initialState);
  });
  it("should handle setting query parameters", () => {
    expect(
      te(undefined, {
        type: setQueryParameters.type,
        payload: { searchType: 0, query: { x: "y" } }
      })
    ).toEqual({
      ...initialState,
      query: [
        {
          params: { searchType: 0, x: "y" },
          queryString: "?searchType=0&x=y",
          started: true,
          result: {}
        },
        ...initialState.query.slice(1)
      ]
    });
  });
});
