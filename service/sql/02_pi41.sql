CREATE TABLE IF NOT EXISTS `tblTEJustification` (
  `ID` int(10) NOT NULL AUTO_INCREMENT,
  `TEID` int(10) NOT NULL,
  `Type` varchar(10) NOT NULL,
  `Justification` text,
  `CreateBy` varchar(40) NOT NULL,
  `CreateDate` timestamp NOT NULL,
  `UpdateBy` varchar(40) NOT NULL,
  `UpdateDate` timestamp NOT NULL,
  PRIMARY KEY (`ID`),
  KEY idx_TEID (TEID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE `tblOvTrvl`
    ADD COLUMN HotelStar1 DECIMAL(2,1) NULL,
    ADD COLUMN HotelStar2 DECIMAL(2,1) NULL,
    ADD COLUMN HotelStar3 DECIMAL(2,1) NULL,
    ADD COLUMN GroupApproval tinyint(1) NULL;