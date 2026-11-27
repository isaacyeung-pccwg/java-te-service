import {createSlice, PayloadAction} from "@reduxjs/toolkit";
import {AppThunk} from "../../app/store";
import {InsightCurrentUser} from "../../@types";
import {INSIGHT_CURRENT_USER_ENDPOINT} from "../../app/constants";

export interface IInsightState {
  currentUser: InsightCurrentUser;
  session: { timeOutSeconds: number; timestamp: number };
}

const initialState: IInsightState = {
  session: {
    timeOutSeconds: Number.MAX_SAFE_INTEGER
  }
} as IInsightState;

/**
 * WARNING!
 * This implementation is using "@reduxjs/toolkit" to achieve simpler update
 * on states, that is why it looks mutate the original states directly, while
 * it actually is not. Remember to ensure the original states not being mutated
 * if you decide to migrate to plain redux.
 */
export const insightSlice = createSlice({
  name: "insight",
  initialState,
  reducers: {
    fetchInsightCurrentUserRequested(state: IInsightState) {},
    fetchInsightCurrentUserReceived(
      state: IInsightState,
      { payload }: PayloadAction<InsightCurrentUser>
    ) {
      state.currentUser = payload;
    },
    fetchInsightCurrentUserFailed(
      state: IInsightState,
      { payload }: PayloadAction<any>
    ) {
      //console.error(`failed to get current user due to error ${payload}`);
    },
    updateSessionTimeout(
      state: IInsightState,
      { payload }: PayloadAction<number>
    ) {
      state.session = {
        timeOutSeconds: payload,
        timestamp: new Date().getTime()
      };
    }
  }
});

export const {
  fetchInsightCurrentUserRequested,
  fetchInsightCurrentUserReceived,
  fetchInsightCurrentUserFailed,
  updateSessionTimeout
} = insightSlice.actions;

export default insightSlice.reducer;

export const fetchInsightCurrentUser = (userkey: string): AppThunk => async (
  dispatch,
  getState,
  { api }
) => {
  try {
    dispatch(fetchInsightCurrentUserRequested());
    const resp = await fetch(INSIGHT_CURRENT_USER_ENDPOINT);
    const user = await resp.json();
    dispatch(fetchInsightCurrentUserReceived(user));
  } catch (err) {
    dispatch(fetchInsightCurrentUserFailed(err));
  }
};
