import DateFnsUtils from "@date-io/date-fns";
import {useDispatch} from "react-redux";
import {ReduxDispatch} from "./store";
import {QueryParameters} from "../@types";
import {
  ApiError,
  ApproverVo,
  CityVo,
  ConfigVo,
  CurrentUserVo,
  EventVo,
  HTTPQuery,
  SalesApproverVo,
  StaffInfoVo,
  TravelAndEntertainmentVo,
  TravelPlanVo
} from "../services";
import * as createCalculatorDecorator from "final-form-calculate";
import * as createFocusDecorator from "final-form-focus";
import {setIn, ValidationErrors} from "final-form";
import {cloneDeep} from "lodash";

export const UI_CONTEXT_ROOT = "/Insight-2.0-te-ui";
/*export const API_CONTEXT_ROOT =
  process.env.REACT_APP_MODE && process.env.REACT_APP_MODE === "local"
    ? "/Insight-2.0-te-api"
	: "/Insight-2.0-teapi";*/
export const API_CONTEXT_ROOT = "";
export const API_VERSION_PATH = "";
export const REST_PROXY_PATH = "/restful";
export const API_ENDPOINT =
  process.env.REACT_APP_MODE && process.env.REACT_APP_MODE === "local"
    ? `http://localhost:8080${API_CONTEXT_ROOT}`	
	: `${UI_CONTEXT_ROOT}${REST_PROXY_PATH}/app${API_CONTEXT_ROOT}${API_VERSION_PATH}`;	
export const INSIGHT_ENDPOINT = `${UI_CONTEXT_ROOT}${REST_PROXY_PATH}/esb`;
export const INSIGHT_CURRENT_USER_ENDPOINT = `${INSIGHT_ENDPOINT}/common-esb/user/currentUser`;
export const INSIGHT_TE_PRINT_ENDPOINT = `${API_ENDPOINT}/report`;
export const SESSION_REMAINING_SECONDS_HEADER_KEY = "SESSION_REMAINING_SECONDS";
export const SESSION_WARNING_THRESHOLD_SECONDS = 120;

export const useReduxDispatch = (): ReduxDispatch => {
  return useDispatch<ReduxDispatch>();
};

export const DEFAULT_LOCAL_CURRENCY = "HKD";

  export const TE_STATUS = {
  saved: "S",
  cancelled: "C",
  awaitingApproval: "W",
  approved: "A",
  denied: "D",
  onHold: "H",
  awaitingGroupApproval: "G",
};

export const TRAVEL_POLICY_URL =
  "https://consoleconnect.atlassian.net/wiki/spaces/Travel/pages/108724243/Group+Travel+Policy";

export const STATUS_COLORS: { [key: string]: string } = {
  c: "#000000",
  h: "#337ab7",
  d: "#FF0000",
  s: "#ffc107",
  v: "#21b5f2",
  vd: "#21b5f2",
  w: "#21b5f2",
  wf: "#21b5f2",
  wc: "#21b5f2",
  a: "#33cc33",
  wp: "#21b5f2",
  r: "#21b5f2",
  P: "#21b5f2",
  g: "#21b5f2",
  default: "#000000"
};

export const ACCESS_GROUPS = {
  TAB_INCOMING: ["OT", "TEGA", "RSH", "CEO"],
  TAB_ALL: ["FIN", "TEVO"]
};

//export const REMINDER_ENTERTAINMENT = "All business entertainment/meals with customer(s) must obtain prior approval from both Marc Halbfinger and Teresa Young. Please select Teresa Young as 2nd functional approver and Marc Halbfinger as CEO approver if TE involves business entertainment."
export const REMINDER_ENTERTAINMENT = "All T&E involving business entertainment or meals with customer(s) must receive prior approval from both CEO and Finance delegate (who should be selected as the second functional approver). \n"
+ "(Please refer to <a href=\"https://docs.google.com/spreadsheets/d/1Tc0Xm9ThgRZDURovX_C8D3J4SUDcXPaus8ZnEosbM5g/edit?gid=228241457#gid=228241457\">BR PR and Payment Approver guideline</a> for Finance delegate selection)"

export const DEFAULT_CURRENCY_LOCALE = "en";

export const DATE_FORMAT_TRAVEL_PLAN = "yyyy-MM-dd";

export const LOG_DOC_TYPE_DESC: { [key: string]: string } = {
  ATTACHMENT: "Attachment",
  ACTION: "Action",
  STATUS: "Status Change",
  HOLD_REASON: "Hold Reason",
  COMMENTS: "Comments",
};

export const hasAccessOfPrerelease = (user?: CurrentUserVo) => {
  if (!user) {
    return false;
  }
  return hasAccessOfAnyGroup(user, ["TEPR"]);
};

export const hasAccessOfAnyGroup = (
  user?: CurrentUserVo,
  groupIds?: string[]
) => {
  return !!(user?.groups?.find(g => groupIds?.includes(g.id!)));
};

export const hasAccessOfIncomingTab = (user?: CurrentUserVo) => {
  return user && hasAccessOfAnyGroup(user, ACCESS_GROUPS.TAB_INCOMING);
};

export const hasAccessOfAllTab = (user?: CurrentUserVo) => {
  return user && hasAccessOfAnyGroup(user, ACCESS_GROUPS.TAB_ALL);
};

export const hasAccessOfTe = (user?: CurrentUserVo, te?: TravelAndEntertainmentVo) => {
  if (user && user.loginName && te) {
    if (user.loginName === te.requester) {
      return true;
    }

    if (te.approvers) {
      const approver = te.approvers.find(
        (value, index, obj) => value.loginName === user.loginName
      );
      if (approver) {
        return true;
      }
    }

    if (te.salesApproverVo && user.loginName === te.salesApproverVo.loginName) {
      return true;
    }

    if (te.ceoApproverVo && user.loginName === te.ceoApproverVo.loginName) {
      return true;
    }

    if (te.formStatus === 'G' && user.groups && !!user.groups.filter(g => g.id === "TEGA").length) {
      return true;
    }
  }
  return false;
};

export const TE_ACTIONS: { [key: string]: string } = {
  create: "New Request",
  createSub: "New Sub Request",
  save: "Save",
  print: "Print",
  submit: "Submit",
  cancel: "Cancel",
  exit: "Exit",
  approve: "Approve",
  hold: "Hold",
  deny: "Deny"
};

export const parseNumberString = (
  str: string | number | null | undefined,
  defaultValue: number
) => {
  if (typeof(str) == "number") {
    return str;
  }
  if (str) {
    str = str.replace(/,/g, '');
    const num = parseFloat(str);
    return isNaN(num) ? defaultValue : num;
  } else {
    return defaultValue;
  }
};

export const getAvailableActions = (
  defaultActions?: string[],
  user?: CurrentUserVo,
  te?: TravelAndEntertainmentVo
): string[] => {
  let actions: string[] = defaultActions || [
    "createSub",
    "save",
    "update",
    "cancel",
    "submit",
    "print",
    "approve",
    "hold",
    "deny",
    "exit"
  ];

  if (te) {
    if (!te.id) {
      actions = actions.filter(
        a =>
          ["createSub", "cancel", "print", "approve", "hold", "deny", "submit"].indexOf(
            a
          ) < 0
      );
    } else {

      if (!hasAccessOfTe(user, te)) {
        return ["print", "exit"];
      }

      if (te.formStatus && te.formStatus === "W") {
        actions = actions.filter(
          a => ["createSub", "save", "submit"].indexOf(a) < 0
        );
      } else if (te.formStatus && te.formStatus === "A") {
        actions = actions.filter(
          a =>
            ["save", "submit", "cancel", "approve", "hold", "deny"].indexOf(a) <
            0
        );
      } else if (te.formStatus && te.formStatus === "C") {
        actions = actions.filter(
          a =>
            [
              "createSub",
              "save",
              "submit",
              "cancel",
              "approve",
              "hold",
              "deny"
            ].indexOf(a) < 0
        );
      } else if (te.formStatus && te.formStatus === "H") {
        actions = actions.filter(
          a => ["createSub", "save", "submit", "cancel", "hold"].indexOf(a) < 0
        );
      } else if (te.formStatus && te.formStatus === "S") {
        actions = actions.filter(
          a => ["createSub", "approve", "hold", "deny"].indexOf(a) < 0
        );
      } else if (te.formStatus && te.formStatus === "D") {
        actions = actions.filter(
          a =>
            [
              "createSub",
              "save",
              "submit",
              "cancel",
              "approve",
              "hold",
              "deny"
            ].indexOf(a) < 0
        );
      } else if (te.formStatus && te.formStatus === "G") {
        if (user && user.groups && !!user.groups.filter(g => g.id === "TEGA").length) {
          return ["approveByGroup", "denyByGroup", "print", "exit"];
        } else {
          return ["print", "exit"];
        }
      }

      if (user && user.loginName && user.loginName === te.requester &&
        te?.approvers?.filter(a => user.loginName === a.loginName).length === 0 &&
        te?.bucfo !== user.loginName &&
        te?.salesApproverVo?.loginName !== user.loginName &&
        te?.ceoApproverVo?.loginName !== user.loginName) {
        actions = actions.filter(
          a => ["approve", "hold", "deny"].indexOf(a) < 0
        );
      }

      let isPendingAppr = false;

      const approver = te?.approvers?.find(
        (value, index, obj) => value.loginName === user?.loginName
      );

      if (approver?.approvalStatus?.codeValue === "W" ||
        approver?.approvalStatus?.codeValue === "H") {
        isPendingAppr = true;
      }

      if (te?.salesApproverVo?.loginName === user?.loginName &&
          (te?.salesApproverVo?.approvalStatus?.codeValue === "W" ||
              te?.salesApproverVo?.approvalStatus?.codeValue === "H")) {
        isPendingAppr = true;
      }

      if (te?.ceoApproverVo?.loginName === user?.loginName &&
          (te?.ceoApproverVo?.approvalStatus?.codeValue === "W" ||
              te?.ceoApproverVo?.approvalStatus?.codeValue === "H")) {
        isPendingAppr = true;
      }

      if (
        user &&
        user.loginName &&
        te.approvers &&
        te.approvers.filter(a => user.loginName === a.loginName).length === 1
      ) {

        if (user.loginName !== te.requester) {
          actions = actions.filter(
            a =>
              ["createSub", "save", "update", "cancel", "submit"].indexOf(a) < 0
          );
        }

        const approver = te.approvers.find(
          (value, index, obj) => value.loginName === user.loginName
        );

        if (
          !isPendingAppr &&
          approver &&
          approver.approvalStatus &&
          approver.approvalStatus.codeValue &&
          (approver.approvalStatus.codeValue === "A" ||
            approver.approvalStatus.codeValue === "D" ||
            approver.approvalStatus.codeValue === "0")
        ) {
          actions = actions.filter(
            a => ["approve", "deny", "hold"].indexOf(a) < 0
          );
        }

        if (
          approver &&
          approver.approvalStatus &&
          approver.approvalStatus.codeValue &&
          approver.approvalStatus.codeValue === "H"
        ) {
          actions = actions.filter(a => ["hold"].indexOf(a) < 0);
        }
      }

      if (
        user &&
        user.loginName &&
        te.salesApproverVo &&
        te.salesApproverVo.loginName === user.loginName
      ) {
        if (user.loginName !== te.requester) {
          actions = actions.filter(
            a =>
              ["createSub", "save", "update", "cancel", "submit"].indexOf(a) < 0
          );
        }

        const approver = te.approvers?.find(
          (value, index, obj) => value.loginName === user.loginName
        );

        if (
          !isPendingAppr &&
          te.salesApproverVo &&
          !te.salesApproverVo.approvalStatus &&
          !approver?.approvalStatus) {
          actions = actions.filter(
            a => ["approve", "deny", "hold"].indexOf(a) < 0
          );
        }

        if (
          !isPendingAppr &&
          te.salesApproverVo &&
          te.salesApproverVo.approvalStatus &&
          (te.salesApproverVo.approvalStatus.codeValue === "A" ||
            te.salesApproverVo.approvalStatus.codeValue === "D" ||
            te.salesApproverVo.approvalStatus.codeValue === "0")
        ) {
          actions = actions.filter(
            a => ["approve", "deny", "hold"].indexOf(a) < 0
          );
        }

        if (
          te.salesApproverVo &&
          te.salesApproverVo.approvalStatus &&
          te.salesApproverVo.approvalStatus.codeValue === "H"
        ) {
          actions = actions.filter(a => ["hold"].indexOf(a) < 0);
        }
      }

      if (user && user.loginName && te.bucfo === user.loginName) {
        if (user.loginName !== te.requester) {
          actions = actions.filter(
            a =>
              ["createSub", "save", "update", "cancel", "submit"].indexOf(a) < 0
          );
        }
      }

      if (
        user &&
        user.loginName &&
        te.ceoApproverVo &&
        te.ceoApproverVo.loginName === user.loginName
      ) {
        if (user.loginName !== te.requester) {
          actions = actions.filter(
            a =>
              ["createSub", "save", "update", "cancel", "submit"].indexOf(a) < 0
          );
        }

        if (
          !isPendingAppr &&
          te.ceoApproverVo && !te.ceoApproverVo.approvalStatus) {
          actions = actions.filter(
            a => ["approve", "deny", "hold"].indexOf(a) < 0
          );
        }

        if (
          !isPendingAppr &&
          te.ceoApproverVo &&
          te.ceoApproverVo.approvalStatus &&
          (te.ceoApproverVo.approvalStatus.codeValue === "A" ||
            te.ceoApproverVo.approvalStatus.codeValue === "D" ||
            te.ceoApproverVo.approvalStatus.codeValue === "0")
        ) {
          actions = actions.filter(
            a => ["approve", "deny", "hold"].indexOf(a) < 0
          );
        }

        if (
          te.ceoApproverVo &&
          te.ceoApproverVo.approvalStatus &&
          te.ceoApproverVo.approvalStatus.codeValue === "H"
        ) {
          actions = actions.filter(a => ["hold"].indexOf(a) < 0);
        }


      }
    }

  } else {
    return [];
  }
  return actions;
};

export const getAvailableApprovers = (
  approvers?: ApproverVo[],
  user?: CurrentUserVo,
  values?: TravelAndEntertainmentVo
): ApproverVo[] => {
  if (approvers) {
    if (user && user.loginName) {
      let candidates = [...approvers].filter(
        a => a && a.loginName && a.loginName !== user.loginName
      );
      const selectedApprovers =
        values && values.approvers ? values.approvers : [];
      if (values && values.salesApproverVo) {
        selectedApprovers.push(values.salesApproverVo);
      }
      if (values && values.ceoApproverVo) {
        selectedApprovers.push(values.ceoApproverVo);
      }
      selectedApprovers.forEach(selected => {
        candidates = candidates.filter(
          a => a && a.loginName && a.loginName !== selected.loginName
        );
      });
      return candidates;
    } else {
      return [];
    }
  } else {
    return [];
  }
};

export const getAvailableApproversPromise = async (
  approvers?: ApproverVo[],
  user?: CurrentUserVo,
  values?: TravelAndEntertainmentVo
): Promise<ApproverVo[]> => {
  if (approvers) {
    if (user && user.loginName) {
      let candidates = [...approvers].filter(
        a => a && a.loginName && a.loginName !== user.loginName
      );
      const selectedApprovers =
        values && values.approvers ? cloneDeep(values.approvers) : [];
      if (values && values.ceoApproverVo) {
        selectedApprovers.push(values.ceoApproverVo);
      }
      selectedApprovers.forEach(selected => {
        if (selected && selected.loginName) {
          candidates = candidates.filter(
            a => a && a.loginName && a.loginName !== selected.loginName
          );
        }
      });
      return new Promise((resolve, reject) => {
        resolve(candidates);
      });
    } else {
      return new Promise((resolve, reject) => {
        resolve([]);
      });
    }
  } else {
    return new Promise((resolve, reject) => {
      resolve([]);
    });
  }
};

export const getAvailableSalesHeadPromise = async (
  approvers?: ApproverVo[],
  user?: CurrentUserVo,
  values?: TravelAndEntertainmentVo
): Promise<ApproverVo[]> => {
  if (approvers) {
    if (user && user.loginName) {
      let candidates = [...approvers].filter(
        a => a && a.loginName && a.loginName !== user.loginName
      );
      const selectedApprovers = [];
      if (values && values.salesApproverVo) {
        selectedApprovers.push(values.salesApproverVo);
      }
      if (values && values.ceoApproverVo) {
        selectedApprovers.push(values.ceoApproverVo);
      }
      selectedApprovers.forEach(selected => {
        if (selected && selected.loginName) {
          candidates = candidates.filter(
            a => a && a.loginName && a.loginName !== selected.loginName
          );
        }
      });
      return new Promise((resolve, reject) => {
        resolve(candidates);
      });
    } else {
      return new Promise((resolve, reject) => {
        resolve([]);
      });
    }
  } else {
    return new Promise((resolve, reject) => {
      resolve([]);
    });
  }
};

const DateUtils = new DateFnsUtils();
export const QUERY_DEFAULT_OFFSET = 0;
export const QUERY_DEFAULT_LIMIT = 25;
export const JSON_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSSXX";

export const formatDate = (date: string | Date | null | undefined): string => {
  if (date !== undefined && date !== null) {
    const dt = typeof date === 'string' ? DateUtils.parse(date, JSON_DATE_FORMAT) : new Date(date);
    return DateUtils.format(dt, "dd-MMM-yyyy");
  } else {
    return "";
  }
};

export const formatDateRange = (date: string | Date | undefined): string => {
  if (date) {
    const dt = typeof date === 'string' ? DateUtils.parse(date, "yyyy-MM-dd") : date;
    return DateUtils.format(dt, "dd-MMM-yyyy");
  } else {
    return "";
  }
}

export const parseTravelPlanDateRange = (date: string | undefined): Date | undefined => {
  if (date) {
    return DateUtils.parse(date, DATE_FORMAT_TRAVEL_PLAN);
  }
  return undefined;
}

export const formatTravelPlanDateRange = (date: Date | undefined | string): string | undefined => {
  if (date) {
    if (typeof date === 'string') {
      return date;
    }
    return DateUtils.format(date, DATE_FORMAT_TRAVEL_PLAN);
  }
  return undefined;
}



export const parseDateRange = (date: string | Date | undefined): string => {
  if (date) {
    const dt = typeof date === 'string' ? DateUtils.parse(date, "dd-MMM-yyyy") : date;
    return DateUtils.format(dt, "yyyy-MM-dd");
  } else {
    return "";
  }
}

export const formatDateISO8601 = (
  date: string | Date | null | undefined
): string => {
  if (date !== undefined && date !== null) {
    const dt = typeof date === 'string' ? DateUtils.parse(date, JSON_DATE_FORMAT) : new Date(date);
    const result = DateUtils.format(dt, "yyyy-MM-dd");
    return result;
  } else {
    return "";
  }
};
//
// export const formatDateTimeISO8601 = (
//   date: string | Date | null | undefined
// ): string => {
//   if (date !== undefined && date !== null) {
//     const dt = typeof date === 'string' ? DateUtils.parse(date, JSON_DATE_FORMAT) : new Date(date);
//     const tzo = -dt.getTimezoneOffset(),
//       dif = tzo >= 0 ? "+" : "-",
//       pad = function(num: number) {
//         const norm = Math.floor(Math.abs(num));
//         return (norm < 10 ? "0" : "") + norm;
//       };
//     return (
//       dt.getFullYear() +
//       "-" +
//       pad(dt.getMonth() + 1) +
//       "-" +
//       pad(dt.getDate()) +
//       "T" +
//       pad(dt.getHours()) +
//       ":" +
//       pad(dt.getMinutes()) +
//       ":" +
//       pad(dt.getSeconds()) +
//       dif +
//       pad(tzo / 60) +
//       ":" +
//       pad(tzo % 60)
//     );
//   } else {
//     return "";
//   }
// };

export const formatDateTime = (
  date: string | Date | null | undefined
): string => {
  if (date !== undefined && date !== null) {
    const dt = typeof date === 'string' ? DateUtils.parse(date, JSON_DATE_FORMAT) : new Date(date);
    return DateUtils.format(dt, "dd-MMM-yyyy HH:mm");
  } else {
    return "";
  }
};

export const formatActionTime = (
  date: string | Date | null | undefined
): string => {
  if (date !== undefined && date !== null) {
    const dt = typeof date === 'string' ? DateUtils.parse(date, "yyyy-MM-dd HH:mm:ss") : new Date(date);
    return DateUtils.format(dt, "dd-MMM-yyyy HH:mm");
  } else {
    return "";
  }
};

export const formatAmount = (
  value?: number | string,
  name?: string
): string => {
  if (value === undefined)
    return Number(0).toLocaleString(DEFAULT_CURRENCY_LOCALE, {
      minimumFractionDigits: 2
    });
  if (typeof value === "string") {
    value = value.replace( /^([^.]*\.)(.*)$/, function ( a, b, c ) {
      return b + c.replace( /\./g, '' );
    });
    const num = parseNumberString(value, 0);
    return isNaN(num)
      ? ""
      : num.toLocaleString(DEFAULT_CURRENCY_LOCALE, { minimumFractionDigits: 2 });
  }
  return value.toLocaleString(DEFAULT_CURRENCY_LOCALE, { minimumFractionDigits: 2 });
};

export const formatEventName = (event: EventVo): string => {
  if (event && event.name) {
    if (event.startDate && event.endDate) {
      return `${event.name} ( ${formatDate(event.startDate)} - ${formatDate(
        event.endDate
      )})`
    } else {
      return event.name
    }
  }
  return "";
};

export const DEFAULT_INITIAL_TRAVEL_PLAN = {
  joiningEvent: false,
  eventName: "",
  joinReason: "",
  travelReason: "",
  pointOfOrigin: "",
  destinationCountry: "",
  city: "",
  travelTime: 0,
  travelClass: "",
  contact: "",
  airFare: 0.0,
  dailyRegularExpense: 0.0,
  entertainment: 0.0,
  hotelAndTax: 0.0,
  otherExpense: 0.0,
  otherTravelFare: 0.0,
  recreationalExpense: 0.0,
  totalCost: 0.0,
  hotelStar: 3.0
} as TravelPlanVo;

export const getNumberFromQueryParameters = (
  query: QueryParameters,
  name: string
): number | undefined => {
  if (
    query &&
    query[name] &&
    query[name][0] !== undefined &&
    !isNaN(parseInt(query[name][0]))
  ) {
    return parseInt(query[name][0]);
  }
  return undefined;
};

export const buildQueryStringFromFilters = (
  filters: { [name: string]: string | string[] | null | undefined | Date[] },
  page?: number,
  pageSize?: number
): string => {
  if (page === undefined) page = 1;
  if (pageSize === undefined) pageSize = QUERY_DEFAULT_LIMIT;

  filters.offset = [String((page - 1) * pageSize)];
  filters.limit = [String(pageSize)];
  return Object.keys(filters)
    .map(k => {
      return Array.isArray(filters[k])
        ? (filters[k] as string[])
            .map((v: string) =>
              v ? `${encodeURIComponent(k)}=${encodeURIComponent(v)}` : ""
            )
            .filter(v => v !== "")
            .join("&")
        : filters[k] === null || filters[k] === undefined
        ? ""
        : `${encodeURIComponent(k)}=${encodeURIComponent(filters[
            k
          ] as string)}`;
    })
    .filter(v => v !== "")
    .join("&");
};

export const getParamsMapFromURLSearchParams = (
  params: URLSearchParams
): HTTPQuery => {
  const paramsMap: HTTPQuery = {};
  const iterator = params.keys();
  let result = iterator.next();
  while (!result.done) {
    if (
      (result.value === "limit" || result.value === "offset") &&
      params.get(result.value) !== null
    ) {
      const num = parseInt(params.get(result.value) as string);
      if (!isNaN(num)) {
        paramsMap[result.value] = num;
      }
    } else {
      paramsMap[result.value] = params.getAll(result.value);
    }
    result = iterator.next();
  }
  return paramsMap;
};

export const compareParamsMap = (
  a: { [name: string]: string[] },
  b: { [name: string]: string[] }
) => {
  const keysA = Object.keys(a).sort();
  const keysB = Object.keys(b).sort();
  if (!keysA && !keysB) {
    return true;
  }
  if (keysA && keysB && keysA.length !== keysB.length) return false;

  for (let i = 0; i < keysA.length; i++) {
    if (keysA[i] === keysB[i]) {
      const valuesA = a[keysA[i]].sort();
      const valuesB = b[keysA[i]].sort();
      if (valuesA.length !== valuesB.length) return false;
      for (let j = 0; j < valuesA.length; j++) {
        if (valuesA[j] !== valuesB[j]) return false;
      }
    }
  }
  return true;
};

export const parseQueryStringParameter = (search?: string) => {
  if (!search) search = window.location.search;
  const params = new URLSearchParams(search);

  const paramsMap = getParamsMapFromURLSearchParams(params);

  let offset = QUERY_DEFAULT_OFFSET;
  try {
    if (params.get("offset") !== null) {
      offset = parseInt(params.get("offset") as string);
    }
  } catch (error) {
    console.error(`invalid parameter offset value ${params.get("offset")}`);
  }

  let limit = QUERY_DEFAULT_LIMIT;
  try {
    if (params.get("limit") !== null) {
      limit = parseInt(params.get("limit") as string);
    }
  } catch (error) {
    console.error(`invalid parameter limit value ${params.get("limit")}`);
  }
  const sort = params.get("sort");
  const sortDirection = params.get("sortDirection");
  const searchType = params.get("searchType") ? params.get("searchType") : "0";
  return {
    params,
    paramsMap,
    limit,
    offset,
    sort,
    sortDirection,
    searchType
  };
};

export const sanitiseSearchParameters = (values: HTTPQuery): HTTPQuery => {
  if (values && values.dateFrom && values.dateTo) {
    [values.dateFrom, values.dateTo] = [values.dateFrom, values.dateTo].sort();
    values.dateFrom = DateUtils.format(
      new Date(values.dateFrom as string),
      "yyyy-MM-dd"
    );
    values.dateTo = DateUtils.format(
      new Date(values.dateTo as string),
      "yyyy-MM-dd"
    );
  }

  if (values && values.fromDate && values.toDate) {
    [values.fromDate, values.toDate] = [values.fromDate, values.toDate].sort();
    values.fromDate = DateUtils.format(
      new Date(values.fromDate as string),
      "yyyy-MM-dd"
    );
    values.toDate = DateUtils.format(
      new Date(values.toDate as string),
      "yyyy-MM-dd"
    );
  }

  if (values["dateRange"]) {
    delete values["dateRange"];
  }
  values["_"] = new Date().getTime();
  return values;
};

export const getStaffInfoDisplayName = (
  user?: StaffInfoVo | CurrentUserVo | ApproverVo | SalesApproverVo
): string => {
  return user && user.loginName
    ? `${user.staffNameLast}, ${
        user.staffNickname ? user.staffNickname + " " : ""
      }${user.staffNameFirst}`
    : "";
};

export const getDisplayName = (
  staffNameFirst?: string, staffNameLast?: string, staffNickname?: string
): string => {
  return `${staffNameLast}, ${
    staffNickname ? staffNickname + " " : ""
  }${staffNameFirst}`;
};

export const sumTravelPlanCost = (plan?: TravelPlanVo): number => {

  return plan
    ? parseNumberString(plan.airFare, 0) +
      parseNumberString(plan.dailyRegularExpense, 0) +
      parseNumberString(plan.entertainment, 0) +
      parseNumberString(plan.hotelAndTax,0) +
      parseNumberString(plan.otherExpense, 0) +
      parseNumberString(plan.otherTravelFare, 0) +
      parseNumberString(plan.recreationalExpense, 0)
    : 0;
};

export const sumTravelPlans = (plans?: TravelPlanVo[]): number => {
  return plans
    ? plans.reduce(
        (sum: number, plan: TravelPlanVo) => sum + sumTravelPlanCost(plan),
        0.0
      )
    : 0.0;
};

export const sumApprovedAdditionalTE = (te?: TravelAndEntertainmentVo): number => {
  return te && te.relatedTEs
    ? te.relatedTEs.reduce((sum, current) => sum + (current.status && current.status.codeValue === TE_STATUS.approved && current.id !== te.id
      ? current.balance || 0
      : 0), 0)
    : 0;
};

export const sumTE = (te?: TravelAndEntertainmentVo): number => {
  let total = te ? sumApprovedAdditionalTE(te) + (te?.masterTE?.balance || 0) : 0.0;

  if (te?.formStatus === TE_STATUS.approved) {
    total += sumTravelPlans(te?.travelPlans);
  }

  return total;
};

export const focusOnError = createFocusDecorator.default();

export const travelPlanCalculator = createCalculatorDecorator.default(
    {
      field: /travelPlans\[\d\]\.(airFare|dailyRegularExpense|entertainment|hotelAndTax|otherExpense|otherTravelFare|recreationalExpense)/,
      updates: {

        travelPlans: (value: any, allValues?: TravelAndEntertainmentVo) => {
          return allValues && allValues.travelPlans
              ? allValues.travelPlans.map((plan: TravelPlanVo, index: number) => {
                return {
                  ...plan,
                  totalCost: sumTravelPlanCost(plan)
                };
              })
              : [];
        },
        totalBalance: (value: any, allValues?: TravelAndEntertainmentVo) => {
          return allValues ? sumTravelPlans(allValues.travelPlans) : 0.0;
        },
        sumOfAdditional: (value: any, allValues?: TravelAndEntertainmentVo) => {
          return sumApprovedAdditionalTE(allValues);
        },
        grandTotal: (value: any, allValues?: TravelAndEntertainmentVo) => {
          return sumTE(allValues);
        }
      }
    },
  {
    field: "travelPlans[0].joiningEvent",
    updates: {
      "joinEvents[0]": (value: any, allValues?: any) => {
        return value
          ? {
              eventName: allValues.joinEvents[0] && allValues.joinEvents[0].eventName ? allValues.joinEvents[0].eventName : allValues.travelPlans[0].eventName,
              eventID: allValues.travelPlans[0].event
                ? allValues.travelPlans[0].event.eventID
                : undefined,
              ...allValues.joinEvents[0]
            }
          : null;
      }
    }
  },
  {
    field: "travelPlans[1].joiningEvent",
    updates: {
      "joinEvents[1]": (value: any, allValues?: any) =>
        value
          ? {
              eventName: allValues.joinEvents[1] && allValues.joinEvents[1].eventName ? allValues.joinEvents[1].eventName : allValues.travelPlans[1].eventName,
              eventID: allValues.travelPlans[1].event
                ? allValues.travelPlans[1].event.eventID
                : undefined,
              ...allValues.joinEvents[1]
            }
          : null
    }
  },
  {
    field: "travelPlans[2].joiningEvent",
    updates: {
      "joinEvents[2]": (value: any, allValues?: any) =>
        value
          ? {
              eventName: allValues.joinEvents[2] && allValues.joinEvents[2].eventName ? allValues.joinEvents[2].eventName : allValues.travelPlans[2].eventName,
              eventID: allValues.travelPlans[2].event
                ? allValues.travelPlans[2].event.eventID
                : undefined,
              ...allValues.joinEvents[2]
            }
          : null
    }
  }
);

export const validateTravelAndEntertainmentVo = (
  values: TravelAndEntertainmentVo,
  currentUser?: CurrentUserVo,
  smts?: Array<String>
): Promise<ValidationErrors> => {
  let errors: ValidationErrors = {};

  const isSMT = !!smts && !!values?.requesterVo?.loginName && smts.includes(values?.requesterVo?.loginName);
  
  if (!values.requesterVo?.payCurr) {
    errors = setIn(
      errors,
      `requesterName`,
      "Missing payroll currency in requester's profile"
    );
  }

  if (!values.travelPlans || values.travelPlans.length === 0) {
    errors = setIn(
      errors,
      `travelPlans`,
      "Please input at least one travel plan"
    );
  }

  if (values.travelPlans) {
    values.travelPlans.forEach((plan, index) => {
      if (!plan.from) {
        errors = setIn(
          errors,
          `travelPlans[${index}].fromDate`,
          "Please choose starting date"
        );
      }
      if (!plan.to) {
        errors = setIn(
          errors,
          `travelPlans[${index}].toDate`,
          "Please choose ending date"
        );
      }
      if (
        plan.from &&
        plan.to
      ) {
        const fromDate = parseTravelPlanDateRange(plan.from);
        const toDate = parseTravelPlanDateRange(plan.to);
        if (toDate && fromDate && DateUtils.isBefore(toDate, fromDate)) {
          errors = setIn(
            errors,
            `travelPlans[${index}].toDate`,
            "The ending date should be after the starting date"
          );
        }
      }
      if (plan.event && plan.event.eventID && !plan.event.joinReasonCode) {
        errors = setIn(
          errors,
          `travelPlans[${index}].joinReasonDescription`,
          "Please choose your reason to join the event"
        );
      }
      if ((!plan.event || !plan.event.joinReasonCode) && !plan.reason) {
        errors = setIn(
          errors,
          `travelPlans[${index}].reason`,
          "Travel reason is required"
        );
      }
      // if (!plan.pointOfOrigin) {
      //   errors = setIn(
      //     errors,
      //     `travelPlans[${index}].pointOfOrigin`,
      //     "Origin point is required"
      //   );
      // }
      if (!plan.dest) {
        errors = setIn(
          errors,
          `travelPlans[${index}].destName`,
          "Destination country is required"
        );
      }
      if (!plan.contact) {
        errors = setIn(
          errors,
          `travelPlans[${index}].contact`,
          "Please provide your contact details"
        );
      }
    });
  }
  if (!values.coverDuty && !values.coverDutyVo) {
    errors = setIn(
      errors,
      "coverDutyName",
      "Please provide your backup during your travel"
    );
  }
  if (!values.travelClass) {
    errors = setIn(
      errors,
      `travelClass`,
      "Please select your travel entitlement"
    );
  }
  if (!isSMT &&
      (!values.approvers ||
      values.approvers.length === 0 ||
      !values.approvers[0])
  ) {
    errors = setIn(
      errors,
      "approvers[0].name",
      "Please select at least one functional approver"
    );
  }
  if (!isSMT && (!values.salesApproverVo || !values.salesApproverVo.loginName)) {
    errors = setIn(
      errors,
      "salesApproverName",
      "Please select the sales head approver"
    );
  }

  if (hasAccessOfPrerelease(currentUser)) {
    if (isEmptyString(values.hotelJust) && requireHotelJust(values)) {
      errors = setIn(
        errors,
        "hotelJust",
        "Please fill in hotel justification"
      );
    }

    if (isEmptyString(values.travelFareJust) && requireTravelFareJust(values)) {
      errors = setIn(
        errors,
        "travelFareJust",
        "Please fill in travel fare justification"
      );
    }
  }

  return new Promise<ValidationErrors>((resolve, reject) => {
    resolve(errors);
  });
};

export const requireHotelJust = (te: TravelAndEntertainmentVo) => te.travelPlans && !!te.travelPlans.find(plan => plan.hotelStar && plan.hotelStar > 3.0);
export const requireTravelFareJust = (te: TravelAndEntertainmentVo) => (te.travelClass === 'First') || (te.travelClass === 'Business' && !hasTravelHourLargeThan(te, 8.0));
export const hasTravelHourLargeThan = (te: TravelAndEntertainmentVo, hour: number) => te.travelPlans && !!te.travelPlans.find(plan => plan.flightHour && plan.flightHour >= hour)
export const isEmptyString = (str?: string) => !str || str.trim() === '';

export const prepareFormValuesFromTE = (
  te?: TravelAndEntertainmentVo,
  config?: ConfigVo
) => {
  const values = {
    ...te,
    requesterName: te ? getStaffInfoDisplayName(te.requesterVo) : "",
    totalBalance: te ? te.balance || sumTravelPlans(te.travelPlans) : "",
    sumOfAdditional: te ? sumApprovedAdditionalTE(te) : 0,
    grandTotal: te ? sumTE(te) : 0,
    ceoApproverName:
      te && te.ceoApproverVo
        ? getStaffInfoDisplayName(te.ceoApproverVo)
        : config && config.ceoApprover
        ? getStaffInfoDisplayName(config.ceoApprover)
        : "",
    coverDutyName: te ? getStaffInfoDisplayName(te.coverDutyVo) : "",
    coverDuty: te
      ? te.coverDutyVo
        ? te.coverDutyVo.loginName
        : undefined
      : "",
    joinEvents: te
      ? te.joinEvents
        ? te.joinEvents.map(j => {
            return { ...j, checked: j !== undefined && j !== null };
          })
        : []
      : [],
    travelPlans: te
      ? te.travelPlans
        ? te.travelPlans.map((p, idx) => {
            return {
              ...p,
              joiningEvent:
                te.joinEvents &&
                te.joinEvents[idx] !== undefined &&
                te.joinEvents[idx] !== null,
              eventName: !!p.event ? (p.event.eventID ? p.event.eventName : "Others") : "",
              joinReasonDescription: !!p.event ? p.event.joinReasonText : "",
              pointOfOriginName: "" || "Select origin country ...",
              destName: p.destText || "Select destination country ...",
              cityName: p.city || "City ...",
              flightHour: p.flightHour,
              airFare: formatAmount(p.airFare),
              dailyRegularExpense: formatAmount(p.dailyRegularExpense),
              entertainment: formatAmount(p.entertainment),
              hotelAndTax: formatAmount(p.hotelAndTax),
              otherExpense: formatAmount(p.otherExpense),
              otherTravelFare: formatAmount(p.otherTravelFare),
              recreationalExpense: formatAmount(p.recreationalExpense),
              totalCost: formatAmount(p.totalCost),
              fromDate: parseTravelPlanDateRange(p.from),
              toDate: parseTravelPlanDateRange(p.to),
            };
          })
        : []
      : [],
    approvers: te
      ? te.approvers
        ? te.approvers.map((a, idx) => {
            return { ...a, name: getStaffInfoDisplayName(a) };
          })
        : []
      : [],
    salesApproverName: te ? getStaffInfoDisplayName(te.salesApproverVo) : ""
  }
  return values;
};

export const isValidDateTime = (date: any): boolean => {
  return DateUtils.isValid(date);
};

export const isReadonly = (
  user?: CurrentUserVo,
  te?: TravelAndEntertainmentVo
): boolean => {
  if (!user) {
    return true;
  } else if (
    te &&
    te.formStatus &&
    [
      TE_STATUS.approved,
      TE_STATUS.awaitingApproval,
      TE_STATUS.cancelled,
      TE_STATUS.onHold,
      TE_STATUS.denied,
      TE_STATUS.awaitingGroupApproval,
    ].indexOf(te.formStatus) >= 0
  ) {
    return true;
  }
  return false;
};

export const findCityName = (cities: CityVo[], code: string): string => {
  if (cities && code) {
    const city = cities.find(
      (c, idx) => c && c.cityCode && c.cityCode === code
    );
    return city ? city.cityName || "" : "";
  } else {
    return "";
  }
};

export const openNewWindow = (
  path: string,
  target: string,
  widthPercent?: number,
  heightPercent?: number
) => {
  const w =
    window.screen.availWidth *
    (widthPercent === undefined ? 0.7 : widthPercent);
  const h =
    window.screen.availHeight *
    (heightPercent === undefined ? 0.8 : heightPercent);
  window.open(
    `${UI_CONTEXT_ROOT}/#/${path}`,
    target,
    `menubar=no,location=no,resizable=yes,scrollbars=yes,status=no,width=${w},height=${h}`
  );
};

export const openPrintWindowByRefNo = (
  ref: string,
  target: string,
  widthPercent?: number,
  heightPercent?: number
) => {
  const w =
    window.screen.availWidth *
    (widthPercent === undefined ? 0.7 : widthPercent);
  const h =
    window.screen.availHeight *
    (heightPercent === undefined ? 0.8 : heightPercent);
  window.open(
    `${INSIGHT_TE_PRINT_ENDPOINT}/${ref}.pdf`,
    target,
    `menubar=no,location=no,resizable=yes,scrollbars=yes,status=no,width=${w},height=${h}`
  );
};

export const openPrintWindow = (
  id: number,
  target: string,
  widthPercent?: number,
  heightPercent?: number
) => {
  const w =
    window.screen.availWidth *
    (widthPercent === undefined ? 0.7 : widthPercent);
  const h =
    window.screen.availHeight *
    (heightPercent === undefined ? 0.8 : heightPercent);
  window.open(
    `${INSIGHT_TE_PRINT_ENDPOINT}/${id}.pdf`,
    target,
    `menubar=no,location=no,resizable=yes,scrollbars=yes,status=no,width=${w},height=${h}`
  );
};

export const convertValidationErrosToApiError = (
  errors: ValidationErrors
): ApiError => {
  return {
    message: "Validation Error(s)",
    timestamp: formatDateISO8601(new Date()),
    errors: errors
  };
};

export const hasInputForFlight = (values: TravelAndEntertainmentVo) => {
  return (
    values &&
    values.travelPlans &&
    values.travelPlans.filter(
      (plan: TravelPlanVo) =>
        plan && plan.airFare !== undefined && plan.airFare > 0
    ).length > 0
  );
};

export const hasInputForTransport = (values: TravelAndEntertainmentVo) => {
  return (
    values &&
    values.travelPlans &&
    values.travelPlans.filter(
      (plan: TravelPlanVo) =>
        plan && plan.otherTravelFare !== undefined && plan.otherTravelFare > 0
    ).length > 0
  );
};

export const hasInputForHotel = (values: TravelAndEntertainmentVo) => {
  return (
    values &&
    values.travelPlans &&
    values.travelPlans.filter(
      (plan: TravelPlanVo) =>
        plan && plan.hotelAndTax !== undefined && plan.hotelAndTax > 0
    ).length > 0
  );
};

export const prepareFormValuesForSubmit = (
    te?: ITravelAndEntertainmentVoForm,
    config?: ConfigVo
) => {
  const values = {
    ...te,
    travelPlans: te
        ? te.travelPlans
            ? te.travelPlans.map((p, idx) => {
              return {
                ...p,
                from: formatTravelPlanDateRange(p.fromDate),
                to: formatTravelPlanDateRange(p.toDate),
                airFare: parseNumberString(p.airFare, 0),
                dailyRegularExpense: parseNumberString(p.dailyRegularExpense, 0),
                entertainment: parseNumberString(p.entertainment, 0),
                hotelAndTax: parseNumberString(p.hotelAndTax, 0),
                otherExpense: parseNumberString(p.otherExpense, 0),
                otherTravelFare: parseNumberString(p.otherTravelFare, 0),
                recreationalExpense: parseNumberString(p.recreationalExpense, 0),
                totalCost: parseNumberString(p.totalCost, 0),
              };
            })
            : []
        : [],
  };
  return values;
};

export const GROUP_APPR_REMINDER = "This T&E request is necessary to be approved by Group MD and Group CFO via BU's management. ";

export interface ITravelAndEntertainmentVoForm extends TravelAndEntertainmentVo {
  travelPlans?: ITravelPlanVoForm[];
}

export interface ITravelPlanVoForm extends TravelPlanVo {
  fromDate?: Date;
  toDate?: Date;
}

export const isTeStakeholder = (te?: ITravelAndEntertainmentVoForm, currentUser?: CurrentUserVo): boolean => {
  return !!(currentUser?.groups?.find(g => g.id === "TEGA") ||
    te?.requester === currentUser?.loginName ||
    te?.approvers?.find(a => a.loginName === currentUser?.loginName) ||
    te?.salesApproverVo?.loginName === currentUser?.loginName ||
    te?.ceoApproverVo?.loginName === currentUser?.loginName);
}

export const getRetryCnt = (search?: string) => {
  if (!search) search = window.location.search;
  const params = new URLSearchParams(search);
  let retryCnt = 0;
  try {
    if (params.get("retryCnt") !== null) {
      retryCnt = parseInt(params.get("retryCnt") as string);
    }
  } catch (error) {
    console.error(error);
  }

  return retryCnt;
}

export const MAX_RETRY_CNT = 3;