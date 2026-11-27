import React from "react";
import ReactDOM from "react-dom";
import "../../index.css";
import {Provider} from "react-redux";
import store from "../store";
import {history} from "../rootReducer";
import {ModalProvider} from "react-modal-hook";
import {TransitionGroup} from "react-transition-group";
import App from "../App";

it("renders without crashing", () => {
  const div = document.createElement("div");
  ReactDOM.render(
    <div>
      <Provider store={store}>
        <ModalProvider container={TransitionGroup}>
          <App history={history} />
        </ModalProvider>
      </Provider>
    </div>,
    div
  );
  ReactDOM.unmountComponentAtNode(div);
});
