import {combineReducers} from "redux";
import {createHashHistory} from "history";
import {connectRouter} from "connected-react-router";
import {teSlice} from "../features/te/teSlice";
import {insightSlice} from "../features/insight/insightSlice";
import {notificationSlice} from "../features/notification/notificationSlice";

export const history = createHashHistory();

const rootReducer = combineReducers({
  router: connectRouter(history),
  insight: insightSlice.reducer,
  te: teSlice.reducer,
  notification: notificationSlice.reducer
});

export type RootState = ReturnType<typeof rootReducer>;
export default rootReducer;
