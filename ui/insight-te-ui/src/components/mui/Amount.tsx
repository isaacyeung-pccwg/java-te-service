import React, {memo} from "react";

interface IAmountProps {
  amount?: string;
  currencyCode?: string;
}
const Amount = (props: IAmountProps) => {
  const { amount, currencyCode } = props;


  return (
      <React.Fragment>
        <span>{amount}</span>
        <span style={{display: 'inline-block', width: '3em'}}>{currencyCode}</span>
      </React.Fragment>
  );
};
export default memo(Amount);
