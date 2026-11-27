import React from "react";
import {useDispatch, useSelector} from "react-redux";
import {RootState} from "../../../app/rootReducer";
import {fetchTEListByConditions, updateQueryParameters} from "../teSlice";
import StatusLabel from "../../../components/mui/StatusLabel";
import {useLocation} from "react-router-dom";
import {createStyles, makeStyles} from "@material-ui/styles";
import {Theme} from "@material-ui/core";
import {SearchResultRecordVo} from "../../../services/models";
import {formatDate, openNewWindow} from "../../../app/constants";
import MuiDataTable from "../../../components/mui/MuiDataTable";
import Amount from "../../../components/mui/Amount";

const useStyles = makeStyles((theme: Theme) =>
  createStyles({
    root: {
      width: "100%",
      marginTop: theme.spacing(3)
    },
    link: {
      color: "blue",
      cursor: "pointer",
      textDecoration: "none",
      "&:hover": {
        textDecoration: "underline",
        textDecorationColor: "blue"
      }
    },
    even: {
      backgroundColor: "#f9f9f9"
    },
    odd: {
      backgroundColor: "white"
    },
    currency: {
      paddingLeft: "1em"
    }
  })
);

const RequestsTable = (props: { index: number }) => {
  const classes = useStyles();

  const dispatch = useDispatch();

  const location = useLocation();

  const { query, isTableLoading } = useSelector((state: RootState) => {
    return { ...state.te };
  });

  const path =
    props.index === 0
      ? "te"
      : props.index === 1
      ? "te"
      : props.index === 2
      ? "te"
      : props.index === 3
      ? "viewonly"
      : "te";

  const columns = [
    {
      field: "refNo",
      title: "Ref No.",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return (
          <span
            className={classes.link}
            onClick={() =>
              openNewWindow(`${path}/${data.id}`, data.refNo || "")
            }
          >
            {data.refNo}
          </span>
        );
      },
      align: "left" as "left",
      variant: "head" as "head",
      cellProps: { align: "left" as "left" }
    },
    {
      field: "requester",
      title: "Requester",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return data.requester
          ? `${data.requester.staffNameLast}, ${data.requester.staffNickname ||
              ""} ${data.requester.staffNameFirst}`
          : "";
      },
      align: "left" as "left",
      variant: "head" as "head",
      cellProps: { align: "left" as "left" }
    },
    {
      field: "requestDate",
      title: "Request Date",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return data.requestDate ? formatDate(data.requestDate) : undefined;
      },
      align: "left" as "left",
      variant: "head" as "head",
      cellProps: { align: "left" as "left" }
    },
    {
      field: "startDate",
      title: "Start Date",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return data.startDate || "";
      },
      align: "left" as "left",
      variant: "head" as "head",
      cellProps: { align: "left" as "left" }
    },
    {
      field: "destinationCountries",
      title: "Country",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return data.destinationCountries &&
          data.destinationCountries.length > 0 &&
          data.destinationCountries[0]
          ? data.destinationCountries[0].countryName
          : "";
      },
      align: "left" as "left",
      variant: "head" as "head",
      cellProps: { align: "left" as "left" }
    },
    {
      field: "balance",
      title: "Balance",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return <Amount amount={data.balance ? data.balance.toLocaleString(undefined, {
          minimumFractionDigits: 2,
          maximumFractionDigits: 2
        }) : '0.00'} currencyCode={data.localCurrency} />
      },
      align: "right" as "right",
      variant: "head" as "head",
      cellProps: { align: "right" as "right" }
    },
    {
      field: "balanceUSD",
      title: "Balance USD",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return data.balanceUSD !== undefined
          ? `${data.balanceUSD.toLocaleString(undefined, {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
          })}`
          : 0.0;
      },
      align: "right" as "right",
      variant: "head" as "head",
      cellProps: { align: "right" as "right" }
    },
    {
      field: "formStatus",
      title: "Status",
      render: (field: string, title: string, data: SearchResultRecordVo) => {
        return <StatusLabel status={data.formStatus} />;
      },
      align: "left" as "left",
      variant: "head" as "head",
      cellProps: { align: "left" as "left" }
    }
  ];

  return (
    <MuiDataTable
      columns={columns}
      data={
        query &&
        query[props.index] &&
        query[props.index].result &&
        query[props.index].result.data
          ? query[props.index].result.data
          : []
      }
      dataKey="id"
      totalCount={query[props.index].result.totalCount || 0}
      loading={isTableLoading[props.index]}
      order={
        (query[props.index].params.sortDirection as string) === "asc"
          ? "asc"
          : (query[props.index].params.sortDirection as string) === "desc"
          ? "desc"
          : false
      }
      orderBy={(query[props.index].params.sortBy as string) || undefined}
      page={query[props.index].result.page || 0}
      pageSize={(query[props.index].params.limit as number) || 25}
      onOrderChange={(event, field, direction) => {
        const newParams =
          field === undefined || direction === false
            ? {
                sortBy: null,
                sortDirection: null
              }
            : {
                sortBy: field,
                sortDirection: direction ? (direction as string) : null
              };

        dispatch(
          updateQueryParameters(location.search, newParams, props.index)
        );
        dispatch(fetchTEListByConditions(props.index));
      }}
      onPageChange={(event: unknown, newPage: number, rowsPerPage: number) => {
        dispatch(
          updateQueryParameters(
            location.search,
            {
              offset: newPage * rowsPerPage,
              limit: rowsPerPage
            },
            props.index
          )
        );
        dispatch(fetchTEListByConditions(props.index));
      }}
      onPageSizeChange={(
        event: React.ChangeEvent<HTMLInputElement>,
        previousSize: number,
        newSize: number
      ) => {
        dispatch(
          updateQueryParameters(
            location.search,
            { limit: newSize, offset: 0 },
            props.index
          )
        );
        dispatch(fetchTEListByConditions(props.index));
      }}
      rowsPerPageOptions={[25, 50, 100]}
      stripeColors={["white", "#fafafa"]}
    />
  );
};
export default RequestsTable;
