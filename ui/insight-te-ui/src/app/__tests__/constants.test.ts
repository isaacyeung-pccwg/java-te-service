import {buildQueryStringFromFilters, getAvailableApprovers, hasAccessOfAnyGroup} from "../constants";
import {ApproverVo, CurrentUserVo} from "../../services/models";

it("complex filters can be serialized to a string", () => {
  expect(
    buildQueryStringFromFilters({ test: ["1", "2", "3"], single: "1" }, 1, 10)
  ).toBe("test=1&test=2&test=3&single=1&offset=0&limit=10");
});

it("access groups check is working properly", () => {
  const user = {
    groups: [
      {
        id: "A"
      },
      {
        id: "B"
      },
      {
        id: "C"
      }
    ]
  };

  expect(hasAccessOfAnyGroup(user, ["A"])).toBe(true);
  expect(hasAccessOfAnyGroup(user, ["A", "C"])).toBe(true);
  expect(hasAccessOfAnyGroup(user, ["A", "D"])).toBe(true);
  expect(hasAccessOfAnyGroup(user, ["D"])).toBe(false);
});

it("selected approvers will be removed from availale approvers list", () => {
  const approvers = [
    { loginName: "a" } as ApproverVo,
    { loginName: "b" } as ApproverVo,
    { loginName: "c" } as ApproverVo,
    { loginName: "d" } as ApproverVo,
    { loginName: "e" } as ApproverVo,
    { loginName: "f" } as ApproverVo
  ];
  const user = { loginName: "a" } as CurrentUserVo;
  const values = {
    approvers: [{ loginName: "b" } as ApproverVo]
  };

  expect(getAvailableApprovers(approvers, user, values)).toStrictEqual([
    { loginName: "c" },
    { loginName: "d" },
    { loginName: "e" },
    { loginName: "f" }
  ]);
});
