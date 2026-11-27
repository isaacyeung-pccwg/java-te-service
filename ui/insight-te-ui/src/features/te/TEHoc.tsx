import React, {useEffect, useState} from "react";
import {fetchTEByIdPromise} from "./teSlice";
import {useSelector} from "react-redux";
import {TravelAndEntertainmentVo} from "../../services/models";
import {TE_STATUS, useReduxDispatch} from "../../app/constants";
import EditTE from "./edit/EditTE";
import Loading from "../../components/mui/Loading";
import {RootState} from "../../app/rootReducer";
import ViewTE from "./view/ViewTE";

const TEHoc = (props: { teId?: number }) => {
    const {teId} = props;
    const dispatch = useReduxDispatch();

    const [resolved, setResolved] = useState<boolean>(false);

    useEffect(() => {
        if (teId && !resolved) {
            dispatch(fetchTEByIdPromise(teId)).then(() => {
                setResolved(true);
            });
        }
    }, [dispatch, teId, resolved]);

    const currentUser = useSelector((state: RootState) => {
        return state.te.currentUser;
    });

    const te = useSelector((state: RootState) => {
        return state.te.tes[teId === undefined || teId <= 0 ? 0 : teId]
    });


    const isEditable = (te?: TravelAndEntertainmentVo) => {
        return (
            te &&
            te.requester &&
            currentUser &&
            te.requester === currentUser.loginName &&
            te.formStatus === TE_STATUS.saved
        );
    };

    return resolved ? (
        isEditable(te) ? (
            <EditTE
                id={teId}
                availableActions={["save", "print", "cancel", "submit", "exit"]}
            />
        ) : (
            <ViewTE
                teId={teId || 0}
                availableActions={[
                    "approve",
                    "deny",
                    "createSub",
                    "hold",
                    "print",
                    "cancel",
                    "exit"
                ]}
            />
        )
    ) : (
        <Loading/>
    );
};

export default TEHoc;
