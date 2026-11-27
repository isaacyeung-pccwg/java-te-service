import React from "react";
import {createMuiTheme, MuiThemeProvider} from "@material-ui/core/styles";
import CssBaseline from "@material-ui/core/CssBaseline";

const theme = createMuiTheme({
  palette: {
    primary: {
      main: "#660066"
    },
    secondary: {
      main: "#d4d4d4"
    },
    action: {
      hover: "#d4d4d4"
    }
  },
  overrides: {
    MuiInputBase: {
      input: {
        color: "black"
      }
    },
    MuiButton: {
      root: {
        textTransform: "none",
      }
    },
    MuiButtonGroup: {
      root: {
        maxHeight: 42
      }
    },
    MuiCardHeader: {
      subheader: {
        fontSize: "0.8em"
      }
    },
    MuiList: {
      padding: {
        paddingTop: 0,
        paddingBottom: 0
      }
    },
    MuiListItem: {
      root: {
        paddingTop: 0,
        paddingBottom: 0
      }
    },
    MuiTableCell: {
      root: {
        borderLeft: "none",
        padding: "14px 14px 14px 14px;"
      },
      head: {
        fontSize: "1em"
      }
    },
    MuiFormLabel: {
      root: {
        color: "black"
      }
    },
    MuiSnackbarContent: {
      message: {
        width: "100%"
      }
    },
    MuiTableHead: {
      root: {
        borderBottom: "2px solid #4F5053"
      }
    },
    MuiTableSortLabel: {
      root: {
        color: "black",
        fontWeight: "bold"
      }
    },
    MuiTooltip: {
      tooltip: {
        backgroundColor: "white",
        color: "black",
        maxWidth: 220,
        border: "1px solid #dadde9"
      }
    },
    MuiTypography: {
      colorTextSecondary: {
        color: "black"
      },
      button: {
        textTransform: "none"
      }
    }
  },
  typography: {
    fontFamily: '"Open Sans",open-sans,sans-serif',
    fontSize: 14,
    fontWeightRegular: "normal",
    htmlFontSize: 16,
    button: {
      textTransform: "none"
    }
  }
});

function withTheme<P>(Component: React.ComponentType<P>) {
  function WithTheme(props: P) {
    return (
      <MuiThemeProvider theme={theme}>
        <CssBaseline />
        <Component {...props} />
      </MuiThemeProvider>
    );
  }

  return WithTheme;
}

export default withTheme;
