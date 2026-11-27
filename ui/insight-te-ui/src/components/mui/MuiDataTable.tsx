import React, {useState} from "react";
import {createStyles, lighten, makeStyles, Theme, useTheme} from "@material-ui/core/styles";
import Table from "@material-ui/core/Table";
import TableBody from "@material-ui/core/TableBody";
import TableCell, {SortDirection, TableCellProps} from "@material-ui/core/TableCell";
import TableHead from "@material-ui/core/TableHead";
import TablePagination from "@material-ui/core/TablePagination";
import TableRow from "@material-ui/core/TableRow";
import TableSortLabel from "@material-ui/core/TableSortLabel";
import Toolbar from "@material-ui/core/Toolbar";
import Typography from "@material-ui/core/Typography";
import Paper from "@material-ui/core/Paper";
import {IconButton} from "@material-ui/core";
import FirstPageIcon from "@material-ui/icons/FirstPage";
import KeyboardArrowLeft from "@material-ui/icons/KeyboardArrowLeft";
import KeyboardArrowRight from "@material-ui/icons/KeyboardArrowRight";
import LastPageIcon from "@material-ui/icons/LastPage";
import {OverlayLoading} from "./OverlayLoading";

const defaultStripeColors = ["white", "white"];

export interface RowData {
  [key: string]: any;
}

export interface ColumnData extends TableCellProps {
  field: string;
  title: string;
  cellProps?: TableCellProps;
  render?(field: string, title: string, data: RowData): any;
}

interface MuiDataTableHeadProps {
  classes?: Record<string, string>;
  onRequestSort?: (
    event: React.MouseEvent<unknown>,
    property: string,
    direction: SortDirection
  ) => void;
  order?: SortDirection;
  orderBy?: string;
  columns: ColumnData[];
}

function MuiDataTableHead(props: MuiDataTableHeadProps) {
  const { classes, columns, order, orderBy, onRequestSort } = props;
  const [sortBy, setSortBy] = useState<string | undefined>(orderBy);
  const [sortDirection, setSortDirection] = useState<SortDirection>(
    order || false
  );

  const createSortHandler = (property: string) => (
    event: React.MouseEvent<unknown>
  ) => {
    setSortBy(property);
    let newDirection: SortDirection = false;
    if (sortDirection === false) {
      newDirection = "asc";
    } else if (sortDirection === "asc") {
      newDirection = "desc";
    } else if (sortDirection === "desc") {
      newDirection = false;
    }
    setSortDirection(newDirection);
    if (onRequestSort) {
      onRequestSort(event, property || "", newDirection);
    }
  };

  return (
    <TableHead>
      <TableRow>
        {columns.map(col => {
          const { field, title, cellProps, render, ...headerCellProps } = col;
          return (
            <TableCell
              {...headerCellProps}
              key={col.field}
              sortDirection={sortBy === col.field ? sortDirection : false}
              onClick={createSortHandler(col.field)}
              style={{ cursor: "pointer", borderBottom: "2px solid black", fontWeight: "bold"}}
            >
              {sortBy !== undefined && sortDirection !== false ? (
                <TableSortLabel
                  active={sortBy === col.field}
                  direction={sortDirection}
                >
                  {col.title}
                  {sortBy === col.id && (
                    <span
                      className={classes ? classes.visuallyHidden : undefined}
                    >
                      {sortDirection === "desc"
                        ? "sorted descending"
                        : "sorted ascending"}
                    </span>
                  )}
                </TableSortLabel>
              ) : (
                col.title
              )}
            </TableCell>
          );
        })}
      </TableRow>
    </TableHead>
  );
}

const useToolbarStyles = makeStyles((theme: Theme) =>
  createStyles({
    root: {
      paddingLeft: theme.spacing(2),
      paddingRight: theme.spacing(1)
    },
    highlight:
      theme.palette.type === "light"
        ? {
            color: theme.palette.secondary.main,
            backgroundColor: lighten(theme.palette.secondary.light, 0.85)
          }
        : {
            color: theme.palette.text.primary,
            backgroundColor: theme.palette.secondary.dark
          },
    title: {
      flex: "1 1 100%"
    }
  })
);

interface MuiDataTableToolbarProps {
  caption?: string;
}

const MuiDataTableToolbar = (props: MuiDataTableToolbarProps) => {
  const classes = useToolbarStyles();
  const { caption } = props;

  return (
    <Toolbar className={classes.root}>
      {caption && (
        <Typography className={classes.title} variant="h6" id="tableTitle">
          {caption}
        </Typography>
      )}
    </Toolbar>
  );
};

const useStyles = (stripeColors: string[]) =>
  makeStyles((theme: Theme) => {
    return {
      root: {
        width: "100%",
        marginTop: theme.spacing(3)
      },
      paper: {
        width: "100%",
        marginBottom: theme.spacing(2),
        position: "relative"
      },
      table: {
        minWidth: 750
      },
      tableHeader: {
        cursor: "pointer"
      },
      tableWrapper: {
        overflowX: "auto",
        overflowY: "auto",
        maxHeight: 600
      },
      visuallyHidden: {
        border: 0,
        clip: "rect(0 0 0 0)",
        height: 1,
        margin: -1,
        overflow: "hidden",
        padding: 0,
        position: "absolute",
        top: 20,
        width: 1
      },
      rowOdd: {
        backgroundColor: stripeColors[0]
      },
      rowEven: {
        backgroundColor: stripeColors[1]
      }
    };
  });

const useStyles1 = makeStyles((theme: Theme) =>
  createStyles({
    root: {
      flexShrink: 0,
      marginLeft: theme.spacing(2.5)
    }
  })
);

interface TablePaginationActionsProps {
  count: number;
  page: number;
  rowsPerPage: number;
  onChangePage: (
    event: React.MouseEvent<HTMLButtonElement>,
    newPage: number
  ) => void;
}

function TablePaginationActions(props: TablePaginationActionsProps) {
  const classes = useStyles1();
  const theme = useTheme();
  const { count, page, rowsPerPage, onChangePage } = props;

  const handleFirstPageButtonClick = (
    event: React.MouseEvent<HTMLButtonElement>
  ) => {
    onChangePage(event, 0);
  };

  const handleBackButtonClick = (
    event: React.MouseEvent<HTMLButtonElement>
  ) => {
    onChangePage(event, page - 1);
  };

  const handleNextButtonClick = (
    event: React.MouseEvent<HTMLButtonElement>
  ) => {
    onChangePage(event, page + 1);
  };

  const handleLastPageButtonClick = (
    event: React.MouseEvent<HTMLButtonElement>
  ) => {
    onChangePage(event, Math.max(0, Math.ceil(count / rowsPerPage) - 1));
  };

  return (
    <div className={classes.root}>
      <IconButton
        onClick={handleFirstPageButtonClick}
        disabled={page === 0}
        aria-label="first page"
      >
        {theme.direction === "rtl" ? <LastPageIcon /> : <FirstPageIcon />}
      </IconButton>
      <IconButton
        onClick={handleBackButtonClick}
        disabled={page === 0}
        aria-label="previous page"
      >
        {theme.direction === "rtl" ? (
          <KeyboardArrowRight />
        ) : (
          <KeyboardArrowLeft />
        )}
      </IconButton>
      <IconButton
        onClick={handleNextButtonClick}
        disabled={page >= Math.ceil(count / rowsPerPage) - 1}
        aria-label="next page"
      >
        {theme.direction === "rtl" ? (
          <KeyboardArrowLeft />
        ) : (
          <KeyboardArrowRight />
        )}
      </IconButton>
      <IconButton
        onClick={handleLastPageButtonClick}
        disabled={page >= Math.ceil(count / rowsPerPage) - 1}
        aria-label="last page"
      >
        {theme.direction === "rtl" ? <FirstPageIcon /> : <LastPageIcon />}
      </IconButton>
    </div>
  );
}

interface MuiDatatableProps
  extends MuiDataTableHeadProps,
    MuiDataTableToolbarProps {
  data?: RowData[];
  dataKey?: string;
  totalCount?: number;
  loading?: boolean;
  page?: number;
  pageSize?: number;
  onOrderChange?(
    event: unknown,
    fieldName: string | undefined,
    direction: SortDirection
  ): void;
  onPageSizeChange?(
    event: React.ChangeEvent<HTMLInputElement>,
    previousSize: number,
    newSize: number
  ): void;
  onPageChange?(event: unknown, newPage: number, rowsPerPage: number): void;
  rowsPerPageOptions?: number[];
  stripeColors?: string[];
  showTopToolBar?: boolean;
  theme?: Theme;
}

export default function MuiDataTable(props: MuiDatatableProps) {
  const {
    caption,
    data,
    dataKey,
    columns,
    totalCount,
    loading,
    page,
    pageSize,
    onOrderChange,
    onPageChange,
    onPageSizeChange,
    rowsPerPageOptions,
    stripeColors,
    showTopToolBar,
    theme
  } = props;

  const classes = useStyles(stripeColors || defaultStripeColors)();
  const defaultTheme = useTheme();
  const [rowsPerPage, setRowsPerPage] = React.useState(pageSize || 25);

  const handleRequestSort = (
    event: React.MouseEvent<unknown>,
    property: string | undefined,
    direction: SortDirection
  ) => {
    if (onOrderChange) {
      onOrderChange(event, property, direction);
    }
  };

  const handleChangePage = (event: unknown, newPage: number) => {
    if (onPageChange) {
      onPageChange(event, newPage, rowsPerPage);
    }
  };

  const handleChangeRowsPerPage = (
    event: React.ChangeEvent<HTMLInputElement>
  ) => {
    const newSize = parseInt(event.target.value, 10);
    if (onPageSizeChange) {
      onPageSizeChange(event, rowsPerPage, newSize);
    }
    setRowsPerPage(newSize);
  };

  return (
    <div className={classes.root}>
      <Paper className={classes.paper}>
        {(showTopToolBar || caption) && (
          <MuiDataTableToolbar caption={caption} />
        )}
        <div className={classes.tableWrapper}>
          <Table
            className={classes.table}
            aria-labelledby="tableTitle"
            size="small"
            aria-label="data table"
            stickyHeader
          >
            <MuiDataTableHead
              classes={classes}
              onRequestSort={handleRequestSort}
              columns={columns}
            />
            <TableBody>
              {(data || []).map((row, index) => {
                return (
                  <TableRow
                    hover
                    tabIndex={-1}
                    key={row[dataKey || ""]}
                    className={
                      index % 2 === 0 ? classes.rowEven : classes.rowOdd
                    }
                  >
                    {columns.map((col, index) => {
                      return (
                        <TableCell
                          {...col.cellProps}
                          key={row[dataKey || ""] + "-" + col.field}
                        >
                          {col.render
                            ? col.render(col.field, col.title, row)
                            : row[col.field]}
                        </TableCell>
                      );
                    })}
                  </TableRow>
                );
              })}
            </TableBody>
          </Table>
        </div>
        <TablePagination
          rowsPerPageOptions={rowsPerPageOptions || [10, 20, 50]}
          component="div"
          count={totalCount || 0}
          rowsPerPage={rowsPerPage}
          page={page === undefined ? 0 : page}
          onChangePage={handleChangePage}
          onChangeRowsPerPage={handleChangeRowsPerPage}
          ActionsComponent={TablePaginationActions}
        />
        {loading && (
          <div
            style={{
              position: "absolute",
              top: 0,
              left: 0,
              height: "100%",
              width: "100%",
              zIndex: 11
            }}
          >
            <OverlayLoading theme={theme || defaultTheme} />
          </div>
        )}
      </Paper>
    </div>
  );
}
