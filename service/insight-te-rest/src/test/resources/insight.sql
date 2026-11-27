-- MySQL dump 10.13  Distrib 8.0.17, for Linux (x86_64)
--
-- Host: 192.168.79.51    Database: WebHynet
-- ------------------------------------------------------
-- Server version	5.7.27

SET sql_mode = '';
--
-- Table structure for table `tblApprover`
--


CREATE TABLE `tblApprover`
(
    `LoginName` varchar(12) NOT NULL DEFAULT '',
    `Approver`  varchar(12) NOT NULL DEFAULT '',
    `Type`      char(2)     NOT NULL DEFAULT '',
    `Form`      char(2)     NOT NULL DEFAULT '',
    `AutoIncID` int(11)     NOT NULL AUTO_INCREMENT,
    PRIMARY KEY (`AutoIncID`)
);

--
-- Table structure for table `tblAuditLog`
--


CREATE TABLE `tblAuditLog`
(
    `ID`              int(11)       NOT NULL AUTO_INCREMENT,
    `User`            varchar(12)   NOT NULL,
    `RequestURL`      varchar(1024) NOT NULL,
    `RequestMethod`   varchar(10)   NOT NULL,
    `RequestTime`     datetime      NOT NULL,
    `RequestPayload`  varchar(1024) DEFAULT NULL,
    `ResponsePayload` varchar(1024) DEFAULT NULL,
    `ResponseStatus`  int(3)        NOT NULL,
    `ResponseTime`    datetime      NOT NULL,
    `RequestIPAddr`   varchar(15)   DEFAULT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblBRBudget`
--


CREATE TABLE `tblBRBudget`
(
    `ID`                    int(10) unsigned NOT NULL AUTO_INCREMENT,
    `SalesProjectID`        varchar(20)               DEFAULT NULL,
    `ProjectNum`            varchar(20)               DEFAULT NULL,
    `ProjectName`           varchar(50)               DEFAULT NULL,
    `Description`           varchar(255)              DEFAULT NULL,
    `Justification`         varchar(255)              DEFAULT NULL,
    `ImpactDesc`            varchar(255)              DEFAULT NULL,
    `ProjectTargetRFS`      date                      DEFAULT NULL,
    `RequestedCapEx`        decimal(15, 4)            DEFAULT '0.0000',
    `ApprovedCapEx`         decimal(15, 4)            DEFAULT '0.0000',
    `SpentCapEx`            decimal(15, 4)            DEFAULT '0.0000',
    `AllocatedCapEx`        decimal(15, 4)            DEFAULT '0.0000',
    `RequestedOpEx`         decimal(15, 4)            DEFAULT '0.0000',
    `ApprovedOpEx`          decimal(15, 4)            DEFAULT '0.0000',
    `SpentOpEx`             decimal(15, 4)            DEFAULT '0.0000',
    `AllocatedOpEx`         decimal(15, 4)            DEFAULT '0.0000',
    `CurrentStep`           int(10) unsigned          DEFAULT NULL,
    `BRStatus`              varchar(50)               DEFAULT NULL,
    `ProjectManager`        varchar(20)               DEFAULT NULL,
    `ProjectInitiator`      varchar(20)               DEFAULT NULL,
    `ProjectSponsor`        varchar(20)               DEFAULT NULL,
    `CreateUser`            varchar(20)               DEFAULT NULL,
    `CreateDate`            datetime                  DEFAULT NULL,
    `LastUpdUser`           varchar(20)               DEFAULT NULL,
    `LastUpdDate`           datetime                  DEFAULT NULL,
    `OriginalBRNo`          int(10)                   DEFAULT NULL,
    `OTNo`                  int(6)                    DEFAULT NULL,
    `ContinueFlag`          int(1)                    DEFAULT NULL,
    `MasterBR`              int(10)          NOT NULL DEFAULT '0',
    `UrgentFlag`            int(1)           NOT NULL DEFAULT '0',
    `PriorityJustification` text,
    `isEGGenerated`         int(1)           NOT NULL DEFAULT '0',
    `EGGeneratedUser`       varchar(20)               DEFAULT NULL,
    `EGGeneratedDate`       datetime                  DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `OTNo` (`OTNo`)
);

--
-- Table structure for table `tblBRBudgetLine`
--


CREATE TABLE `tblBRBudgetLine`
(
    `ID`             int(10) unsigned NOT NULL AUTO_INCREMENT,
    `BRID`           int(10) unsigned DEFAULT NULL,
    `MALineID`       int(10)          DEFAULT NULL,
    `LineNum`        int(10)          DEFAULT NULL,
    `OrderType`      varchar(10)      DEFAULT NULL,
    `BudgetType`     varchar(10)      DEFAULT NULL,
    `VendorCode`     varchar(100)     DEFAULT NULL,
    `NewVendorName`  varchar(50)      DEFAULT NULL,
    `CostType`       varchar(100)     DEFAULT NULL,
    `CostCat`        varchar(100)     DEFAULT NULL,
    `CostSubcat`     varchar(100)     DEFAULT NULL,
    `Nomenclate`     varchar(255)     DEFAULT NULL,
    `SRNum`          varchar(10)      DEFAULT NULL,
    `Description`    varchar(255)     DEFAULT NULL,
    `CCC`            varchar(10)      DEFAULT NULL,
    `SignedCo`       int(2)           DEFAULT NULL,
    `FromAddress1`   varchar(100)     DEFAULT NULL,
    `FromAddress2`   varchar(100)     DEFAULT NULL,
    `FromAddress3`   varchar(100)     DEFAULT NULL,
    `FromCountry`    varchar(100)     DEFAULT NULL,
    `FromCity`       varchar(100)     DEFAULT NULL,
    `ToAddress1`     varchar(100)     DEFAULT NULL,
    `ToAddress2`     varchar(100)     DEFAULT NULL,
    `ToAddress3`     varchar(100)     DEFAULT NULL,
    `ToCountry`      varchar(100)     DEFAULT NULL,
    `ToCity`         varchar(100)     DEFAULT NULL,
    `Currency`       varchar(3)       DEFAULT NULL,
    `ExRate_USD`     decimal(8, 4)    DEFAULT NULL,
    `UnitCost`       decimal(15, 4)   DEFAULT NULL,
    `UOM`            varchar(2)       DEFAULT NULL,
    `Quantity`       decimal(15, 4)   DEFAULT NULL,
    `ContractPeriod` decimal(15, 4)   DEFAULT NULL,
    `ContractStart`  date             DEFAULT NULL,
    `ContractEnd`    date             DEFAULT NULL,
    `WONum`          varchar(8)       DEFAULT NULL,
    `RefNum`         varchar(50)      DEFAULT NULL,
    `CreateUser`     varchar(20)      DEFAULT NULL,
    `CreateDate`     datetime         DEFAULT NULL,
    `LastUpdUser`    varchar(20)      DEFAULT NULL,
    `LastUpdDate`    datetime         DEFAULT NULL,
    `PrevCostItemID` int(10) unsigned DEFAULT NULL,
    `CostSaving`     decimal(15, 4)   DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `idx_BRID` (`BRID`)
);

--
-- Table structure for table `tblBudget_detail`
--


CREATE TABLE `tblBudget_detail`
(
    `ID`            int(10) unsigned NOT NULL AUTO_INCREMENT,
    `BRID`          int(10) unsigned DEFAULT NULL,
    `InvoiceLine`   int(10) unsigned DEFAULT NULL,
    `Description`   varchar(60)      DEFAULT NULL,
    `Quantity`      decimal(15, 4)   DEFAULT NULL,
    `LineStatus`    varchar(20)      DEFAULT NULL,
    `CurrentStep`   int(10) unsigned DEFAULT NULL,
    `CreateUser`    varchar(20)      DEFAULT NULL,
    `CreateDate`    datetime         DEFAULT NULL,
    `LastUpdUser`   varchar(20)      DEFAULT NULL,
    `LastUpdDate`   datetime         DEFAULT NULL,
    `BudgetType`    varchar(10)      DEFAULT NULL,
    `VendorCode`    varchar(10)      DEFAULT NULL,
    `NewVendorName` varchar(50)      DEFAULT NULL,
    `CostType`      varchar(10)      DEFAULT NULL,
    `CostCat`       varchar(10)      DEFAULT NULL,
    `CostSubcat`    varchar(10)      DEFAULT NULL,
    `Nomenclate`    varchar(255)     DEFAULT NULL,
    `SRNum`         varchar(10)      DEFAULT NULL,
    `FromLocation`  varchar(100)     DEFAULT NULL,
    `ToLocation`    varchar(100)     DEFAULT NULL,
    `Currency`      varchar(3)       DEFAULT NULL,
    `UnitCost`      decimal(15, 4)   DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `InvoiceID` (`BRID`)
);

--
-- Table structure for table `tblBudget_header`
--


CREATE TABLE `tblBudget_header`
(
    `ID`               int(10) unsigned NOT NULL AUTO_INCREMENT,
    `CreateUser`       varchar(12)    DEFAULT NULL,
    `CreateDate`       datetime       DEFAULT NULL,
    `LastUpdUser`      varchar(12)    DEFAULT NULL,
    `LastUpdDate`      datetime       DEFAULT NULL,
    `ProjectNum`       varchar(20)    DEFAULT NULL,
    `ProjectName`      varchar(50)    DEFAULT NULL,
    `Description`      varchar(255)   DEFAULT NULL,
    `Justification`    varchar(255)   DEFAULT NULL,
    `ImpactDesc`       varchar(255)   DEFAULT NULL,
    `RequestedCapEx`   decimal(15, 4) DEFAULT NULL,
    `ApprovedCapEx`    decimal(15, 4) DEFAULT NULL,
    `SpentCapEx`       decimal(15, 4) DEFAULT NULL,
    `RequestedOpEx`    decimal(15, 4) DEFAULT NULL,
    `ApprovedOpEx`     decimal(15, 4) DEFAULT NULL,
    `SpentOpEx`        decimal(15, 4) DEFAULT NULL,
    `CurrentStep`      int(10)        DEFAULT NULL,
    `BRStatus`         varchar(10)    DEFAULT NULL,
    `ProjectManager`   varchar(20)    DEFAULT NULL,
    `ProjectInitiator` varchar(20)    DEFAULT NULL,
    `ProjectSponsor`   varchar(20)    DEFAULT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblCAOffice`
--


CREATE TABLE `tblCAOffice`
(
    `CountryID`   char(3)       NOT NULL DEFAULT '',
    `Address`     varchar(250)  NOT NULL DEFAULT '',
    `Phone`       varchar(20)   NOT NULL DEFAULT '',
    `Fax`         varchar(20)   NOT NULL DEFAULT '',
    `WeekEnd1`    char(1)                DEFAULT NULL,
    `WeekEnd2`    char(1)                DEFAULT NULL,
    `EmailGp`     varchar(20)   NOT NULL DEFAULT '',
    `Email`       varchar(50)   NOT NULL DEFAULT '',
    `Hr_Diff_wHK` decimal(8, 2) NOT NULL DEFAULT '0.00',
    PRIMARY KEY (`CountryID`)
);

--
-- Table structure for table `tblCity`
--


CREATE TABLE `tblCity`
(
    `ID`          int(10)     NOT NULL AUTO_INCREMENT,
    `CityCode`    varchar(7)  NOT NULL DEFAULT '',
    `CityName`    varchar(50)          DEFAULT NULL,
    `CountryID`   char(3)              DEFAULT NULL,
    `Region`      varchar(30) NOT NULL,
    `Latitude`    decimal(5, 2)        DEFAULT NULL,
    `Longitude`   decimal(5, 2)        DEFAULT NULL,
    `Active`      int(11)     NOT NULL,
    `CreateDate`  datetime             DEFAULT NULL,
    `CreateUser`  varchar(12)          DEFAULT NULL,
    `LastUpdDate` datetime             DEFAULT NULL,
    `LastUpdUser` varchar(12)          DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `CityCode` (`CityCode`),
    KEY `CountryID` (`CountryID`)
);

--
-- Table structure for table `tblCountry`
--


CREATE TABLE `tblCountry`
(
    `CountryName`   varchar(100) NOT NULL DEFAULT '',
    `ID`            char(3)      NOT NULL DEFAULT '',
    `FinCtyCode`    varchar(5)   NOT NULL DEFAULT '',
    `Currency`      char(3)      NOT NULL DEFAULT '',
    `Nationality`   varchar(200) NOT NULL DEFAULT '',
    `BillAvailable` char(1)      NOT NULL DEFAULT 'N',
    `Latitude`      decimal(5, 2)         DEFAULT NULL,
    `Longitude`     decimal(5, 2)         DEFAULT NULL,
    `Region`        varchar(50)  NOT NULL,
    `EU`            int(1)       NOT NULL DEFAULT '0',
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblCountryISO`
--


CREATE TABLE `tblCountryISO`
(
    `countrycode`  varchar(3)   NOT NULL,
    `countrycode2` varchar(2)   NOT NULL,
    `CountryName`  varchar(100) DEFAULT NULL,
    `CountryCName` varchar(250) DEFAULT NULL,
    `region`       varchar(30)  NOT NULL,
    `subregion`    varchar(40)  NOT NULL,
    `IDD`          varchar(20)  NOT NULL,
    `EMEA`         varchar(10)  NOT NULL,
    `remark`       varchar(150) NOT NULL,
    PRIMARY KEY (`countrycode`),
    KEY `CityCode` (`countrycode`),
    KEY `CityName` (`CountryName`)
);

--
-- Table structure for table `tblDepartment`
--


CREATE TABLE `tblDepartment`
(
    `ID`       char(3)  NOT NULL DEFAULT '',
    `DeptName` char(50) NOT NULL DEFAULT '',
    `Active`   int(1)   NOT NULL DEFAULT '1',
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblExchange`
--


CREATE TABLE `tblExchange`
(
    `ID`             int(10)     NOT NULL AUTO_INCREMENT,
    `CurrencyFrom`   char(3)              DEFAULT NULL,
    `CurrencyTo`     char(3)              DEFAULT NULL,
    `Period`         datetime             DEFAULT NULL,
    `Rate`           decimal(16, 8)       DEFAULT NULL,
    `LastUpdatedBy`  varchar(12) NOT NULL DEFAULT '',
    `LastModifiedOn` datetime    NOT NULL DEFAULT '0000-00-00 00:00:00',
    PRIMARY KEY (`ID`),
    KEY `CurrencyFrom` (`CurrencyFrom`),
    KEY `CurrencyTo` (`CurrencyTo`)
);


--
-- Table structure for table `tblGenericCode`
--


CREATE TABLE `tblGenericCode`
(
    `ID`          int(10) unsigned NOT NULL AUTO_INCREMENT,
    `CodeType`    varchar(10)      DEFAULT NULL,
    `CodeCat`     varchar(12)      DEFAULT NULL,
    `FilterCode`  varchar(10)      DEFAULT NULL,
    `Sequence`    int(10) unsigned DEFAULT NULL,
    `CodeValue`   varchar(100)     DEFAULT NULL,
    `Description` varchar(255)     DEFAULT NULL,
    `ActiveFlag`  int(10) unsigned DEFAULT NULL,
    `CodeSubcat`  varchar(10)      DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `CodeType` (`CodeType`),
    KEY `CodeCat` (`CodeCat`),
    KEY `CodeValue` (`CodeValue`)
);

--
-- Table structure for table `tblGroups`
--


CREATE TABLE `tblGroups`
(
    `ID`                      varchar(20)  NOT NULL DEFAULT '',
    `GroupsDescription`       varchar(100) NOT NULL DEFAULT '',
    `Label`                   int(1)       NOT NULL DEFAULT '0',
    `budget_significance`     tinyint(1)   NOT NULL DEFAULT '0',
    `region_significance`     tinyint(1)   NOT NULL DEFAULT '0',
    `read_write`              tinyint(4)   NOT NULL DEFAULT '0',
    `GroupsDescriptionDetail` varchar(200) NOT NULL DEFAULT '',
    PRIMARY KEY (`ID`),
    KEY `Description` (`GroupsDescription`)
);

--
-- Table structure for table `tblHoliday`
--


CREATE TABLE `tblHoliday`
(
    `Holiday` date    NOT NULL DEFAULT '0000-00-00',
    `Country` char(3) NOT NULL DEFAULT '',
    PRIMARY KEY (`Holiday`, `Country`),
    KEY `Holiday` (`Holiday`, `Country`)
);

--
-- Table structure for table `tblOvTrvl`
--


CREATE TABLE `tblOvTrvl`
(
    `ID`             int(6)         NOT NULL AUTO_INCREMENT,
    `OTRefNo`        varchar(8)              DEFAULT NULL,
    `MasterOT`       int(6)                  DEFAULT NULL,
    `ReqDate`        datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `CreatedBy`      varchar(20)    NOT NULL DEFAULT '0',
    `Requester`      varchar(20)    NOT NULL DEFAULT '0',
    `Position`       varchar(20)    NOT NULL DEFAULT '0',
    `Department`     char(3)        NOT NULL DEFAULT '0',
    `LocalCcy`       char(3)        NOT NULL,
    `Class`          varchar(10)    NOT NULL DEFAULT '',
    `DateFrm1`       date                    DEFAULT NULL,
    `DateTo1`        date                    DEFAULT NULL,
    `Dest1`          char(3)        NOT NULL DEFAULT '',
    `City1`          varchar(80)             DEFAULT NULL,
    `Flight1`        decimal(6, 2)           DEFAULT NULL,
    `Reason1`        varchar(80)    NOT NULL,
    `Contact1`       varchar(50)    NOT NULL DEFAULT '',
    `HotelCh1`       decimal(15, 2)          DEFAULT NULL,
    `AirFare1`       decimal(15, 2)          DEFAULT NULL,
    `Entertainment1` decimal(15, 2)          DEFAULT NULL,
    `InlandExp1`     decimal(15, 2) NOT NULL,
    `RecreatExp1`    decimal(15, 2) NOT NULL,
    `SelfMealExp1`   decimal(15, 2) NOT NULL,
    `OtherTrvlExp1`  decimal(15, 2) NOT NULL,
    `DateFrm2`       date                    DEFAULT NULL,
    `DateTo2`        date                    DEFAULT NULL,
    `Dest2`          char(3)                 DEFAULT NULL,
    `City2`          varchar(80)             DEFAULT NULL,
    `Flight2`        decimal(6, 2)           DEFAULT NULL,
    `Reason2`        varchar(80)             DEFAULT NULL,
    `Contact2`       varchar(50)             DEFAULT NULL,
    `HotelCh2`       decimal(15, 2)          DEFAULT NULL,
    `AirFare2`       decimal(15, 2)          DEFAULT NULL,
    `Entertainment2` decimal(15, 2)          DEFAULT NULL,
    `InlandExp2`     decimal(15, 2) NOT NULL,
    `RecreatExp2`    decimal(15, 2) NOT NULL,
    `SelfMealExp2`   decimal(15, 2) NOT NULL,
    `OtherTrvlExp2`  decimal(15, 2) NOT NULL,
    `DateFrm3`       date                    DEFAULT NULL,
    `DateTo3`        date                    DEFAULT NULL,
    `Dest3`          char(3)                 DEFAULT NULL,
    `City3`          varchar(80)             DEFAULT NULL,
    `Flight3`        decimal(6, 2)           DEFAULT NULL,
    `Reason3`        varchar(80)             DEFAULT NULL,
    `Contact3`       varchar(50)             DEFAULT NULL,
    `HotelCh3`       decimal(15, 2)          DEFAULT NULL,
    `AirFare3`       decimal(15, 2)          DEFAULT NULL,
    `Entertainment3` decimal(15, 2)          DEFAULT NULL,
    `InlandExp3`     decimal(15, 2) NOT NULL,
    `RecreatExp3`    decimal(15, 2) NOT NULL,
    `SelfMealExp3`   decimal(15, 2) NOT NULL,
    `OtherTrvlExp3`  decimal(15, 2) NOT NULL,
    `Balance`        decimal(15, 2)          DEFAULT NULL,
    `AddRemark`      blob,
    `OthrExpDesc`    blob           NOT NULL,
    `CoverDuty`      varchar(12)    NOT NULL DEFAULT '',
    `NoOfApprover`   smallint(1)    NOT NULL DEFAULT '0',
    `Approver1`      varchar(20)    NOT NULL DEFAULT '0',
    `Date1`          datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `Status1`        char(1)        NOT NULL DEFAULT '0',
    `Approver2`      varchar(20)    NOT NULL DEFAULT '0',
    `Date2`          datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `Status2`        char(1)        NOT NULL DEFAULT '0',
    `Approver3`      varchar(20)    NOT NULL DEFAULT '0',
    `Date3`          datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `Status3`        char(1)        NOT NULL DEFAULT '0',
    `SalesApprover`  varchar(20)    NOT NULL,
    `Status4`        char(1)        NOT NULL DEFAULT '0',
    `Date4`          datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `BUCFO`          varchar(20)    NOT NULL,
    `Status5`        char(1)        NOT NULL DEFAULT '0',
    `Date5`          datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `CEO`            varchar(20)    NOT NULL,
    `Status6`        char(1)        NOT NULL DEFAULT '0',
    `Date6`          datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `ProcessedBy`    varchar(20)    NOT NULL DEFAULT '',
    `ProcessDate`    datetime       NOT NULL DEFAULT '0000-00-00 00:00:00',
    `ProcessStatus`  char(1)        NOT NULL DEFAULT '0',
    `FormStatus`     char(1)        NOT NULL DEFAULT '0',
    `HoldReason`     text           NOT NULL,
    `Appr_1st_Esc`   int(10)        NOT NULL DEFAULT '0',
    `Appr_n_Esc`     int(10)        NOT NULL DEFAULT '0',
    `Proc_1st_Esc`   int(10)        NOT NULL DEFAULT '0',
    `Proc_n_Esc`     int(10)        NOT NULL DEFAULT '0',
    `JoinEvent`      tinyint(1)              DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `ReqDate` (`ReqDate`),
    KEY `CreatedBy` (`CreatedBy`),
    KEY `Requester` (`Requester`),
    KEY `Approver1` (`Approver1`),
    KEY `Approver2` (`Approver2`),
    KEY `Approver3` (`Approver3`),
    KEY `OTRefNo` (`OTRefNo`),
    KEY `MasterOT` (`MasterOT`)
);

--
-- Table structure for table `tblPCActFlow`
--


CREATE TABLE `tblPCActFlow`
(
    `ID`          int(10) unsigned NOT NULL AUTO_INCREMENT,
    `LevelInd`    varchar(10)      NOT NULL,
    `ReferenceID` int(10) unsigned DEFAULT NULL,
    `Sequence`    int(10) unsigned DEFAULT NULL,
    `Role`        varchar(100)     NOT NULL,
    `ActionUser`  varchar(20)      DEFAULT NULL,
    `StatusName`  varchar(100)     DEFAULT NULL,
    `Amount1`     decimal(15, 4)   DEFAULT NULL,
    `Amount2`     decimal(15, 4)   DEFAULT NULL,
    `Filter1`     varchar(20)      DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `ReferenceID` (`ReferenceID`),
    KEY `Mod_Role_User` (`LevelInd`, `Role`, `ActionUser`),
    KEY `idx_LevelInd` (`LevelInd`),
    KEY `idx_Sequence` (`Sequence`),
    KEY `idx_Role` (`Role`),
    KEY `idx_ActionUser` (`ActionUser`),
    KEY `idx_Filter1` (`Filter1`),
    KEY `idx_RefID_Levelind_Role_Status` (`ReferenceID`, `LevelInd`, `Role`, `StatusName`),
    KEY `idx_ActionUser_Status` (`ActionUser`, `StatusName`),
    KEY `idx_RefID_LevelInd_Sequence` (`ReferenceID`, `LevelInd`, `Sequence`)
);

--
-- Table structure for table `tblPCCostItem`
--


CREATE TABLE `tblPCCostItem`
(
    `ID`               int(10) unsigned NOT NULL AUTO_INCREMENT,
    `ReqDetailID`      int(10) unsigned          DEFAULT NULL,
    `BudgetItemID`     int(10) unsigned          DEFAULT NULL,
    `SignedCo`         int(10) unsigned          DEFAULT NULL,
    `PrevID`           int(10) unsigned          DEFAULT NULL,
    `VendorType`       varchar(10)               DEFAULT NULL,
    `VendorCode`       varchar(12)               DEFAULT NULL,
    `SRNum`            varchar(10)               DEFAULT NULL,
    `ProjectNum`       varchar(20)               DEFAULT NULL,
    `CostType`         varchar(10)               DEFAULT NULL,
    `CostCat`          varchar(10)               DEFAULT NULL,
    `CostSubcat`       varchar(10)               DEFAULT NULL,
    `ReachCost`        varchar(10)               DEFAULT NULL,
    `POFlag`           int(10) unsigned          DEFAULT NULL,
    `PONum`            varchar(16)               DEFAULT NULL,
    `POLineNum`        int(10) unsigned          DEFAULT NULL,
    `POMatchQty`       decimal(15, 4)   NOT NULL DEFAULT '0.0000',
    `LISPONum`         varchar(20)               DEFAULT NULL,
    `PODate`           date                      DEFAULT NULL,
    `VendorContact`    varchar(40)               DEFAULT NULL,
    `ItemCode`         varchar(50)               DEFAULT NULL,
    `Description`      varchar(255)              DEFAULT NULL,
    `UOM`              varchar(2)                DEFAULT NULL,
    `Currency`         varchar(3)                DEFAULT NULL,
    `UnitCost`         decimal(15, 4)            DEFAULT NULL,
    `Quantity`         decimal(15, 4)            DEFAULT NULL,
    `USDAmount`        decimal(15, 4)            DEFAULT NULL,
    `USDMonthlyCost`   decimal(15, 4)            DEFAULT NULL,
    `EvergreenFlag`    int(10) unsigned          DEFAULT NULL,
    `BillingPeriod`    int(10) unsigned          DEFAULT NULL,
    `TermNoticeDay`    int(10) unsigned          DEFAULT NULL,
    `ReadyDate`        date                      DEFAULT NULL,
    `StartDate`        date                      DEFAULT NULL,
    `EndDate`          date                      DEFAULT NULL,
    `PopID`            varchar(20)               DEFAULT NULL,
    `AendAddr`         varchar(100)              DEFAULT NULL,
    `BendAddr`         varchar(100)              DEFAULT NULL,
    `GLCode`           varchar(32)               DEFAULT NULL,
    `CCC`              varchar(4)                DEFAULT NULL,
    `WONum`            varchar(8)                DEFAULT NULL,
    `FirstReceiveQty`  decimal(15, 4)            DEFAULT NULL,
    `TotalReceiveQty`  decimal(15, 4)            DEFAULT NULL,
    `FirstReceiveDate` date                      DEFAULT NULL,
    `NextReceiveDate`  date                      DEFAULT NULL,
    `VendorDocNum`     varchar(50)               DEFAULT NULL,
    `VendorCircuitID`  varchar(50)               DEFAULT NULL,
    `ItemStatus`       varchar(20)               DEFAULT NULL,
    `OccupyFlag`       int(1)           NOT NULL DEFAULT '0',
    `RequestUser`      varchar(20)               DEFAULT NULL,
    `CreateUser`       varchar(20)               DEFAULT NULL,
    `CreateDate`       datetime                  DEFAULT NULL,
    `LastUpdUser`      varchar(20)               DEFAULT NULL,
    `LastUpdDate`      datetime                  DEFAULT NULL,
    `Nomenclate`       varchar(10)               DEFAULT NULL,
    `PCCWGServiceID`   varchar(20)               DEFAULT NULL,
    `TermDate`         date                      DEFAULT NULL,
    `Make`             varchar(100)              DEFAULT NULL,
    `ModelNum`         varchar(100)              DEFAULT NULL,
    `PartNum`          varchar(30)               DEFAULT NULL,
    `SerialNum`        varchar(100)              DEFAULT NULL,
    `TermReqID`        int(10) unsigned          DEFAULT NULL,
    `PrevID_TermDate`  date                      DEFAULT NULL,
    `BudgetType`       varchar(10)               DEFAULT 'Opex',
    `PopID_Bend`       varchar(20)               DEFAULT NULL,
    `Bandwidth`        varchar(20)               DEFAULT NULL,
    `Bandwidth_byMI`   varchar(20)               DEFAULT NULL,
    `HalfCircuit`      varchar(1)                DEFAULT NULL,
    `Protected`        varchar(1)                DEFAULT NULL,
    `MiuPointUnit`     varchar(10)               DEFAULT NULL,
    `MiuPointAmt`      decimal(12, 2)            DEFAULT NULL,
    `CostNature`       varchar(20)               DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `SignedCo` (`SignedCo`),
    KEY `PONum` (`PONum`),
    KEY `POLineNum` (`POLineNum`),
    KEY `SRNum` (`SRNum`),
    KEY `vendorCode_idx6` (`VendorCode`),
    KEY `ReqDetailID` (`ReqDetailID`),
    KEY `ItemCode_idx7` (`ItemCode`),
    KEY `ItemStatus_idx8` (`ItemStatus`),
    KEY `StartDate_idx9` (`StartDate`),
    KEY `EndDate_idx10` (`EndDate`),
    KEY `TermDate_idx11` (`TermDate`),
    KEY `Currency_idx12` (`Currency`),
    KEY `ItemStatus_Date_idx13` (`ID`, `ItemCode`, `ItemStatus`, `StartDate`, `EndDate`,
                                 `TermDate`),
    KEY `ItemStatus` (`ItemStatus`),
    KEY `OccupyFlag` (`OccupyFlag`)
);

--
-- Table structure for table `tblPCCostItem_DB_Audit`
--


CREATE TABLE `tblPCCostItem_DB_Audit`
(
    `AuditID`          bigint(20) unsigned NOT NULL AUTO_INCREMENT,
    `LastAction`       varchar(10)                  DEFAULT NULL,
    `ThisValue`        varchar(10)                  DEFAULT NULL,
    `UpdateTime`       datetime                     DEFAULT NULL,
    `ID`               int(10) unsigned    NOT NULL,
    `ReqDetailID`      int(10) unsigned             DEFAULT NULL,
    `BudgetItemID`     int(10) unsigned             DEFAULT NULL,
    `SignedCo`         int(10) unsigned             DEFAULT NULL,
    `PrevID`           int(10) unsigned             DEFAULT NULL,
    `VendorType`       varchar(10)                  DEFAULT NULL,
    `VendorCode`       varchar(12)                  DEFAULT NULL,
    `SRNum`            varchar(10)                  DEFAULT NULL,
    `ProjectNum`       varchar(20)                  DEFAULT NULL,
    `CostType`         varchar(10)                  DEFAULT NULL,
    `CostCat`          varchar(10)                  DEFAULT NULL,
    `CostSubcat`       varchar(10)                  DEFAULT NULL,
    `ReachCost`        varchar(10)                  DEFAULT NULL,
    `POFlag`           int(10) unsigned             DEFAULT NULL,
    `PONum`            varchar(16)                  DEFAULT NULL,
    `POLineNum`        int(10) unsigned             DEFAULT NULL,
    `LISPONum`         varchar(20)                  DEFAULT NULL,
    `PODate`           date                         DEFAULT NULL,
    `VendorContact`    varchar(40)                  DEFAULT NULL,
    `ItemCode`         varchar(50)                  DEFAULT NULL,
    `Description`      varchar(255)                 DEFAULT NULL,
    `UOM`              varchar(2)                   DEFAULT NULL,
    `Currency`         varchar(3)                   DEFAULT NULL,
    `UnitCost`         decimal(15, 4)               DEFAULT NULL,
    `Quantity`         decimal(15, 4)               DEFAULT NULL,
    `USDAmount`        decimal(15, 4)               DEFAULT NULL,
    `USDMonthlyCost`   decimal(15, 4)               DEFAULT NULL,
    `EvergreenFlag`    int(10) unsigned             DEFAULT NULL,
    `BillingPeriod`    int(10) unsigned             DEFAULT NULL,
    `TermNoticeDay`    int(10) unsigned             DEFAULT NULL,
    `ReadyDate`        date                         DEFAULT NULL,
    `StartDate`        date                         DEFAULT NULL,
    `EndDate`          date                         DEFAULT NULL,
    `PopID`            varchar(20)                  DEFAULT NULL,
    `AendAddr`         varchar(100)                 DEFAULT NULL,
    `BendAddr`         varchar(100)                 DEFAULT NULL,
    `GLCode`           varchar(32)                  DEFAULT NULL,
    `CCC`              varchar(4)                   DEFAULT NULL,
    `WONum`            varchar(8)                   DEFAULT NULL,
    `FirstReceiveQty`  decimal(15, 4)               DEFAULT NULL,
    `TotalReceiveQty`  decimal(15, 4)               DEFAULT NULL,
    `FirstReceiveDate` date                         DEFAULT NULL,
    `NextReceiveDate`  date                         DEFAULT NULL,
    `VendorDocNum`     varchar(50)                  DEFAULT NULL,
    `VendorCircuitID`  varchar(50)                  DEFAULT NULL,
    `ItemStatus`       varchar(20)                  DEFAULT NULL,
    `OccupyFlag`       int(1)              NOT NULL DEFAULT '0',
    `RequestUser`      varchar(20)                  DEFAULT NULL,
    `CreateUser`       varchar(20)                  DEFAULT NULL,
    `CreateDate`       datetime                     DEFAULT NULL,
    `LastUpdUser`      varchar(20)                  DEFAULT NULL,
    `LastUpdDate`      datetime                     DEFAULT NULL,
    `Nomenclate`       varchar(10)                  DEFAULT NULL,
    `PCCWGServiceID`   varchar(20)                  DEFAULT NULL,
    `TermDate`         date                         DEFAULT NULL,
    `Make`             varchar(100)                 DEFAULT NULL,
    `ModelNum`         varchar(100)                 DEFAULT NULL,
    `PartNum`          varchar(30)                  DEFAULT NULL,
    `SerialNum`        varchar(100)                 DEFAULT NULL,
    `TermReqID`        int(10)                      DEFAULT NULL,
    `PrevID_TermDate`  date                         DEFAULT NULL,
    PRIMARY KEY (`AuditID`)
);

--
-- Table structure for table `tblPCEpicorPo`
--


CREATE TABLE `tblPCEpicorPo`
(
    `ID`               int(11) NOT NULL AUTO_INCREMENT,
    `Company`          varchar(80)    DEFAULT NULL,
    `SigndCo`          int(11)        DEFAULT NULL,
    `PONum`            varchar(16)    DEFAULT NULL,
    `POLine`           int(11)        DEFAULT NULL,
    `VendorCode`       varchar(12)    DEFAULT NULL,
    `status`           varchar(20)    DEFAULT NULL,
    `ItemCode`         varchar(50)    DEFAULT NULL,
    `Description`      varchar(255)   DEFAULT NULL,
    `GLCode`           varchar(32)    DEFAULT NULL,
    `Currency`         varchar(3)     DEFAULT NULL,
    `UnitCost`         decimal(15, 2) DEFAULT NULL,
    `USDCost`          decimal(15, 2) DEFAULT NULL,
    `Quantity`         decimal(15, 2) DEFAULT NULL,
    `ReceivedQuantity` decimal(15, 2) DEFAULT NULL,
    `Requester`        varchar(30)    DEFAULT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblPCEventLog`
--


CREATE TABLE `tblPCEventLog`
(
    `ID`            int(10) unsigned    NOT NULL AUTO_INCREMENT,
    `LevelInd`      varchar(20)                                             DEFAULT NULL,
    `ReferenceID`   int(10) unsigned                                        DEFAULT NULL,
    `LogDate`       datetime                                                DEFAULT NULL,
    `LogUser`       varchar(20)                                             DEFAULT NULL,
    `DocType`       varchar(30)                                             DEFAULT NULL,
    `Action`        varchar(200)                                            DEFAULT NULL,
    `Description`   text,
    `Attachment`    varchar(200)                                            DEFAULT NULL,
    `Filter1`       varchar(200)                                            DEFAULT NULL,
    `Hidden`        tinyint(1) unsigned NOT NULL                            DEFAULT '0',
    `Original_file` varchar(200) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `LevelInd-DocType` (`LevelInd`, `DocType`),
    KEY `tblPCEventLog_IDX1` (`LevelInd`, `ReferenceID`),
    KEY `idx_Levelind_Type_RefID` (`LevelInd`, `DocType`, `ReferenceID`)
);

--
-- Table structure for table `tblPCReceipts`
--


CREATE TABLE `tblPCReceipts`
(
    `ID`              int(10) unsigned NOT NULL AUTO_INCREMENT,
    `CostItemID`      int(10) unsigned NOT NULL,
    `ReceiveDate`     date           DEFAULT NULL,
    `ReceiveQty`      decimal(15, 4) DEFAULT NULL,
    `ConfirmDate`     datetime       DEFAULT NULL,
    `DateFrom`        date           DEFAULT NULL,
    `DateTo`          date           DEFAULT NULL,
    `ConfirmFlag`     int(11)        DEFAULT NULL,
    `HandshakeFlag`   int(11)        DEFAULT NULL,
    `EpicorReceiptID` int(11)        DEFAULT NULL,
    `CreateDate`      datetime       DEFAULT NULL,
    `CreateUser`      varchar(30)    DEFAULT NULL,
    `HoldReason`      text,
    PRIMARY KEY (`ID`),
    KEY `CostItemID` (`CostItemID`),
    KEY `DateFrom_idx2` (`DateFrom`),
    KEY `DateTo_idx3` (`DateTo`),
    KEY `CostItemID_From_To_idx4` (`CostItemID`, `DateFrom`, `DateTo`)
);

--
-- Table structure for table `tblPCReqCCC`
--


CREATE TABLE `tblPCReqCCC`
(
    `ID`          int(11)     NOT NULL,
    `SignedCo`    int(10)     NOT NULL,
    `Segment`     varchar(1) DEFAULT NULL,
    `Region`      varchar(7)  NOT NULL,
    `CCC`         varchar(10) NOT NULL,
    `Active`      int(1)      NOT NULL,
    `LastUpdUser` varchar(12) NOT NULL,
    `LastUpdDate` datetime    NOT NULL,
    `CreateUser`  varchar(12) NOT NULL,
    `CreateDate`  datetime    NOT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblPCReqCCC_HR`
--


CREATE TABLE `tblPCReqCCC_HR`
(
    `ID`          int(11)     NOT NULL,
    `SignedCo`    int(10)     NOT NULL,
    `Segment`     varchar(1) DEFAULT NULL,
    `Region`      varchar(7)  NOT NULL,
    `CCC`         varchar(10) NOT NULL,
    `Active`      int(1)      NOT NULL,
    `LastUpdUser` varchar(12) NOT NULL,
    `LastUpdDate` datetime    NOT NULL,
    `CreateUser`  varchar(12) NOT NULL,
    `CreateDate`  datetime    NOT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblPCReqCostGL`
--


CREATE TABLE `tblPCReqCostGL`
(
    `CostType`      varchar(10) NOT NULL,
    `CostCat`       varchar(10) NOT NULL,
    `CostSubCat`    varchar(10) NOT NULL,
    `GLAccountCode` varchar(32) DEFAULT NULL,
    PRIMARY KEY (`CostType`, `CostCat`, `CostSubCat`)
);

--
-- Table structure for table `tblPCReqDetail`
--


CREATE TABLE `tblPCReqDetail`
(
    `ID`             int(10) unsigned NOT NULL AUTO_INCREMENT,
    `ReqID`          int(10) unsigned NOT NULL,
    `LineNum`        int(10) unsigned DEFAULT NULL,
    `BudgetItemID`   int(10) unsigned DEFAULT NULL,
    `OrderType`      varchar(10)      DEFAULT NULL,
    `PrevCostItemID` int(10) unsigned DEFAULT NULL,
    `SRNum`          varchar(10)      DEFAULT NULL,
    `ProjectNum`     varchar(20)      DEFAULT NULL,
    `CostCat`        varchar(10)      DEFAULT NULL,
    `CostSubcat`     varchar(10)      DEFAULT NULL,
    `Nomenclate`     varchar(10)      DEFAULT NULL,
    `ReachCost`      varchar(10)      DEFAULT NULL,
    `ItemCode`       varchar(30)      DEFAULT NULL,
    `Description`    varchar(255)     DEFAULT NULL,
    `UOM`            varchar(2)       DEFAULT NULL,
    `UnitCost`       decimal(15, 4)   DEFAULT NULL,
    `Quantity`       decimal(15, 4)   DEFAULT NULL,
    `EvergreenFlag`  int(10) unsigned DEFAULT '0',
    `BillingPeriod`  int(10) unsigned DEFAULT NULL,
    `TermNoticeDay`  int(10) unsigned DEFAULT '30',
    `StartDate`      date             DEFAULT NULL,
    `EndDate`        date             DEFAULT NULL,
    `PopID`          varchar(20)      DEFAULT NULL,
    `AendAddr`       varchar(500)     DEFAULT NULL,
    `BendAddr`       varchar(500)     DEFAULT NULL,
    `GLCode`         varchar(32)      DEFAULT NULL,
    `CCC`            varchar(4)       DEFAULT NULL,
    `WONum`          varchar(8)       DEFAULT NULL,
    `VendorDate`     date             DEFAULT '0000-00-00',
    `Make`           varchar(100)     DEFAULT NULL,
    `ModelNum`       varchar(100)     DEFAULT NULL,
    `PartNum`        varchar(30)      DEFAULT NULL,
    `PrevPRLineID`   int(10) unsigned DEFAULT '0',
    `BudgetType`     varchar(10)      DEFAULT 'Opex',
    `PopID_Bend`     varchar(20)      DEFAULT NULL,
    `Bandwidth`      varchar(20)      DEFAULT NULL,
    `Bandwidth_byMI` varchar(20)      DEFAULT NULL,
    `HalfCircuit`    varchar(20)      DEFAULT NULL,
    `Protected`      varchar(1)       DEFAULT NULL,
    `MiuPointUnit`   varchar(10)      DEFAULT NULL,
    `MiuPointAmt`    decimal(12, 2)   DEFAULT NULL,
    `CostNature`     varchar(20)      DEFAULT NULL,
    `CostSaving`     decimal(15, 4)   DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `ReqID` (`ReqID`)
);

--
-- Table structure for table `tblPCReqGLAccountCode`
--


CREATE TABLE `tblPCReqGLAccountCode`
(
    `ID`            int(11)     NOT NULL AUTO_INCREMENT,
    `ProductID`     varchar(3)  NOT NULL DEFAULT '',
    `Segment`       varchar(1)           DEFAULT NULL,
    `Region`        varchar(4)  NOT NULL DEFAULT '',
    `GLAccountCode` varchar(32) NOT NULL,
    `Active`        int(1)      NOT NULL,
    `LastUpdUser`   varchar(12) NOT NULL,
    `LastUpdDate`   datetime    NOT NULL,
    `CreateUser`    varchar(12) NOT NULL,
    `CreateDate`    datetime    NOT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblPCReqGLAccountCode_HR`
--


CREATE TABLE `tblPCReqGLAccountCode_HR`
(
    `ID`            int(11)     NOT NULL,
    `ProductID`     varchar(3)  NOT NULL DEFAULT '',
    `Segment`       varchar(1)           DEFAULT NULL,
    `Region`        varchar(4)  NOT NULL DEFAULT '',
    `GLAccountCode` varchar(32) NOT NULL,
    `Active`        int(1)      NOT NULL,
    `LastUpdUser`   varchar(12) NOT NULL,
    `LastUpdDate`   datetime    NOT NULL,
    `CreateUser`    varchar(12) NOT NULL,
    `CreateDate`    datetime    NOT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblPCReqHeader`
--


CREATE TABLE `tblPCReqHeader`
(
    `ID`               int(8) unsigned NOT NULL AUTO_INCREMENT,
    `ProjectID`        int(10) unsigned         DEFAULT NULL,
    `SignedCo`         int(10) unsigned         DEFAULT NULL,
    `CostType`         varchar(10)              DEFAULT NULL,
    `VendorType`       varchar(10)              DEFAULT NULL,
    `VendorCode`       varchar(12)              DEFAULT NULL,
    `Description`      text,
    `POFlag`           int(10) unsigned         DEFAULT NULL,
    `Currency`         varchar(3)               DEFAULT NULL,
    `ExRate_USD`       decimal(8, 6)            DEFAULT NULL,
    `PONum`            varchar(100)             DEFAULT NULL,
    `POLineNum`        int(10)                  DEFAULT NULL,
    `LISPONum`         varchar(20)              DEFAULT NULL,
    `PODate`           date                     DEFAULT NULL,
    `VendorName`       varchar(100)             DEFAULT NULL,
    `ReqStatus`        varchar(10)              DEFAULT NULL,
    `CurrentStep`      int(10) unsigned         DEFAULT NULL,
    `CreateUser`       varchar(12)     NOT NULL,
    `CreateDate`       datetime        NOT NULL,
    `LastUpdUser`      varchar(12)     NOT NULL,
    `LastUpdDate`      datetime        NOT NULL,
    `RequestDate`      datetime                 DEFAULT NULL,
    `UrgentFlag`       int(1)          NOT NULL DEFAULT '0',
    `TotalAmt`         decimal(15, 2)           DEFAULT '0.00',
    `TotalAmt_USD`     decimal(15, 2)           DEFAULT '0.00',
    `Justification`    text,
    `POLoc`            varchar(64)              DEFAULT NULL,
    `ShipToLoc`        varchar(64)              DEFAULT NULL,
    `ShipToLoc_Add1`   varchar(40)              DEFAULT NULL,
    `ShipToLoc_Add2`   varchar(40)              DEFAULT NULL,
    `ShipToLoc_Add3`   varchar(40)              DEFAULT NULL,
    `ShipToLoc_Add4`   varchar(40)              DEFAULT NULL,
    `ShipToLoc_Add5`   varchar(40)              DEFAULT NULL,
    `ShipToLoc_Name`   varchar(40)              DEFAULT NULL,
    `ShipToLoc_City`   varchar(40)              DEFAULT NULL,
    `ShipToLoc_State`  varchar(40)              DEFAULT NULL,
    `ShipToLoc_Zip`    varchar(40)              DEFAULT NULL,
    `TermsCode`        varchar(8)               DEFAULT NULL,
    `CreateSource`     varchar(40)              DEFAULT NULL,
    `AfterTheFactFlag` int(1)          NOT NULL DEFAULT '0',
    `SourceID`         int(10)                  DEFAULT NULL,
    `BudgetID`         int(10)                  DEFAULT NULL,
    `Capex_USD`        decimal(15, 2)           DEFAULT NULL,
    `Opex_USD`         decimal(15, 2)           DEFAULT NULL,
    `GSPStaff`         varchar(40)              DEFAULT NULL,
    `GSPFlag`          varchar(3)               DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `CurrentStep` (`CurrentStep`),
    KEY `CurrentStep_ID` (`ID`, `CurrentStep`)
);

--
-- Table structure for table `tblPCSuppCostItem`
--


CREATE TABLE `tblPCSuppCostItem`
(
    `ID`                int(10) unsigned NOT NULL AUTO_INCREMENT,
    `ReqDetailID`       int(10) unsigned DEFAULT NULL,
    `BudgetItemID`      int(10) unsigned DEFAULT NULL,
    `SignedCo`          int(10)          DEFAULT NULL,
    `PrevID`            int(10) unsigned DEFAULT NULL,
    `CostType`          varchar(10)      DEFAULT NULL,
    `VendorType`        varchar(10)      DEFAULT NULL,
    `VendorCode`        varchar(12)      DEFAULT NULL,
    `SRNum`             varchar(10)      DEFAULT NULL,
    `ProjectNum`        varchar(10)      DEFAULT NULL,
    `CostCat`           varchar(10)      DEFAULT NULL,
    `CostSubcat`        varchar(10)      DEFAULT NULL,
    `Nomenclate`        varchar(20)      DEFAULT NULL,
    `ReachCost`         varchar(10)      DEFAULT NULL,
    `PONum`             varchar(16)      DEFAULT NULL,
    `POLineNum`         int(10) unsigned DEFAULT NULL,
    `LISPONum`          varchar(20)      DEFAULT NULL,
    `PODate`            date             DEFAULT NULL,
    `VendorContact`     varchar(40)      DEFAULT NULL,
    `ItemCode`          varchar(50)      DEFAULT NULL,
    `Description`       varchar(200)     DEFAULT NULL,
    `UOM`               varchar(10)      DEFAULT NULL,
    `UnitCost`          decimal(15, 2)   DEFAULT NULL,
    `Quantity`          decimal(15, 2)   DEFAULT NULL,
    `Currency`          varchar(3)       DEFAULT NULL,
    `USDAmount`         decimal(15, 2)   DEFAULT NULL,
    `USDMonthlyCost`    decimal(15, 2)   DEFAULT NULL,
    `EvergreenFlag`     int(10) unsigned DEFAULT NULL,
    `BillingPeriod`     int(10) unsigned DEFAULT NULL,
    `TermNoticeDay`     int(10) unsigned DEFAULT NULL,
    `StartDate`         date             DEFAULT NULL,
    `EndDate`           date             DEFAULT NULL,
    `AendAddr`          varchar(100)     DEFAULT NULL,
    `BendAddr`          varchar(100)     DEFAULT NULL,
    `ReceiveCount`      int(10) unsigned DEFAULT NULL,
    `NextReceiveDate`   date             DEFAULT NULL,
    `SupplierDocNum`    varchar(20)      DEFAULT NULL,
    `SupplierCircuitID` varchar(20)      DEFAULT NULL,
    `ReadyDate`         date             DEFAULT NULL,
    `TerminationDate`   date             DEFAULT NULL,
    `ItemStatus`        varchar(20)      DEFAULT NULL,
    `CreateUser`        varchar(30)      DEFAULT NULL,
    `CreateDate`        date             DEFAULT NULL,
    `LastUpdUsr`        varchar(30)      DEFAULT NULL,
    `LastUpdDate`       date             DEFAULT NULL,
    `RequestUser`       varchar(20)      DEFAULT NULL,
    `CCC`               varchar(4)       DEFAULT NULL,
    `GLCode`            varchar(32)      NOT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblPCTermReq`
--


CREATE TABLE `tblPCTermReq`
(
    `ID`                int(10) unsigned NOT NULL AUTO_INCREMENT,
    `PrevCostItemID`    int(10) unsigned          DEFAULT NULL,
    `TargetTermDate`    date                      DEFAULT NULL,
    `EarlyTermFlag`     int(10) unsigned          DEFAULT NULL,
    `POFlag`            int(10) unsigned          DEFAULT NULL,
    `BudgetAppvFlag`    int(10) unsigned          DEFAULT NULL,
    `InternalPOFlag`    varchar(10)               DEFAULT NULL,
    `Currency`          varchar(3)                DEFAULT NULL,
    `ExRate_USD`        decimal(8, 6)             DEFAULT NULL,
    `ItemCode`          varchar(30)               DEFAULT NULL,
    `Description`       varchar(255)              DEFAULT NULL,
    `UOM`               varchar(2)                DEFAULT NULL,
    `UnitCost`          decimal(15, 4)            DEFAULT NULL,
    `Quantity`          decimal(15, 4)            DEFAULT NULL,
    `BillingPeriod`     int(10) unsigned          DEFAULT NULL,
    `CreateUser`        varchar(20)               DEFAULT NULL,
    `CreateDate`        datetime                  DEFAULT NULL,
    `LastUpdUser`       varchar(20)               DEFAULT NULL,
    `LastUpdDate`       datetime                  DEFAULT NULL,
    `CurrentStep`       int(10)                   DEFAULT '0',
    `RequestDate`       datetime                  DEFAULT NULL,
    `TotalAmt`          decimal(15, 2)   NOT NULL DEFAULT '0.00',
    `TotalAmt_USD`      decimal(15, 2)   NOT NULL DEFAULT '0.00',
    `PONum`             varchar(100)              DEFAULT NULL,
    `LISPONum`          varchar(20)               DEFAULT NULL,
    `PODate`            date                      DEFAULT NULL,
    `VendorName`        varchar(100)              DEFAULT NULL,
    `TermDate`          date                      DEFAULT NULL,
    `EndDate`           date                      DEFAULT NULL,
    `POLoc`             varchar(64)               DEFAULT NULL,
    `ShipToLoc`         varchar(64)               DEFAULT NULL,
    `ShipToLoc_Add1`    varchar(40)               DEFAULT NULL,
    `ShipToLoc_Add2`    varchar(40)               DEFAULT NULL,
    `ShipToLoc_Add3`    varchar(40)               DEFAULT NULL,
    `ShipToLoc_Add4`    varchar(40)               DEFAULT NULL,
    `ShipToLoc_Add5`    varchar(40)               DEFAULT NULL,
    `ShipToLoc_Name`    varchar(40)               DEFAULT NULL,
    `GLCode`            varchar(32)               DEFAULT NULL,
    `BudgetID`          int(10)                   DEFAULT NULL,
    `Capex_USD`         decimal(15, 2)            DEFAULT NULL,
    `Opex_USD`          decimal(15, 2)            DEFAULT NULL,
    `BudgetType`        varchar(10)               DEFAULT 'Opex',
    `AutoConfirmedFlag` int(10) unsigned          DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `PrevCostItemID` (`PrevCostItemID`)
);

--
-- Table structure for table `tblRegion`
--


CREATE TABLE `tblRegion`
(
    `regionid`    char(2)     NOT NULL DEFAULT '',
    `regionname`  varchar(50) NOT NULL DEFAULT '',
    `lastmoddate` timestamp   NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`regionid`)
);

--
-- Table structure for table `tblRegionCode`
--


CREATE TABLE `tblRegionCode`
(
    `RegionCode` char(5) NOT NULL,
    `Active`     int(1)  NOT NULL DEFAULT '1',
    PRIMARY KEY (`RegionCode`)
);

--
-- Table structure for table `tblReportingLevel`
--


CREATE TABLE `tblReportingLevel`
(
    `LoginName`            varchar(12) NOT NULL,
    `Supervisor`           varchar(12) DEFAULT NULL,
    `Department`           char(3)     NOT NULL,
    `DeptDetails`          char(4)     DEFAULT NULL,
    `StaffRegionID`        varchar(3)  NOT NULL,
    `PrimarySolutionOwner` varchar(20) NOT NULL,
    `BidManager`           varchar(20) NOT NULL,
    `LastUpdatedBy`        varchar(12) NOT NULL,
    `LastModifiedOn`       datetime    NOT NULL,
    PRIMARY KEY (`LoginName`)
);

--
-- Table structure for table `tblRoleWebRscRel`
--


CREATE TABLE `tblRoleWebRscRel`
(
    `WEB_RESOURCE_ID` bigint(19)  NOT NULL,
    `ROLE_ID`         bigint(19)  NOT NULL,
    `CREATED_DT`      datetime    NOT NULL,
    `CREATED_BY`      varchar(12) NOT NULL,
    `UPDATED_DT`      datetime    DEFAULT NULL,
    `UPDATED_BY`      varchar(12) DEFAULT NULL,
    `STATE`           int(11)     DEFAULT '1',
    PRIMARY KEY (`WEB_RESOURCE_ID`, `ROLE_ID`),
    KEY `FK_ROLE_WEBRSC_REL_WEBRSC` (`WEB_RESOURCE_ID`),
    KEY `FK_ROLE_WEBRSC_REL_ROLE` (`ROLE_ID`)
);

--
-- Table structure for table `tblScheduleJobs`
--


CREATE TABLE `tblScheduleJobs`
(
    `id`                 int(4)      NOT NULL AUTO_INCREMENT,
    `system`             varchar(10)  DEFAULT NULL,
    `module`             varchar(20)  DEFAULT NULL,
    `type`               varchar(10)  DEFAULT NULL,
    `jobname`            varchar(30)  DEFAULT NULL,
    `tool`               varchar(20)  DEFAULT NULL,
    `callpath`           varchar(100) DEFAULT NULL,
    `frequency`          varchar(30)  DEFAULT NULL,
    `executionSuccessTo` varchar(1)   DEFAULT 'N',
    `executionFailedTo`  varchar(1)   DEFAULT 'N',
    `resultTo`           varchar(1)   DEFAULT 'N',
    `createdate`         date        NOT NULL,
    `createby`           varchar(12) NOT NULL,
    `lastupdatedate`     date        NOT NULL,
    `lastupdateby`       varchar(12) NOT NULL,
    PRIMARY KEY (`id`),
    KEY `tblScheduleJobs_IDX1` (`jobname`)
);

--
-- Table structure for table `tblScheduler`
--


CREATE TABLE `tblScheduler`
(
    `ID`        int(20)     NOT NULL AUTO_INCREMENT,
    `Title`     varchar(50) NOT NULL DEFAULT '',
    `Type`      varchar(50) NOT NULL DEFAULT '',
    `Date`      date                 DEFAULT NULL,
    `StartHr`   char(2)     NOT NULL DEFAULT '',
    `StartMin`  char(2)     NOT NULL DEFAULT '',
    `EndHr`     char(2)     NOT NULL DEFAULT '',
    `EndMin`    char(2)     NOT NULL DEFAULT '',
    `LoginName` varchar(20) NOT NULL DEFAULT '',
    `Status`    int(1)      NOT NULL DEFAULT '1',
    PRIMARY KEY (`ID`),
    KEY `Date` (`Date`, `LoginName`),
    KEY `Start` (`StartHr`, `EndHr`)
);


--
-- Table structure for table `tblStaffCCInfo`
--


CREATE TABLE `tblStaffCCInfo`
(
    `ID`             int(11)     NOT NULL AUTO_INCREMENT,
    `LoginName`      varchar(12) NOT NULL,
    `StaffNo`        varchar(24) NOT NULL,
    `Bank`           varchar(80) NOT NULL,
    `ProgramCode`    varchar(20) NOT NULL,
    `Type`           varchar(20) NOT NULL,
    `CHDescription`  varchar(1024) DEFAULT NULL,
    `CHDescription2` varchar(1024) DEFAULT NULL,
    `CNDescription`  varchar(512)  DEFAULT NULL,
    `Currency`       varchar(3)    DEFAULT NULL,
    `CardStatus`     varchar(5)    DEFAULT NULL,
    `EffectiveDate`  date          DEFAULT NULL,
    `CreateDate`     date          DEFAULT NULL,
    `ReferenceID`    varchar(512)  DEFAULT NULL,
    PRIMARY KEY (`ID`),
    UNIQUE KEY `ID_UNIQUE` (`ID`)
);

--
-- Table structure for table `tblStaffGps`
--


CREATE TABLE `tblStaffGps`
(
    `LoginName`      varchar(12)                                         NOT NULL DEFAULT '',
    `GroupID`        varchar(20)                                         NOT NULL DEFAULT '',
    `BudgetFrm`      decimal(20, 0)                                      NOT NULL DEFAULT '0',
    `BudgetTo`       decimal(20, 0)                                      NOT NULL DEFAULT '0',
    `Default_Appr`   int(1)                                              NOT NULL DEFAULT '0',
    `Region`         varchar(200)                                        NOT NULL,
    `LastUpdatedBy`  varchar(12) CHARACTER SET latin1 COLLATE latin1_bin NOT NULL DEFAULT '',
    `LastModifiedOn` datetime                                            NOT NULL DEFAULT '0000-00-00 00:00:00',
    `Pool`           smallint(6)                                         NOT NULL DEFAULT '0',
    `SignedCo`       int(2)                                              NOT NULL DEFAULT '0',
    `Pool_RFQB`      int(11)                                             NOT NULL DEFAULT '0',
    `CostType`       varchar(200)                                        NOT NULL,
    `Filter1`        varchar(255)                                        NOT NULL,
    `Role`           varchar(200)                                        NOT NULL,
    `AutoIncID`      int(11)                                             NOT NULL AUTO_INCREMENT,
    PRIMARY KEY (`AutoIncID`),
    KEY `LoginName` (`LoginName`),
    KEY `GroupID` (`GroupID`)
);

--
-- Table structure for table `tblStaffInfo`
--


CREATE TABLE `tblStaffInfo`
(
    `StaffNameFirst`       varchar(40)                                                  DEFAULT NULL,
    `StaffNameLast`        varchar(40)                                                  DEFAULT NULL,
    `StaffNickname`        varchar(40)                                         NOT NULL DEFAULT '',
    `StaffNameChinese`     varchar(40)                                                  DEFAULT NULL,
    `ManNo`                varchar(10)                                                  DEFAULT NULL,
    `Title`                char(3)                                                      DEFAULT NULL,
    `DateJoined`           date                                                         DEFAULT NULL,
    `DateQuit`             date                                                         DEFAULT NULL,
    `MaritalStatus`        char(1)                                                      DEFAULT NULL,
    `PlaceBorn`            char(3)                                                      DEFAULT NULL,
    `DateBorn`             date                                                         DEFAULT NULL,
    `Sex`                  char(1)                                                      DEFAULT NULL,
    `HkidNumber`           blob,
    `PassportNumber`       blob,
    `Nationality`          varchar(20)                                                  DEFAULT NULL,
    `HomeAddress`          varchar(250)                                                 DEFAULT NULL,
    `OverseaAddress`       varchar(250)                                                 DEFAULT NULL,
    `PhoneHome`            varchar(20)                                                  DEFAULT NULL,
    `PhoneMobile`          varchar(20)                                                  DEFAULT NULL,
    `SpouseNameFirst`      varchar(40)                                                  DEFAULT NULL,
    `SpouseNameLast`       varchar(40)                                                  DEFAULT NULL,
    `SpouseHkidNumber`     blob,
    `SpouseDateBorn`       date                                                         DEFAULT NULL,
    `SpouseNationality`    varchar(20)                                                  DEFAULT NULL,
    `SpousePhoneNumber`    varchar(20)                                                  DEFAULT NULL,
    `Child1NameFirst`      varchar(40)                                                  DEFAULT NULL,
    `Child1NameLast`       varchar(40)                                                  DEFAULT NULL,
    `Child1HkidNumber`     blob,
    `Child1PassportNumber` blob,
    `Child1DateBorn`       date                                                         DEFAULT NULL,
    `Child1Sex`            char(1)                                                      DEFAULT NULL,
    `Child1Nationality`    varchar(20)                                                  DEFAULT NULL,
    `Child2NameFirst`      varchar(40)                                                  DEFAULT NULL,
    `Child2NameLast`       varchar(40)                                                  DEFAULT NULL,
    `Child2HkidNumber`     blob,
    `Child2PassportNumber` blob,
    `Child2DateBorn`       date                                                         DEFAULT NULL,
    `Child2Sex`            char(1)                                                      DEFAULT NULL,
    `Child2Nationality`    varchar(20)                                                  DEFAULT NULL,
    `Child3NameFirst`      varchar(40)                                                  DEFAULT NULL,
    `Child3NameLast`       varchar(40)                                                  DEFAULT NULL,
    `Child3HkidNumber`     blob,
    `Child3PassportNumber` blob,
    `Child3DateBorn`       date                                                         DEFAULT NULL,
    `Child3Sex`            char(1)                                                      DEFAULT NULL,
    `Child3Nationality`    varchar(20)                                                  DEFAULT NULL,
    `EmgNameFirst`         varchar(40)                                                  DEFAULT NULL,
    `EmgNameLast`          varchar(40)                                                  DEFAULT NULL,
    `EmgNameChinese`       varchar(40)                                                  DEFAULT NULL,
    `EmgRelationship`      varchar(20)                                                  DEFAULT NULL,
    `EmgPhoneHome`         varchar(20)                                                  DEFAULT NULL,
    `EmgPhoneMobile`       varchar(20)                                                  DEFAULT NULL,
    `BankName`             blob,
    `BankBranch`           blob,
    `AccountName`          blob,
    `AccountType`          blob,
    `AccountNumber`        blob,
    `AccountCurrency`      blob,
    `BasicSalary`          blob,
    `HousingAllowance`     blob,
    `YearEndBonus`         blob,
    `AnnualTotal`          blob,
    `SalaryCurrency`       blob,
    `Grade`                char(1)                                                      DEFAULT NULL,
    `LeaveEntitled`        decimal(5, 1)                                                DEFAULT NULL,
    `LeaveBalance`         decimal(5, 1)                                                DEFAULT NULL,
    `LastYrBalance`        decimal(5, 1)                                       NOT NULL DEFAULT '0.0',
    `floaterleave`         decimal(5, 1)                                       NOT NULL DEFAULT '0.0',
    `MedicalClass`         char(1)                                                      DEFAULT NULL,
    `GratuityBonus`        blob,
    `ProvidentFund`        blob,
    `DateJoinedFund`       date                                                         DEFAULT NULL,
    `SpousePassportNumber` blob,
    `OfficeLocation`       char(3)                                                      DEFAULT NULL,
    `WorkPhone`            varchar(20)                                         NOT NULL,
    `AnnualTotalUS`        blob,
    `Department`           char(3)                                                      DEFAULT NULL,
    `LoginName`            varchar(12) CHARACTER SET latin1 COLLATE latin1_bin NOT NULL DEFAULT '',
    `Password`             blob                                                NOT NULL,
    `PasswordHistory1`     blob                                                NOT NULL,
    `PasswordHistory2`     blob                                                NOT NULL,
    `PasswordHistory3`     blob                                                NOT NULL,
    `PasswordHistory4`     blob                                                NOT NULL,
    `PasswordHistory5`     blob                                                NOT NULL,
    `Password2`            varchar(100)                                        NOT NULL DEFAULT 'UNASSIGNED',
    `Email_bak`            varchar(50)                                                  DEFAULT NULL,
    `Email`                varchar(50)                                         NOT NULL,
    `Original_Email`       varchar(50)                                                  DEFAULT NULL,
    `StaffACCode`          varchar(10)                                                  DEFAULT NULL,
    `StaffCode`            varchar(10)                                                  DEFAULT NULL,
    `CostCentre`           varchar(10)                                                  DEFAULT NULL,
    `PaymentAC`            blob,
    `Type`                 varchar(10)                                                  DEFAULT NULL,
    `SubRegionID`          varchar(4)                                          NOT NULL DEFAULT '',
    `LegalEntityID`        int(10)                                                      DEFAULT NULL,
    `LastPwdChange`        datetime                                            NOT NULL DEFAULT '0000-00-00 00:00:00',
    `AdminChangePWD`       int(11)                                             NOT NULL DEFAULT '1',
    `LastEmailAlert`       date                                                NOT NULL DEFAULT '0000-00-00',
    `Disabled`             int(1)                                              NOT NULL DEFAULT '0',
    `LoginFail`            int(1)                                              NOT NULL DEFAULT '0',
    `LoginSuccess`         int(3)                                              NOT NULL DEFAULT '0',
    `PrintTime`            int(10)                                             NOT NULL DEFAULT '0',
    `IsStaff`              varchar(5)                                          NOT NULL DEFAULT 'Staff',
    `Remedy_Flag`          varchar(4)                                          NOT NULL DEFAULT '',
    `IsTSS`                int(1)                                              NOT NULL DEFAULT '0',
    `TSS_Team`             char(3)                                             NOT NULL DEFAULT '',
    `AreaOfRes`            char(3)                                             NOT NULL DEFAULT '',
    `CCC`                  varchar(10)                                         NOT NULL DEFAULT '',
    `Company`              char(3)                                                      DEFAULT NULL,
    `ldap`                 int(11)                                             NOT NULL,
    `VendorID`             int(6)                                                       DEFAULT NULL,
    `PayCurr`              varchar(20)                                                  DEFAULT NULL,
    `Fax`                  varchar(50)                                         NOT NULL,
    `IpPhone`              varchar(20)                                         NOT NULL,
    `StaffNo`              varchar(20)                                                  DEFAULT NULL,
    `Position`             varchar(50)                                                  DEFAULT NULL,
    `NonRegular`           char(1)                                             NOT NULL DEFAULT '0' COMMENT 'Define if he/she is a non-regular staff for HR process purposes, 0=Regular 1=Non regular',
    `CreateUser`           varchar(20)                                                  DEFAULT NULL,
    `CreateDate`           datetime                                                     DEFAULT NULL,
    `LastUpdUser`          varchar(20)                                                  DEFAULT NULL,
    `LastUpdDate`          datetime                                                     DEFAULT NULL,
    `ReqQueueMDM`          char(3)                                                      DEFAULT NULL,
    `QueueMDMErr`          varchar(200)                                                 DEFAULT NULL,
    `UserType`             int(1)                                                       DEFAULT NULL,
    PRIMARY KEY (`LoginName`),
    KEY `Type` (`Type`)
);

--
-- Table structure for table `tblStaffInfoDef`
--


CREATE TABLE `tblStaffInfoDef`
(
    `field`   varchar(30) NOT NULL DEFAULT '',
    `name`    varchar(50) NOT NULL DEFAULT '',
    `part`    tinyint(4)  NOT NULL DEFAULT '0',
    `encrypt` enum ('N','Y')       DEFAULT 'N',
    PRIMARY KEY (`field`),
    KEY `part` (`part`),
    KEY `crypt` (`encrypt`)
);

--
-- Table structure for table `tblStaffRegion`
--


CREATE TABLE `tblStaffRegion`
(
    `ID`           varchar(3)   NOT NULL,
    `RegionName`   varchar(100) NOT NULL,
    `RegionParent` varchar(3)   NOT NULL,
    `Active`       int(11)      NOT NULL DEFAULT '1',
    `Type`         varchar(4)   NOT NULL,
    `Sequence`     int(2)       NOT NULL,
    `RegionMain`   varchar(100) NOT NULL,
    `RegionLegal`  varchar(3)   NOT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblStateCity`
--


CREATE TABLE `tblStateCity`
(
    `StateID`     varchar(2)  NOT NULL,
    `CityID`      int(10)     NOT NULL,
    `CreateDate`  datetime    NOT NULL,
    `CreateBy`    varchar(12) NOT NULL,
    `LastUpdDate` datetime    NOT NULL,
    `LastUpdBy`   varchar(12) NOT NULL,
    PRIMARY KEY (`CityID`, `StateID`)
);

--
-- Table structure for table `tblState_Province`
--


CREATE TABLE `tblState_Province`
(
    `ID`        int(10)      NOT NULL AUTO_INCREMENT,
    `StateName` varchar(200) NOT NULL,
    `CountryID` char(3)      NOT NULL,
    `Active`    int(1)       NOT NULL DEFAULT '1',
    PRIMARY KEY (`ID`)
);


--
-- Table structure for table `tblTitle`
--


CREATE TABLE `tblTitle`
(
    `ID`        char(3)  NOT NULL DEFAULT '',
    `TitleName` char(50) NOT NULL DEFAULT '',
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblVendor`
--


CREATE TABLE `tblVendor`
(
    `ID`             int(6)                                              NOT NULL AUTO_INCREMENT,
    `ACCode`         varchar(6)                                          NOT NULL DEFAULT '',
    `EpicorCode`     varchar(15)                                         NOT NULL,
    `AccrualCode`    varchar(6)                                          NOT NULL DEFAULT '',
    `CoName`         varchar(80)                                         NOT NULL DEFAULT '',
    `Co_Address1`    text                                                NOT NULL,
    `Co_Address2`    text,
    `Co_Address3`    text,
    `Co_CityID`      int(10)                                                      DEFAULT NULL,
    `Co_CountryID`   char(3)                                             NOT NULL,
    `Address`        text                                                NOT NULL,
    `Tel`            varchar(30)                                                  DEFAULT NULL,
    `Fax`            varchar(20)                                         NOT NULL DEFAULT '',
    `Attn`           varchar(50)                                                  DEFAULT NULL,
    `Email`          varchar(255)                                                 DEFAULT NULL,
    `Type`           varchar(4)                                          NOT NULL DEFAULT '',
    `LastUpdatedBy`  varchar(12) CHARACTER SET latin1 COLLATE latin1_bin NOT NULL DEFAULT '',
    `LastModifiedOn` datetime                                            NOT NULL DEFAULT '0000-00-00 00:00:00',
    `vendor_status`  varchar(1)                                                   DEFAULT 'N',
    `vendor_type`    varchar(10)                                                  DEFAULT NULL,
    `GroupID`        int(6) unsigned                                              DEFAULT NULL,
    `CarrierManager` varchar(12)                                                  DEFAULT NULL,
    `Verifier`       varchar(20)                                                  DEFAULT 'yvonnek ',
    `CR_filtered`    int(1)                                              NOT NULL DEFAULT '0',
    `PaymentGroup`   int(6)                                                       DEFAULT NULL,
    `GroupPayer`     int(1)                                                       DEFAULT NULL,
    `VIMID`          binary(16)                                                   DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `EpicorCode_idx2` (`EpicorCode`)
);

--
-- Table structure for table `tblVendorAttr`
--


CREATE TABLE `tblVendorAttr`
(
    `ID`             int(10)     NOT NULL AUTO_INCREMENT,
    `VendorID`       int(10)     NOT NULL,
    `AttributeType`  varchar(10) NOT NULL,
    `AttributeValue` varchar(10) NOT NULL,
    `Remarks`        varchar(100) DEFAULT NULL,
    PRIMARY KEY (`ID`),
    KEY `idx_VendorID` (`VendorID`),
    KEY `idx_AttributeType` (`AttributeType`)
);

--
-- Table structure for table `tblVendorGps`
--


CREATE TABLE `tblVendorGps`
(
    `ID`          int(11)     NOT NULL AUTO_INCREMENT,
    `GroupName`   varchar(80) DEFAULT NULL,
    `Status`      varchar(10) DEFAULT NULL,
    `LastUpdUser` varchar(12) NOT NULL,
    `LastUpdDate` datetime    NOT NULL,
    `CreateUser`  varchar(12) NOT NULL,
    `CreateDate`  datetime    NOT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblVendor_AuditLog`
--


CREATE TABLE `tblVendor_AuditLog`
(
    `ID`             int(6)                                              NOT NULL AUTO_INCREMENT,
    `XactionID`      int(11)                                             NOT NULL DEFAULT '0',
    `ACCode`         varchar(6)                                          NOT NULL DEFAULT '',
    `EpicorCode`     varchar(6)                                          NOT NULL,
    `AccrualCode`    varchar(6)                                          NOT NULL DEFAULT '',
    `CoName`         varchar(80)                                         NOT NULL DEFAULT '',
    `Co_Address1`    text                                                NOT NULL,
    `Co_Address2`    text,
    `Co_Address3`    text,
    `Co_CityID`      int(10)                                                      DEFAULT NULL,
    `Co_CountryID`   char(3)                                             NOT NULL,
    `Address`        text                                                NOT NULL,
    `Tel`            varchar(20)                                         NOT NULL DEFAULT '',
    `Fax`            varchar(20)                                         NOT NULL DEFAULT '',
    `Attn`           varchar(20)                                         NOT NULL DEFAULT '',
    `Email`          varchar(50)                                         NOT NULL,
    `Type`           varchar(4)                                          NOT NULL DEFAULT '',
    `LastUpdatedBy`  varchar(12) CHARACTER SET latin1 COLLATE latin1_bin NOT NULL DEFAULT '',
    `LastModifiedOn` datetime                                            NOT NULL DEFAULT '0000-00-00 00:00:00',
    `vendor_status`  varchar(1)                                          NOT NULL DEFAULT 'N',
    `vendor_type`    varchar(10)                                                  DEFAULT NULL,
    `GroupID`        int(6)                                                       DEFAULT NULL,
    `CarrierManager` varchar(12)                                                  DEFAULT NULL,
    `Verifier`       varchar(20)                                                  DEFAULT NULL,
    `CR_filtered`    int(1)                                              NOT NULL DEFAULT '0',
    `PaymentGroup`   int(6)                                                       DEFAULT NULL,
    `GroupPayer`     int(1)                                                       DEFAULT NULL,
    `VIMID`          binary(16)                                                   DEFAULT NULL,
    PRIMARY KEY (`ID`)
);

--
-- Table structure for table `tblVendor_DB_Audit`
--


CREATE TABLE `tblVendor_DB_Audit`
(
    `AuditID`        bigint(20) unsigned NOT NULL AUTO_INCREMENT,
    `LastAction`     varchar(10) DEFAULT NULL,
    `ThisValue`      varchar(10) DEFAULT NULL,
    `UpdateTime`     datetime    DEFAULT NULL,
    `ID`             int(6)      DEFAULT NULL,
    `ACCode`         varchar(6)  DEFAULT NULL,
    `AccrualCode`    varchar(6)  DEFAULT NULL,
    `CoName`         varchar(80) DEFAULT NULL,
    `Address`        text,
    `Tel`            varchar(20) DEFAULT NULL,
    `Fax`            varchar(20) DEFAULT NULL,
    `Attn`           varchar(20) DEFAULT NULL,
    `Type`           varchar(4)  DEFAULT NULL,
    `LastUpdatedBy`  varchar(12) DEFAULT NULL,
    `LastModifiedOn` datetime    DEFAULT NULL,
    PRIMARY KEY (`AuditID`)
);

--
-- Table structure for table `tblWebService`
--


CREATE TABLE `tblWebService`
(
    `ID`             bigint(19)    NOT NULL AUTO_INCREMENT,
    `METHOD`         varchar(10)   NOT NULL,
    `URI`            varchar(2048) NOT NULL,
    `ISACTIVE`       int(11)       NOT NULL DEFAULT '1',
    `CREATED_DT`     timestamp     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `CREATED_BY`     varchar(45)   NOT NULL,
    `UPDATED_DT`     timestamp     NULL     DEFAULT NULL,
    `UPDATED_BY`     varchar(45)            DEFAULT NULL,
    `ALLOW_WILDCARD` int(11)                DEFAULT '0',
    `REQUIRE_AUTH`   int(11)                DEFAULT '1',
    PRIMARY KEY (`ID`),
    UNIQUE KEY `id_UNIQUE` (`ID`)
);
