import React from "react";
import ReactDOM from "react-dom";
import "./index.css";
import App from "./app/App";
//import * as serviceWorker from "./serviceWorker";
import {Provider} from "react-redux";
import store from "./app/store";
import {history} from "./app/rootReducer";
import {ModalProvider} from "react-modal-hook";
import {TransitionGroup} from "react-transition-group";

require("typeface-open-sans");

ReactDOM.render(
  <div>
    <Provider store={store}>
      <ModalProvider container={TransitionGroup}>
        <App history={history} />
      </ModalProvider>
    </Provider>
  </div>,
  document.getElementById("root")
);

// If you want your app to work offline and load faster, you can change
// unregister() to register() below. Note this comes with some pitfalls.
// Learn more about service workers: https://bit.ly/CRA-PWA
//serviceWorker.unregister();
