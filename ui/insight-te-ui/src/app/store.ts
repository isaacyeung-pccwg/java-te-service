import {routerMiddleware} from "connected-react-router";
import {ThunkAction, ThunkDispatch} from "redux-thunk";
import rootReducer, {history, RootState} from "./rootReducer";
import {Action, configureStore, getDefaultMiddleware} from "@reduxjs/toolkit";
import {Configuration, ResponseContext, TravelAndEntertainmentApi} from "../services";
import {API_ENDPOINT, parseNumberString, SESSION_REMAINING_SECONDS_HEADER_KEY} from "./constants";
import {updateSessionTimeout} from "../features/insight/insightSlice";

const config = new Configuration({
  basePath: API_ENDPOINT,
  headers: {
    "Cache-Control": "no-cache, no-store, must-revalidate",
    "Pragma": "no-cache",
    "Expires": "0",
  }
});

const api = new TravelAndEntertainmentApi(config).withPostMiddleware(
  (context: ResponseContext): Promise<Response | void> => {
    return new Promise<Response | void>((resolve, reject) => {
      const sessionTimeout =
        context.response && context.response.headers
          ? parseNumberString(
              context.response.headers.get(
                SESSION_REMAINING_SECONDS_HEADER_KEY
              ),
              Number.MAX_SAFE_INTEGER
            )
          : Number.MAX_SAFE_INTEGER;
      store.dispatch(updateSessionTimeout(sessionTimeout));
      resolve(context.response);
    })
  }
)

const middleware = [
  ...getDefaultMiddleware({ thunk: { extraArgument: { api } } }),
  routerMiddleware(history)
];

const preloadedState = {};

const store = configureStore({
  reducer: rootReducer,
  devTools: true,
  middleware,
  preloadedState
});

export type AppDispatch = typeof store.dispatch;

export type AppThunk = ThunkAction<
  void,
  RootState,
  { api: TravelAndEntertainmentApi },
  Action<string>
>;

export type ReduxDispatch = ThunkDispatch<
  RootState,
  { api: TravelAndEntertainmentApi },
  Action
>;

export default store;
