import {Action, createSlice, PayloadAction} from "@reduxjs/toolkit";
import {AppThunk} from "../../app/store";
import {DEFAULT_INITIAL_TRAVEL_PLAN, getRetryCnt, MAX_RETRY_CNT} from "../../app/constants";
import {
  ApiError,
  ConfigVo,
  CurrentUserVo, EventLogVo,
  HTTPQuery,
  querystring,
  RelatedTravelAndEntertainmentVo,
  SearchResultVo,
  StaffInfoVo,
  TravelAndEntertainmentApi,
  TravelAndEntertainmentVo
} from "../../services";
import {ThunkAction} from "redux-thunk";
import {RootState} from "../../app/rootReducer";
import {addNotification} from "../notification/notificationSlice";

export interface ITEState {
  currentUser?: CurrentUserVo;
  config: ConfigVo;
  tes: { [id: number]: TravelAndEntertainmentVo };
  actioning: { [id: number]: boolean };
  isTableLoading: boolean[];
  query: {
    queryString: string;
    params: HTTPQuery;
    result: SearchResultVo;
    started: boolean;
  }[];
}

export const initialState: ITEState = {
  currentUser: undefined,
  config: {},
  tes: {
    0: {
      travelPlans: [DEFAULT_INITIAL_TRAVEL_PLAN],
      balance: 0.0
    }
  },
  actioning: { 0: false },
  isTableLoading: [false, false, false, false],
  query: [
    {
      queryString: "searchType=0",
      params: { searchType: 0 },
      result: {},
      started: true
    },
    {
      queryString: "searchType=1",
      params: { searchType: 1 },
      result: {},
      started: false
    },
    {
      queryString: "searchType=2",
      params: { searchType: 2 },
      result: {},
      started: false
    },
    {
      queryString: "searchType=3",
      params: { searchType: 3 },
      result: {},
      started: false
    }
  ]
};

/**
 * WARNING!
 * This implementation is using "@reduxjs/toolki" to achieve simpler update
 * on states, that is why it looks mutate the original states directly, while
 * it actually is not. Remember to ensure the original states not being mutated
 * if you decide to migrate to plain redux.
 */
export const teSlice = createSlice({
  name: "te",
  initialState,
  reducers: {
    setQueryParameters(
      state: ITEState,
      { payload }: PayloadAction<{ searchType: number; query: HTTPQuery }>
    ) {
      const params = {
        ...state.query[payload.searchType].params,
        ...payload.query
      };
      Object.keys(params).forEach((key, index) => {
        if (params[key] === null || params[key] === undefined) {
          delete params[key];
        }
        if (key === "sortBy") {
          switch (params[key]) {
            case "refNo":
              params[key] = "OTRefNo";
              break;
            case "requester":
              params[key] = "Requester";
              break;
            case "requestDate":
              params[key] = "ReqDate";
              break;
            case "startDate":
              params[key] = "DateFrm1";
              break;
            case "destinationCountries":
              params[key] = "country.countryName";
              break;
            case "balance":
              params[key] = "Balance";
              break;
            case "formStatus":
              params[key] = "gc.Description";
              break;
          }
        }
      });

      state.query[payload.searchType].params = params;
      state.query[payload.searchType].queryString = `?${querystring(params)}`;
      state.query[payload.searchType].started = true;
    },
    clearQueryParameters(state: ITEState, { payload }: PayloadAction<number>) {
      state.query[payload].params = {};
      state.query[payload].queryString = "";
    },
    updateDraftTEValues(
      state: ITEState,
      { payload }: PayloadAction<{ draftTE: TravelAndEntertainmentVo }>
    ) {
      state.tes[0] = { ...payload.draftTE };
    },
    fetchTEListByConditionsRequested(
      state: ITEState,
      { payload }: PayloadAction<number>
    ) {
      state.isTableLoading = state.isTableLoading.map((v, i, arr) =>
        i === payload ? true : arr[i]
      );
    },
    fetchTEListByConditionsReceived(
      state: ITEState,
      { payload }: PayloadAction<{ searchType: number; result: SearchResultVo }>
    ) {
      state.query[payload.searchType].result = { ...payload.result };
      state.isTableLoading = state.isTableLoading.map((v, i, arr) =>
        i === payload.searchType ? false : arr[i]
      );
    },
    fetchTEListByConditionsFailed(
      state: ITEState,
      { payload }: PayloadAction<{ searchType: number; err: any }>
    ) {
      //console.error(payload.err);
      state.isTableLoading = state.isTableLoading.map((v, i, arr) =>
        i === payload.searchType ? false : arr[i]
      );
    },
    fetchTEByReferenceNumberStarted(state: ITEState) {},
    fetchTEByReferenceNumberReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
    },
    fetchTEByReferenceNumberFailed(state: ITEState) {},
    fetchTEByIdStarted(state: ITEState) {},
    fetchTEByIdReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
    },
    fetchTEByIdFailed(state: ITEState) {},
    createTEStarted(state: ITEState) {
      state.actioning[0] = true;
    },
    createTEReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
      state.actioning[0] = false;
    },
    createTEFailed(
      state: ITEState,
      { payload }: PayloadAction<{ draftTE: TravelAndEntertainmentVo }>
    ) {
      state.actioning[0] = false;
      state.tes[0] = { ...payload.draftTE };
    },
    updateTEByIdStarted(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = true;
    },
    updateTEByIdReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
      state.actioning[payload.id!] = false;
    },
    updateTEByIdFailed(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = false;
    },
    submitTEByIdStarted(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = true;
    },
    submitTEByIdReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
      state.actioning[payload.id!] = false;
    },
    submitTEByIdFailed(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = false;
    },
    cancelTEByIdStarted(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = true;
    },
    cancelTEByIdReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
      state.actioning[payload.id!] = false;
    },
    cancelTEByIdFailed(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = false;
    },
    holdTEByIdStarted(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = true;
    },
    holdTEByIdReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
      state.actioning[payload.id!] = false;
    },
    holdTEByIdFailed(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = false;
    },
    approveTEByIdStarted(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = true;
    },
    approveTEByIdReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
      state.actioning[payload.id!] = false;
    },
    approveTEByIdFailed(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = false;
    },
    denyTEByIdStarted(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = true;
    },
    denyTEByIdReceived(
      state: ITEState,
      { payload }: PayloadAction<TravelAndEntertainmentVo>
    ) {
      state.tes[payload.id!] = {
        ...payload
      };
      state.actioning[payload.id!] = false;
    },
    denyTEByIdFailed(state: ITEState, { payload }: PayloadAction<number>) {
      state.actioning[payload] = false;
    },
    initializeNewTE(
      state: ITEState,
      { payload }: PayloadAction<{ masterTE?: RelatedTravelAndEntertainmentVo }>
    ) {
      state.tes[0] = {
        localCcy: state.currentUser?.payCurr,
        requester: state.currentUser ? state.currentUser.loginName : undefined,
        requesterVo: state.currentUser ? { ...state.currentUser } : undefined,
        travelPlans: [DEFAULT_INITIAL_TRAVEL_PLAN],
        masterOT: payload.masterTE ? payload.masterTE.id : 0,
        masterTE: { ...payload.masterTE }
      };
    },
    addInitialTravelPlan(state: ITEState, { payload }: PayloadAction<number>) {
      if (state.tes) {
        if (state.tes[payload]) {
          if (state.tes[payload].travelPlans) {
            state.tes[payload].travelPlans!.push(DEFAULT_INITIAL_TRAVEL_PLAN);
          } else {
            state.tes[payload].travelPlans = [DEFAULT_INITIAL_TRAVEL_PLAN];
          }
        } else {
          state.tes[payload] = {
            localCcy: state.currentUser?.payCurr,
            requester: state.currentUser
              ? state.currentUser.loginName
              : undefined,
            requesterVo: state.currentUser
              ? { ...state.currentUser }
              : undefined,
            travelPlans: [
              DEFAULT_INITIAL_TRAVEL_PLAN
            ]
          };
        }
      }
    },
    resetTravelPlan(
      state: ITEState,
      { payload }: PayloadAction<{ teId: number; planIndex: number }>
    ) {
      if (
        state.tes &&
        state.tes[payload.teId] &&
        state.tes[payload.teId].travelPlans &&
        state.tes[payload.teId].travelPlans![payload.planIndex]
      ) {
        state.tes[payload.teId].travelPlans![payload.planIndex] = {
          ...DEFAULT_INITIAL_TRAVEL_PLAN
        };
      }
    },
    deleteTravelPlan(
      state: ITEState,
      { payload }: PayloadAction<{ teId: number; planIndex: number }>
    ) {
      if (
        state.tes &&
        state.tes[payload.teId] &&
        state.tes[payload.teId].travelPlans &&
        state.tes[payload.teId].travelPlans!.length > 1
      ) {
        state.tes[payload.teId].travelPlans = state.tes[
          payload.teId
        ].travelPlans!.filter((item, index) => index !== payload.planIndex);
      } else {
        // add error handling
      }
    },
    fetchConfigRequested(state: ITEState) {},
    fetchConfigReceived(state: ITEState, { payload }: PayloadAction<ConfigVo>) {
      state.config = {
        ...payload
      };
    },
    fetchConfigFailed(state: ITEState, { payload }: PayloadAction<any>) {
      //console.error(payload);
    },
    fetchCurrentUserRequested(state: ITEState) {},
    fetchCurrentUserReceived(
      state: ITEState,
      { payload }: PayloadAction<CurrentUserVo>
    ) {
      state.currentUser = payload;
    },
    fetchCurrentUserFailed(state: ITEState, { payload }: PayloadAction<any>) {},
    fetchStaffInfoByPartialMatchRequested(state: ITEState) {},
    fetchStaffInfoByPartialMatchReceived(
      state: ITEState,
      { payload }: PayloadAction<StaffInfoVo[]>
    ) {},
    fetchStaffInfoByPartialMatchFailed(
      state: ITEState,
      { payload }: PayloadAction<any>
    ) {},
  }
});

export const {
  setQueryParameters,
  clearQueryParameters,
  fetchTEListByConditionsRequested,
  fetchTEListByConditionsReceived,
  fetchTEListByConditionsFailed,
  fetchTEByIdStarted,
  fetchTEByIdReceived,
  fetchTEByIdFailed,
  fetchTEByReferenceNumberStarted,
  fetchTEByReferenceNumberReceived,
  fetchTEByReferenceNumberFailed,
  createTEStarted,
  createTEReceived,
  createTEFailed,
  updateTEByIdStarted,
  updateTEByIdReceived,
  updateTEByIdFailed,
  cancelTEByIdStarted,
  cancelTEByIdReceived,
  cancelTEByIdFailed,
  submitTEByIdStarted,
  submitTEByIdReceived,
  submitTEByIdFailed,
  holdTEByIdStarted,
  holdTEByIdReceived,
  holdTEByIdFailed,
  approveTEByIdStarted,
  approveTEByIdReceived,
  approveTEByIdFailed,
  denyTEByIdStarted,
  denyTEByIdReceived,
  denyTEByIdFailed,
  addInitialTravelPlan,
  resetTravelPlan,
  deleteTravelPlan,
  fetchConfigRequested,
  fetchConfigReceived,
  fetchConfigFailed,
  fetchCurrentUserRequested,
  fetchCurrentUserReceived,
  fetchCurrentUserFailed,
  fetchStaffInfoByPartialMatchRequested,
  fetchStaffInfoByPartialMatchReceived,
  fetchStaffInfoByPartialMatchFailed,
  initializeNewTE
} = teSlice.actions;

export default teSlice.reducer;

export const updateQueryParameters = (
  search: string,
  params: HTTPQuery,
  searchType: number
): AppThunk => (dispatch, getState, { api }) => {
  const query = { ...params };
  dispatch(setQueryParameters({ searchType: searchType, query: query }));
};

export const fetchTEListByConditions = (searchType: number): AppThunk => async (
  dispatch,
  getState,
  { api }
) => {
  try {
    const params = { ...getState().te.query[searchType].params };
    dispatch(fetchTEListByConditionsRequested(searchType));
    let result: SearchResultVo;
    switch (searchType) {
      case 0:
        result = await api.getActionItemsUsingGET(params);
        break;
      case 1:
        result = await api.getMyRequestsUsingGET(params);
        break;
      case 2:
        result = await api.getRequestsPendingOnMyApprovalUsingGET(params);
        break;
      case 3:
        result = await api.getAnyRequestsUsingGET(params);
        break;
      default:
        result = await api.getActionItemsUsingGET(params);
    }
    dispatch(fetchTEListByConditionsReceived({ searchType, result }));
  } catch (err) {
    dispatch(
      showErrorNotification(err, "Error to fetch data from backend API")
    );
    throw err;
  }
};

export const fetchTEById = (id: number): AppThunk => async (
  dispatch,
  getState,
  { api }
) => {
  try {
    dispatch(fetchTEByIdStarted());
    const te = await api.getTEByIdUsingGET({ id });
    dispatch(fetchTEByIdReceived(te));
  } catch (err) {
    //console.error(err);
    dispatch(fetchTEByIdFailed());
  }
};

export const fetchTEByIdPromise = (
  teId: number
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(fetchTEByIdStarted());
    const te = await api.getTEByIdUsingGET({ id: teId });
    dispatch(fetchTEByIdReceived(te));
    return new Promise((resolve, reject) => {
      resolve(te);
    });
  } catch (err) {
    dispatch(fetchTEByIdFailed());
    throw err;
  }
};

export const fetchAppConfig = (): AppThunk => async (
  dispatch,
  getState,
  { api }
) => {
  try {
    dispatch(fetchConfigRequested());
    const config = await api.getConfigUsingGET();
    dispatch(fetchConfigReceived(config));
  } catch (err) {
    dispatch(fetchConfigFailed(err));
  }
};

export const fetchAppConfigPromise = (): ThunkAction<
  Promise<boolean>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(fetchConfigRequested());
    const config = await api.getConfigUsingGET();
    dispatch(fetchConfigReceived(config));
    return new Promise((resolve, reject) => {
      resolve(true);
    });
  } catch (err) {
    dispatch(fetchConfigFailed(err));
    throw err;
  }
};

export const fetchCurrentUser = (): AppThunk => async (
  dispatch,
  getState,
  { api }
) => {
  try {
    dispatch(fetchCurrentUserRequested());
    const user = await api.getCurrentUserUsingGET();
    dispatch(fetchCurrentUserReceived(user));
  } catch (err) {
    
    let retryCnt = getRetryCnt();
    if (retryCnt <= MAX_RETRY_CNT) {
      window.location.href = window.location.href.replace( /[\?#].*|$/, "?retryCnt=" + (retryCnt+1));
    } else {
      dispatch(
        showErrorNotification(
          err,
          "Error to fetch current user profile from backend API"
        )
      );
    }
    throw err;
  }
};

export const fetchCurrentUserPromise = (): ThunkAction<
  Promise<boolean>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(fetchCurrentUser());
    return new Promise((resolve, reject) => {
      resolve(true);
    });
  } catch (err) {
    return new Promise((resolve, reject) => {
      reject(err);
    });
  }
};

export const fetchStaffInfoByPartialMatchPromise = (
  search: string
): ThunkAction<
  Promise<StaffInfoVo[]>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(fetchStaffInfoByPartialMatchRequested());
    const result = await api.getStaffsByPartialMatchUsingGET({ search });
    dispatch(fetchStaffInfoByPartialMatchReceived(result));
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    return new Promise((resolve, reject) => {
      reject(err);
    });
  }
};

export const showErrorNotification = (
  err: any,
  subject: string
): AppThunk => async (dispatch, getState, { api }) => {
  if (err instanceof Response) {
    const resp = err as Response;
    const value = await resp.json();
    dispatch(fetchCurrentUserFailed(value));
    dispatch(
      addNotification({
        message: value.message ? value.message : subject,
        details: value,
        variant: "error"
      })
    );
  } else {
    dispatch(fetchCurrentUserFailed((err as Error).message));
    dispatch(
      addNotification({
        message: subject,
        details: {
          error: (err as Error).message,
          message: (err as Error).message,
          timestamp: new Date().toISOString()
        } as ApiError,
        variant: "error"
      })
    );
  }
};

export const createTEPromise = (
  te: TravelAndEntertainmentVo
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(createTEStarted());
    const result = await api.createTEUsingPOST({ te });
    dispatch(createTEReceived(result));
    dispatch(
      addNotification({
        message: "Your T&E has been created successfully",
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(createTEFailed({ draftTE: te }));
    dispatch(showErrorNotification(err, "Error to create new T&E"));
    return new Promise((resolve, reject) => {
      reject(err);
    });
  }
};

export const updateTEPromise = (
  id: number,
  te: TravelAndEntertainmentVo
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(updateTEByIdStarted(id));
    const result = await api.updateTEByIdUsingPUT({ id, te });
    dispatch(updateTEByIdReceived(result));
    dispatch(
      addNotification({
        message: "Your T&E has been saved successfully",
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(updateTEByIdFailed(id));
    dispatch(showErrorNotification(err, "Error to update T&E"));
    throw err;
  }
};

export const submitTEPromise = (
  id: number,
  te: TravelAndEntertainmentVo
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(submitTEByIdStarted(id));
    const result = await api.submitTeByIdUsingPOST({ id, te });
    dispatch(submitTEByIdReceived(result));
    dispatch(
      addNotification({
        message: "Your T&E has been submitted successfully",
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(submitTEByIdFailed(id));
    dispatch(showErrorNotification(err, "Error to submit T&E"));
    throw err;
  }
};

export const cancelTEPromise = (
  id: number
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(cancelTEByIdStarted(id));
    const result = await api.cancelTEByIdUsingPOST({ id });
    dispatch(cancelTEByIdReceived(result));
    dispatch(
      addNotification({
        message: "Your T&E has been cancelled successfully",
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(cancelTEByIdFailed(id));
    dispatch(showErrorNotification(err, "Error to cancel T&E"));
    throw err;
  }
};

export const holdTEPromise = (
  id: number,
  reason: string
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(holdTEByIdStarted(id));
    const result = await api.holdTEByIdUsingPOST({ id: id, reason: reason });
    dispatch(holdTEByIdReceived(result));
    dispatch(
      addNotification({
        message: `TE ${id} has been put to onhold successfully`,
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(holdTEByIdFailed(id));
    dispatch(showErrorNotification(err, "Error to hold T&E"));
    throw err;
  }
};

export const approveTEPromise = (
  id: number
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(approveTEByIdStarted(id));
    const result = await api.approveTEByIdUsingPOST({ id });
    dispatch(approveTEByIdReceived(result));
    dispatch(
      addNotification({
        message: `TE ${id} has been approved successfully`,
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(approveTEByIdFailed(id));
    dispatch(showErrorNotification(err, "Error to approve T&E"));
    throw err;
  }
};

export const denyTEPromise = (
  id: number
): ThunkAction<
  Promise<TravelAndEntertainmentVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
> => async (dispatch, getState, { api }) => {
  try {
    dispatch(denyTEByIdStarted(id));
    const result = await api.denyTEByIdUsingPOST({ id });
    dispatch(denyTEByIdReceived(result));
    dispatch(
      addNotification({
        message: `TE ${id} has been denied successfully`,
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(denyTEByIdFailed(id));
    dispatch(showErrorNotification(err, "Error to deny T&E"));
    throw err;
  }
};

export const createEventPromise = (
  id: number,
  description?: string,
  file?: any
): ThunkAction<
  Promise<EventLogVo>,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
  > => async (dispatch, getState, { api }) => {
  try {
    const result = await api.createEventLogUsingPOST({
      teId: id,
      description: description,
      file: file
    });
    dispatch(
      addNotification({
        message: `Event log have been created successfully`,
        variant: "success"
      })
    );
    return new Promise((resolve, reject) => {
      resolve(result);
    });
  } catch (err) {
    dispatch(showErrorNotification(err, "Failed to create event log"));
    throw err;
  }
};

export const clearCache = (): AppThunk => async (
  dispatch,
  getState,
  {api}
) => {
  try {
    await api.clearAllCacheUsingPOST();
    alert("Cache has been cleared successfully")
  } catch (err) {
    alert("Failed to clear cache")
  }
};