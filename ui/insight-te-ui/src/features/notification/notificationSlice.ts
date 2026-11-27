import {createSlice, PayloadAction} from "@reduxjs/toolkit";
import {ApiError} from "../../services";
import {VariantType} from "notistack";

export type Notification = {
  key: number;
  message: string;
  details?: ApiError;
  variant: VariantType;
  dismissed: boolean;
};

export type NotificationState = {
  notifications: Notification[];
};

const initialState: NotificationState = {
  notifications: []
};

/**
 * WARNING!
 * This implementation is using "@reduxjs/toolkit" to achieve simpler update
 * on states, that is why it looks mutate the original states directly, while
 * it actually is not. Remember to ensure the original states not being mutated
 * if you decide to migrate to plain redux.
 */

export const notificationSlice = createSlice({
  name: "notification",
  initialState,
  reducers: {
    addNotification(
      state: NotificationState,
      {
        payload
      }: PayloadAction<{
        message: string;
        details?: ApiError;
        variant: VariantType;
      }>
    ) {
      const key =
        payload.details && payload.details.timestamp
          ? new Date(payload.details.timestamp as string).getTime()
          : new Date().getTime();
      state.notifications.push({
        key: key + Math.random(),
        message: payload.message,
        details: payload.details,
        dismissed: false,
        variant: payload.variant
      });
    },
    closeNotification(
      state: NotificationState,
      { payload }: PayloadAction<{ key?: number }>
    ) {
      state.notifications = state.notifications.map(noti =>
        payload.key === undefined || noti.key === payload.key
          ? { ...noti, dismissed: true }
          : { ...noti }
      );
    },
    removeNotification(
      state: NotificationState,
      { payload }: PayloadAction<{ key: number }>
    ) {
      state.notifications.filter(noti => noti.key !== payload.key);
    }
  }
});

export const {
  addNotification,
  closeNotification,
  removeNotification
} = notificationSlice.actions;

export default notificationSlice.reducer;
