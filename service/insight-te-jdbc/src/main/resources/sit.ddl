CREATE TABLE `tblAppStatus`
(
    `ID`         char(2)  NOT NULL DEFAULT '',
    `StatusName` char(30) NOT NULL DEFAULT '',
    PRIMARY KEY (`ID`)
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1
  PACK_KEYS = 1;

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
) ENGINE = InnoDB
  AUTO_INCREMENT = 26340
  DEFAULT CHARSET = latin1;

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
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1;

CREATE TABLE `tblCo_Entities`
(
    `CoCode`   char(3)      NOT NULL DEFAULT '',
    `CoName`   varchar(200) NOT NULL DEFAULT '',
    `Active`   int(1)       NOT NULL DEFAULT '1',
    `HvStaff`  int(1)       NOT NULL DEFAULT '0',
    `ACCode`   char(5)      NOT NULL,
    `SignedCo` int(2)       NOT NULL,
    PRIMARY KEY (`CoCode`)
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1;

CREATE TABLE `tblDepartment`
(
    `ID`       char(3)  NOT NULL DEFAULT '',
    `DeptName` char(50) NOT NULL DEFAULT '',
    `Active`   int(1)   NOT NULL DEFAULT '1',
    PRIMARY KEY (`ID`)
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1
  PACK_KEYS = 1;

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
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1
  PACK_KEYS = 1;

CREATE TABLE `tblOT_CompAppr`
(
    `OTApprover` varchar(50) NOT NULL,
    `GroupID`    varchar(10) NOT NULL,
    `AutoIncID`  int(11)     NOT NULL AUTO_INCREMENT,
    PRIMARY KEY (`AutoIncID`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 4
  DEFAULT CHARSET = latin1;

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
) ENGINE = InnoDB
  AUTO_INCREMENT = 121517
  DEFAULT CHARSET = latin1
  PACK_KEYS = 1;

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
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1;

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
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1;

CREATE TABLE `tblSalesRegion`
(
    `ID`          varchar(4)   NOT NULL DEFAULT '',
    `Description` varchar(200) NOT NULL DEFAULT '',
    `OrderID`     int(2)       NOT NULL DEFAULT '0',
    `ServiceID`   int(1)       NOT NULL DEFAULT '0',
    PRIMARY KEY (`ID`)
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1;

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
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1;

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
) ENGINE = InnoDB
  AUTO_INCREMENT = 10268
  DEFAULT CHARSET = latin1;

CREATE TABLE `tblTitle`
(
    `ID`        char(3)  NOT NULL DEFAULT '',
    `TitleName` char(50) NOT NULL DEFAULT '',
    PRIMARY KEY (`ID`)
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1
  PACK_KEYS = 1;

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
) ENGINE = InnoDB
  AUTO_INCREMENT = 126846
  DEFAULT CHARSET = latin1;

CREATE TABLE `tblEMEvent`
(
    `ID`                  int(11)      NOT NULL AUTO_INCREMENT,
    `Name`                varchar(255) NOT NULL,
    `Type`                varchar(20)  NOT NULL,
    `Status`              varchar(10)  DEFAULT NULL,
    `CountryID`           varchar(3)   NOT NULL,
    `City`                varchar(80)  NOT NULL,
    `Address`             varchar(255) DEFAULT NULL,
    `ShortDesc`           varchar(255) DEFAULT NULL,
    `DetailedDesc`        longtext,
    `StartDate`           datetime     NOT NULL,
    `EndDate`             datetime     NOT NULL,
    `PublishedDate`       datetime     DEFAULT NULL,
    `EnrollDeadlineDate`  datetime     DEFAULT NULL,
    `URL`                 varchar(255) DEFAULT NULL,
    `RequireCEOAppr`      bit(1)       NOT NULL,
    `RequireEventAppr`    bit(1)       NOT NULL,
    `SMTApprDeadlineDate` datetime     DEFAULT NULL,
    `EnableEnroll`        bit(1)       NOT NULL,
    `CreatedBy`           varchar(12)  NOT NULL,
    `CreatedDate`         datetime     NOT NULL,
    `UpdatedBy`           varchar(12)  DEFAULT NULL,
    `UpdatedDate`         datetime     NOT NULL,
    PRIMARY KEY (`ID`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 214
  DEFAULT CHARSET = utf8;

CREATE TABLE `tblEMEventEnroll`
(
    `ID`             int(11)     NOT NULL AUTO_INCREMENT,
    `EventID`        int(11)     NOT NULL,
    `RequesterLogin` varchar(12) NOT NULL,
    `Status`         varchar(20) NOT NULL,
    `ReasonCode`     varchar(20)  DEFAULT NULL,
    `ReasonOthers`   varchar(255) DEFAULT NULL,
    `Justification`  varchar(255) DEFAULT NULL,
    `Attend`         bit(1)       DEFAULT NULL,
    `SubmittedDate`  datetime     DEFAULT NULL,
    `CreatedBy`      varchar(12) NOT NULL,
    `CreatedDate`    datetime    NOT NULL,
    `UpdatedBy`      varchar(12)  DEFAULT NULL,
    `UpdatedDate`    datetime    NOT NULL,
    PRIMARY KEY (`ID`),
    KEY `IDX_tblEMEventEnroll_EVENT_ID` (`EventID`),
    CONSTRAINT `FK_tblEMEventEnroll_EVENT_ID` FOREIGN KEY (`EventID`) REFERENCES `tblEMEvent` (`ID`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 223
  DEFAULT CHARSET = utf8;

CREATE TABLE `tblTEJoinEvent`
(
    `ID`             int(10)      NOT NULL AUTO_INCREMENT,
    `TEID`           int(10)      NOT NULL,
    `TravelPlan`     int(10)      NOT NULL,
    `EventID`        int(10)               DEFAULT NULL,
    `EventName`      varchar(255) NOT NULL,
    `JoinReasonCode` varchar(10)           DEFAULT NULL,
    `JoinReasonText` text,
    `CreateBy`       varchar(40)  NOT NULL,
    `CreateDate`     timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `UpdateBy`       varchar(40)  NOT NULL,
    `UpdateDate`     timestamp    NOT NULL DEFAULT '0000-00-00 00:00:00',
    PRIMARY KEY (`ID`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 300
  DEFAULT CHARSET = latin1;

CREATE TABLE `ROLE`
(
    `ROLE_ID`      bigint(19)   NOT NULL AUTO_INCREMENT,
    `CODE`         varchar(20)  NOT NULL,
    `NAME`         varchar(100) NOT NULL,
    `PRECEDENCE`   int(11)     DEFAULT NULL,
    `CUSTOMER_REQ` tinyint(1)   NOT NULL,
    `SERVICE_REQ`  tinyint(1)   NOT NULL,
    `STATE`        varchar(50) DEFAULT NULL,
    `CREATED_DT`   datetime    DEFAULT NULL,
    `CREATED_BY`   varchar(12) DEFAULT NULL,
    `UPDATED_DT`   datetime    DEFAULT NULL,
    `UPDATED_BY`   varchar(12) DEFAULT NULL,
    PRIMARY KEY (`ROLE_ID`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1049
  DEFAULT CHARSET = utf8;

CREATE TABLE `USER`
(
    `USER_ID`                bigint(19)    NOT NULL AUTO_INCREMENT,
    `LOGIN_NAME`             varchar(100)           DEFAULT NULL,
    `PWD_RESET`              tinyint(1)    NOT NULL,
    `EMAIL`                  varchar(100)           DEFAULT NULL,
    `NAME`                   varchar(100)           DEFAULT NULL,
    `STATE`                  varchar(100)           DEFAULT NULL,
    `ALLOW_CONCURRENT_LOGIN` decimal(1, 0) NOT NULL DEFAULT '0',
    `PREFERRED_LOCALE`       bigint(19)    NOT NULL DEFAULT '1',
    `LOGIN_ATTEMPT`          int(1)        NOT NULL DEFAULT '0',
    `HOMEPAGE`               varchar(100)           DEFAULT NULL,
    `LAST_SYSTEM_READ_TIME`  datetime               DEFAULT NULL,
    `LAST_USER_READ_TIME`    datetime               DEFAULT NULL,
    `CREATED_DT`             datetime      NOT NULL,
    `CREATED_BY`             varchar(12)   NOT NULL,
    `UPDATED_DT`             datetime               DEFAULT NULL,
    `UPDATED_BY`             varchar(12)            DEFAULT NULL,
    `SYSTEM_ID`              char(3)                DEFAULT NULL,
    PRIMARY KEY (`USER_ID`),
    KEY `FK_LOGIN_NAME` (`LOGIN_NAME`),
    KEY `FK_USER_SPU_ID` (`USER_ID`),
    KEY `LOCALE_ID` (`PREFERRED_LOCALE`),
    KEY `SYSTEM_ID` (`SYSTEM_ID`),
    CONSTRAINT `LOCALE_ID` FOREIGN KEY (`PREFERRED_LOCALE`) REFERENCES `LOCALE` (`LOCALE_ID`) ON DELETE NO ACTION ON UPDATE NO ACTION,
    CONSTRAINT `USER_ibfk_1` FOREIGN KEY (`SYSTEM_ID`) REFERENCES `SYSTEM` (`SYSTEM_ID`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1060
  DEFAULT CHARSET = utf8;

CREATE TABLE `USER_ROLE_REL`
(
    `USER_ID`    bigint(19)  NOT NULL,
    `ROLE_ID`    bigint(19)  NOT NULL,
    `CREATED_DT` datetime    NOT NULL,
    `CREATED_BY` varchar(12) NOT NULL,
    `UPDATED_DT` datetime     DEFAULT NULL,
    `UPDATED_BY` varchar(12)  DEFAULT NULL,
    `STATE`      varchar(100) DEFAULT NULL,
    PRIMARY KEY (`USER_ID`, `ROLE_ID`),
    KEY `FK_USER_ROLE_REL_USER` (`USER_ID`),
    KEY `FK_USER_ROLE_REL_ROLE` (`ROLE_ID`),
    CONSTRAINT `FK_USER_ROLE_REL_ROLE_ID` FOREIGN KEY (`ROLE_ID`) REFERENCES `ROLE` (`ROLE_ID`) ON DELETE NO ACTION ON UPDATE NO ACTION,
    CONSTRAINT `FK_USER_ROLE_REL_USER_ID` FOREIGN KEY (`USER_ID`) REFERENCES `USER` (`USER_ID`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8;