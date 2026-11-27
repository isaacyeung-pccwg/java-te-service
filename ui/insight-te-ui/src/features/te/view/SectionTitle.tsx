import React, {memo} from "react";
import {Typography} from "@material-ui/core";

const SectionTitle: React.FC<React.HTMLAttributes<HTMLDivElement>> = ({
  children,
  className
}) => {
  return (
    <Typography variant="h5" component="p" className={className}>
      {children}
    </Typography>
  );
};

export default memo(SectionTitle);
