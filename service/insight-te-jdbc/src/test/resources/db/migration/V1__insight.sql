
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
    `ApprovedAmtUSD` decimal(15,4) DEFAULT NULL,
    `ProductCode` varchar(30) DEFAULT NULL,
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
    KEY `tblCity_CityCode` (`CityCode`),
    KEY `tblCity_CountryID` (`CountryID`)
);

INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (1, '203', 'Cairo', 'EGY', 'Africa', 30.00, 31.00, 1, '2000-01-01 00:00:00', 'insight',
        '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (2, '456', 'Seattle', 'USA', 'North America', 47.68, -122.25, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (3, '954', 'Florida', 'USA', 'North America', 28.50, -82.00, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (4, 'ADH_UAE', 'U.A.E-Abu Dhabi', 'ARE', 'Middle East', 24.47, 54.42, 1,
        '2000-01-01 00:00:00', 'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (5, 'BAL', 'Bali', 'IDN', 'Asia', -8.33, 115.00, 1, '2000-01-01 00:00:00', 'insight',
        '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (6, 'BKK', 'Thailand - Bangkok', 'THA', 'Asia', 14.00, 100.50, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (7, 'BOG', 'Bangladesh-Bogra', 'BGD', 'Asia', 23.70, 90.50, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (8, 'BOR', 'Bornea', 'IDN', 'Asia', 0.50, 113.00, 1, '2000-01-01 00:00:00', 'insight',
        '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (9, 'BRE', 'Brewster', 'USA', 'North America', 34.00, -118.17, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (10, 'CHE', 'Chennai', 'IND', 'Asia', 13.08, 80.15, 1, '2000-01-01 00:00:00', 'insight',
        '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (11, 'CHH', 'Taiwan - Chang-Hwa', 'TWN', 'Asia', 23.93, 120.50, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (12, 'CLI', 'Taiwan - Chung-Li', 'TWN', 'Asia', 24.92, 121.13, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (13, 'CTG', 'Bangladesh - Chittagong', 'BGD', 'Asia', 22.33, 91.80, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (14, 'CUR', 'Curepipe', 'MUS', 'Africa', -20.00, 57.00, 1, '2000-01-01 00:00:00', 'insight',
        '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (15, 'C_BA1', 'PRC - Baoan', 'CHN', 'Asia', 22.53, 113.97, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (16, 'C_BE', 'PRC - Beijing', 'CHN', 'Asia', 40.00, 116.00, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (17, 'C_BGL1', 'PRC - BaGuaLing', 'CHN', 'Asia', 22.57, 114.10, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (18, 'C_BJ', 'PRC - Buji', 'CHN', 'Asia', 22.57, 114.10, 0, '2000-01-01 00:00:00', 'insight',
        '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (19, 'C_BL', 'PRC - Bagualing', 'CHN', 'Asia', 22.57, 114.10, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (20, 'C_BO', 'PRC - BaoAn', 'CHN', 'Asia', 22.53, 113.97, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (21, 'C_CQ', 'PRC - Chongqing', 'CHN', 'Asia', 29.50, 106.58, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (22, 'C_CZ', 'PRC - Chengzhou', 'CHN', 'Asia', 34.75, 113.63, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (23, 'C_DA', 'PRC - Dailian', 'CHN', 'Asia', 38.88, 121.58, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (24, 'C_DG', 'PRC - Dongguan', 'CHN', 'Asia', 22.97, 113.73, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (25, 'C_FJ', 'PRC - Fujian', 'CHN', 'Asia', 26.00, 118.00, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (26, 'C_FT', 'PRC - Futian', 'CHN', 'Asia', 22.57, 114.10, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (27, 'C_FY', 'PRC - Fuyong', 'CHN', 'Asia', 22.67, 113.80, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (28, 'C_FZ', 'PRC - Fuzhou', 'CHN', 'Asia', 28.05, 116.25, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (29, 'C_GL', 'PRC - Guilin', 'CHN', 'Asia', 25.35, 110.18, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (30, 'C_GZ', 'PRC - Guangzhou', 'CHN', 'Asia', 23.07, 113.15, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (31, 'C_HB', 'PRC - Haiban', 'CHN', 'Asia', 23.00, 113.25, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (32, 'C_HUZ', 'PRC - Huang Ziang', 'CHN', 'Asia', 22.97, 113.73, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (33, 'C_HZ', 'PRC - Huizhu', 'CHN', 'Asia', 23.00, 114.38, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (34, 'C_KS', 'PRC - Kungshen', 'CHN', 'Asia', 31.25, 121.43, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (35, 'C_ML', 'PRC - Meilin', 'CHN', 'Asia', 19.97, 110.48, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (36, 'C_NB', 'PRC - NingBo', 'CHN', 'Asia', 29.90, 121.55, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (37, 'C_NH', 'PRC - Nan Hai Xian', 'CHN', 'Asia', 23.00, 113.25, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (38, 'C_NJ', 'PRC - Nanjing', 'CHN', 'Asia', 32.05, 118.73, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (39, 'C_NS', 'PRC - Nanshan', 'CHN', 'Asia', 22.57, 114.10, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (40, 'C_PD', 'PRC - Pudong', 'CHN', 'Asia', 31.25, 121.43, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (41, 'C_PY', 'PRC - Panyu', 'CHN', 'Asia', 22.93, 113.37, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (42, 'C_QD', 'PRC - Qingdao', 'CHN', 'Asia', 36.08, 120.33, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (44, 'C_SDE', 'PRC - ShunDe', 'CHN', 'Asia', 22.70, 113.23, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (45, 'C_SH', 'PRC - Shanghai', 'CHN', 'Asia', 31.14, 121.27, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (46, 'C_SI', 'PRC - Sichuan', 'CHN', 'Asia', 31.00, 104.00, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (47, 'C_SK', 'PRC - Shekou', 'CHN', 'Asia', 22.48, 113.92, 0, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (48, 'C_ST', 'PRC - Shantou', 'CHN', 'Asia', 23.30, 116.67, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (49, 'C_STJ', 'PRC - Shataujia', 'CHN', 'Asia', 22.57, 114.10, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (50, 'C_SU', 'PRC - Suzhou', 'CHN', 'Asia', 31.35, 120.67, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (51, 'C_SW', 'PRC - Sawan', 'CHN', 'Asia', 22.57, 114.10, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (52, 'C_SZ', 'PRC - Shenzhen', 'CHN', 'Asia', 22.57, 114.10, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (53, 'C_TJ', 'PRC - Tianjin', 'CHN', 'Asia', 39.13, 117.20, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (54, 'C_TP', 'PRC - Taiping', 'CHN', 'Asia', 24.12, 120.72, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (55, 'C_WH', 'PRC - Wuhan', 'CHN', 'Asia', 30.58, 114.32, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (56, 'C_XM', 'PRC - Xiamen', 'CHN', 'Asia', 24.43, 118.12, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (57, 'C_ZH', 'PRC - Zhuhai', 'CHN', 'Asia', 22.30, 113.57, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (58, 'C_ZS', 'PRC - Zhongshan', 'CHN', 'Asia', 22.53, 113.37, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (59, 'C_ZZ', 'PRC - Zhengzhou', 'CHN', 'Asia', 34.75, 113.63, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (60, 'DAH', 'Bangladesh - Dhaka', 'BGD', 'Asia', 23.70, 90.50, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (61, 'DAM_SA', 'Saudi Arabia-Damam', 'SAU', 'Middle East', 26.43, 50.12, 1,
        '2000-01-01 00:00:00', 'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (62, 'DUB_UAE', 'U.A.E-Dubai', 'ARE', 'Middle East', 25.23, 55.28, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (63, 'GEO_TB', 'Tbilisi', 'GEO', '', 41.72, 44.80, 1, '2000-01-01 00:00:00', 'insight',
        '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (64, 'HCM', 'Viet-Ho Chi Ming City', 'VNM', 'Asia', 10.45, 106.40, 1, '2000-01-01 00:00:00',
        'insight', '2000-01-01 00:00:00', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (2547, ' ', 'Darmstadt', 'DEU', 'Western Europe', null, null, 1, '2016-09-05 12:57:07',
        'insight', '2016-09-05 12:57:07', 'insight');
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (2548, '', 'Stafford', 'GBR', 'Europe', null, null, 1, null, null, null, null);
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (2549, '', 'Gland', 'CHE', 'Europe', null, null, 1, null, null, null, null);
INSERT INTO tblCity (ID, CityCode, CityName, CountryID, Region, Latitude, Longitude,
                              Active, CreateDate, CreateUser, LastUpdDate, LastUpdUser)
VALUES (2550, '', 'Woodmead', 'ZAF', 'Africa', null, null, 1, null, null, null, null);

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

INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Aruba', 'ABW', '', 'USD', '', 'N', 12.50, -70.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Afghanistan', 'AFG', 'E430', 'AFA', '', 'N', 1.00, 12.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Angola', 'AGO', '', 'USD', '', 'N', -12.00, 18.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Anguilla', 'AIA', '', 'USD', '', 'N', 18.23, -63.08, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Albania', 'ALB', '', 'ALL', '', 'N', 41.00, 20.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Andorra', 'AND', '', 'USD', '', 'N', 42.50, 1.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Netherlands Antilles', 'ANT', '', 'USD', '', 'N', 12.25, -68.75, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('United Arab Emirates', 'ARE', 'EQ30', 'AED', '', 'N', 23.83, 54.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Argentina', 'ARG', '', 'ARS', '', 'N', -35.00, -66.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Armenia', 'ARM', '', 'USD', '', 'N', 40.00, 44.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('American Samoa', 'ASM', '', 'USD', '', 'N', -14.33, -170.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Antarctica', 'ATA', '', 'USD', '', 'N', -90.00, 0.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('French Southern Territories', 'ATF', '', 'USD', '', 'N', -43.00, 67.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Antigua And Barbuda', 'ATG', '', 'USD', '', 'N', 17.15, -61.82, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Australia', 'AUS', 'EB30', 'AUD', 'Australian', 'Y', -23.00, 135.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Austria', 'AUT', 'E630', 'ATS', '', 'N', 47.00, 14.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Azerbaijan', 'AZE', '', 'AZM', '', 'N', 40.33, 48.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Burundi', 'BDI', '', 'USD', '', 'N', -3.25, 30.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Belgium', 'BEL', '', 'EUR', '', 'N', 51.00, 4.67, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Benin', 'BEN', '', 'USD', '', 'N', 10.00, 2.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Burkina Faso', 'BFA', '', 'XOF', '', 'N', 12.00, -1.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bangladesh', 'BGD', 'EQ30', 'BDT', '', 'N', 24.00, 90.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bulgaria', 'BGR', '', 'BGL', '', 'N', 42.58, 25.50, 'EMMEA', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bahrain', 'BHR', '', 'BHD', '', 'N', 26.00, 50.58, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bahamas', 'BHS', '', 'USD', '', 'N', 24.00, -75.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bosnia And Herzegowina', 'BIH', '', 'USD', '', 'N', 44.00, 18.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Belarus', 'BLR', '', 'USD', '', 'N', 53.00, 28.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Belize', 'BLZ', '', 'USD', '', 'N', 17.42, -88.20, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bermuda', 'BMU', '', 'USD', '', 'N', 32.75, -65.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bolivia', 'BOL', '', 'USD', '', 'N', -17.10, -64.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Brazil', 'BRA', '', 'BRL', '', 'N', -10.00, -50.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Barbados', 'BRB', '', 'BBD', '', 'N', 13.00, -59.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Brunei Darussalam', 'BRN', 'ES30', 'BND', '', 'N', 4.83, 115.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bhutan', 'BTN', '', 'USD', '', 'N', 27.42, 90.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Bouvet Island', 'BVT', '', 'USD', '', 'N', -54.43, 3.40, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Botswana', 'BWA', '', 'BWP', '', 'Y', -22.00, 24.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Central African Republic', 'CAF', '', 'USD', '', 'N', 7.00, 20.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Canada', 'CAN', '', 'CAD', 'Canadian', 'N', 66.00, -100.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cocos (keeling) Islands', 'CCK', '', 'USD', '', 'N', -12.50, 96.83, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Switzerland', 'CHE', '', 'CHF', '', 'N', 46.50, 8.00, 'Western Europe', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Chile', 'CHL', '', 'CLP', '', 'N', -35.00, -72.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('China', 'CHN', 'E130', 'RMB', '', 'Y', 30.00, 110.00, 'CHINA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cote d`Ivoire', 'CIV', '', 'USD', '', 'N', 8.00, -5.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cameroon', 'CMR', '', 'USD', '', 'N', 6.00, 12.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Democratic Republic of the Congo', 'COD', '', 'USD', '', 'N', -3.00, 22.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('The Republic of the Congo', 'COG', '', 'XAF', '', 'N', -3.00, 22.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cook Islands', 'COK', '', 'NZD', '', 'N', -17.00, -160.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Colombia', 'COL', '', 'COP', '', 'N', 3.75, -73.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Comoros', 'COM', '', 'USD', '', 'N', -12.17, 44.25, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cape Verde', 'CPV', '', 'USD', '', 'N', 16.00, -24.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Costa Rica', 'CRI', '', 'USD', '', 'N', 10.00, -84.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cuba', 'CUB', '', 'USD', '', 'N', 22.00, -79.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Christmas Island', 'CXR', '', 'AUD', '', 'N', 2.00, -157.50, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cayman Islands', 'CYM', '', 'USD', '', 'N', 19.73, -79.80, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cyprus', 'CYP', '', 'CYP', '', 'N', 35.00, 33.00, 'EMMEA', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Czech Republic', 'CZE', '', 'CZK', '', 'N', 49.50, 15.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Germany', 'DEU', 'EK30', 'EUR', '', 'Y', 52.00, 10.83, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Djibouti', 'DJI', '', 'USD', '', 'N', 12.00, 43.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Dominica', 'DMA', '', 'USD', '', 'N', 15.33, -61.33, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Denmark', 'DNK', '', 'DKK', '', 'N', 55.50, 9.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Dominican Republic', 'DOM', '', 'USD', '', 'N', 19.00, -70.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Algeria', 'DZA', '', 'DZD', '', 'N', 35.17, 3.18, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Ecuador', 'ECU', '', 'ECS', '', 'N', -2.00, -78.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Egypt', 'EGY', 'EY30', 'EGP', '', 'N', 28.00, 31.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Eritrea', 'ERI', '', 'USD', '', 'N', 14.00, 41.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Western Sahara', 'ESH', '', 'USD', '', 'N', 25.00, -13.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Spain', 'ESP', '', 'EUR', '', 'N', 40.00, -5.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Estonia', 'EST', '', 'EEK', '', 'N', 58.50, 25.50, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Ethiopia', 'ETH', '', 'ETB', '', 'N', 8.00, 40.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Finland', 'FIN', 'EW30', 'FIM', '', 'N', 63.00, 27.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Fiji', 'FJI', 'EB20', 'FJD', '', 'N', -17.33, 179.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Falkland Islands (malvinas)', 'FLK', '', 'USD', '', 'N', -51.50, -59.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('France', 'FRA', '', 'EUR', '', 'N', 47.00, 3.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Faroe Islands', 'FRO', '', 'USD', '', 'N', 62.00, -7.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Micronesia, Federated States Of', 'FSM', '', 'USD', '', 'N', 8.00, 160.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Gabon', 'GAB', '', 'USD', '', 'N', -0.17, 10.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('United Kingdom', 'GBR', 'EZ30', 'GBP', 'British', 'Y', 55.00, -3.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Georgia', 'GEO', '', 'GEL', '', 'N', 41.72, 44.80, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Ghana', 'GHA', '', 'GHS', '', 'N', 6.00, -1.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Gibraltar', 'GIB', '', 'USD', '', 'N', 36.18, -5.37, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Guinea', 'GIN', '', 'USD', '', 'N', 10.33, -10.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Guadeloupe', 'GLP', '', 'FRF', '', 'N', 16.33, -61.67, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Gambia', 'GMB', '', 'GMD', '', 'N', 13.42, -16.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Guinea-bissau', 'GNB', '', 'USD', '', 'N', 12.00, -15.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Equatorial Guinea', 'GNQ', '', 'USD', '', 'N', 2.00, 8.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Greece', 'GRC', '', 'EUR', '', 'N', 40.00, 23.00, 'EMMEA', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Grenada', 'GRD', '', 'USD', '', 'N', 12.17, -61.67, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Greenland', 'GRL', '', 'DKK', '', 'N', 66.00, -45.00, 'Western Europe', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Guatemala', 'GTM', '', 'GTQ', '', 'N', 15.67, -90.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('French Guiana', 'GUF', '', 'USD', '', 'N', 4.00, -53.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Guam', 'GUM', '', 'USD', '', 'N', 13.50, 144.67, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Guernsey', 'GUR', '', 'GBP', '', 'N', 49.46, 2.58, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Guyana', 'GUY', '', 'USD', '', 'N', 5.00, -59.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Hawaii', 'HAW', 'EX30', 'USD', '', 'N', 19.50, -155.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Hong Kong', 'HKG', 'E330', 'HKD', 'Hong Kong', 'Y', 22.25, 114.20, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Heard And Mc Donald Islands', 'HMD', '', 'USD', '', 'N', -53.12, 73.33, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Honduras', 'HND', '', 'USD', '', 'N', 14.67, -86.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Croatia (local Name: Hrvatska)', 'HRV', '', 'HRK', '', 'N', 46.00, 17.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Haiti', 'HTI', '', 'USD', '', 'N', 19.00, -72.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Hungary', 'HUN', '', 'HUF', '', 'N', 47.33, 19.33, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Indonesia', 'IDN', 'EJ30', 'IDR', '', 'Y', -5.00, 115.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('India', 'IND', 'ER30', 'INR', 'Indian', 'Y', 20.00, 80.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('British Indian Ocean Territory', 'IOT', '', 'USD', '', 'N', -6.00, 71.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Ireland', 'IRL', 'EZ30', 'IEP', '', 'N', 53.00, -8.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Iran', 'IRN', 'E430', 'IRR', '', 'N', 33.00, 53.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Iraq', 'IRQ', 'E430', 'IQD', '', 'N', 33.00, 44.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Iceland', 'ISL', '', 'ISK', '', 'N', 65.00, -19.00, 'Western Europe', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Israel', 'ISR', '', 'ILS', '', 'N', 32.00, 34.83, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Italy', 'ITA', '', 'ITL', '', 'N', 42.00, 13.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Jamaica', 'JAM', '', 'JMD', '', 'N', 18.17, -77.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Jordan', 'JOR', '', 'JOD', '', 'N', 31.00, 36.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Japan', 'JPN', 'EA30', 'JPY', 'Japan', 'Y', 35.75, 139.75, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Kazakhstan', 'KAZ', 'EI30', 'KZT', '', 'N', 47.00, 65.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Kenya', 'KEN', '', 'KES', '', 'N', 1.00, 38.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Kyrgyzstan', 'KGZ', '', 'KGS', '', 'N', 42.00, 75.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Cambodia', 'KHM', 'E730', 'KHR', '', 'N', 12.25, 105.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Kiribati', 'KIR', '', 'USD', '', 'N', 1.00, 176.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Saint Kitts And Nevis', 'KNA', '', 'USD', '', 'N', 17.42, -62.75, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Korea', 'KOR', 'EC30', 'KRW', '', 'Y', 36.00, 128.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Kuwait', 'KWT', 'ED30', 'KWD', '', 'N', 29.50, 47.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Lao Peoples Democratic Republic', 'LAO', 'EL30', 'LAK', '', 'N', 17.75, 105.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Lebanon', 'LBN', '', 'LBP', '', 'N', 34.00, 36.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Liberia', 'LBR', '', 'LRD', '', 'N', 6.50, -9.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Libyan Arab Jamahiriya', 'LBY', '', 'LYD', '', 'N', 27.00, 17.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Saint Lucia', 'LCA', '', 'USD', '', 'N', 13.92, -61.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Liechtenstein', 'LIE', '', 'USD', '', 'N', 47.13, 9.58, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Sri Lanka', 'LKA', 'ET30', 'LKR', '', 'N', 7.50, 80.83, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Lesotho', 'LSO', '', 'USD', '', 'N', -29.67, 28.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Lithuania', 'LTU', '', 'LTL', '', 'N', 55.50, 24.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Luxembourg', 'LUX', '', 'LUF', '', 'N', 50.00, 6.00, 'EMMEA', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Latvia', 'LVA', '', 'LVL', '', 'N', 56.83, 24.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Macau', 'MAC', 'E330', 'MOP', '', 'N', 22.27, 113.58, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Morocco', 'MAR', '', 'MAD', '', 'N', 32.00, -5.83, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Monaco', 'MCO', '', 'FRF', '', 'N', 43.77, 7.38, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Moldova, Republic Of', 'MDA', '', 'USD', '', 'N', 47.00, 28.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Madagascar', 'MDG', '', 'MGF', '', 'N', -20.00, 46.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Maldives', 'MDV', 'EM10', 'MVR', '', 'N', 7.00, 73.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Mexico', 'MEX', '', 'MXN', '', 'N', 20.00, -100.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Marshall Islands', 'MHL', '', 'USD', '', 'N', 9.00, 171.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Macedonia, The Former Yugoslav Republic Of', 'MKD', '', 'MKD', '', 'N', 41.88, 21.67,
        'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Mali', 'MLI', '', 'MLF', '', 'N', 15.00, -2.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Malta', 'MLT', '', 'MTL', '', 'N', 35.83, 14.58, 'EMMEA', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Myanmar', 'MMR', '', 'MMK', '', 'N', 21.00, 96.50, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Mongolia', 'MNG', 'EU30', 'MNT', '', 'N', 47.00, 103.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Northern Mariana Islands', 'MNP', '', 'USD', '', 'N', 17.33, 145.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Mozambique', 'MOZ', 'E230', 'MZN', '', 'Y', -19.00, 35.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Mauritania', 'MRT', '', 'USD', '', 'N', 20.83, -10.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Montserrat', 'MSR', '', 'USD', '', 'N', 16.67, -62.17, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Martinique', 'MTQ', '', 'FRF', '', 'N', 14.67, -61.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Mauritius', 'MUS', 'E530', 'MUR', '', 'N', -20.00, 57.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Malawi', 'MWI', '', 'MWK', '', 'N', -13.00, 34.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Malaysia', 'MYS', 'EG30', 'MYR', 'Malaysia', 'N', 5.00, 110.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Mayotte', 'MYT', '', 'USD', '', 'N', -12.80, 45.30, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Namibia', 'NAM', '', 'NAD', '', 'N', -22.00, 18.15, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('New Caledonia', 'NCL', '', 'XPF', '', 'N', -17.82, 160.08, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Niger', 'NER', '', 'XOF', '', 'N', 13.50, 10.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Norfolk Island', 'NFK', '', 'USD', '', 'N', -29.03, 167.95, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Nigeria', 'NGA', '', 'NGN', '', 'N', 8.50, 8.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Nicaragua', 'NIC', '', 'USD', '', 'N', 11.67, -85.50, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Niue', 'NIU', '', 'USD', '', 'N', -19.03, -169.87, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Netherlands', 'NLD', 'EH30', 'EUR', '', 'N', 52.00, 5.50, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Norway', 'NOR', '', 'NOK', '', 'N', 67.00, 11.00, 'Western Europe', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Nepal', 'NPL', 'EN30', 'NPR', '', 'N', 28.00, 84.50, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Nauru', 'NRU', '', 'USD', '', 'N', -0.93, 166.92, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('New Zealand', 'NZL', '', 'NZD', '', 'N', -40.00, 176.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Oman', 'OMN', 'EO10', 'OMR', '', 'N', 23.00, 58.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Pakistan', 'PAK', 'EP30', 'PKR', '', 'N', 30.00, 70.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Panama', 'PAN', '', 'USD', '', 'N', 8.80, -79.92, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Pitcairn', 'PCN', '', 'USD', '', 'N', -25.07, -130.10, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Peru', 'PER', '', 'PEN', '', 'N', -8.00, -75.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Philippines', 'PHL', 'EH30', 'PHP', '', 'N', 12.00, 123.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Palestine', 'PLE', '', 'USD', '', 'N', null, null, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Palau', 'PLW', '', 'USD', '', 'N', 7.50, 134.50, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Papua New Guinea', 'PNG', 'FP30', 'PGK', '', 'N', -5.00, 145.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Poland', 'POL', '', 'PLZ', '', 'N', 52.00, 20.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Puerto Rico', 'PRI', '', 'USD', '', 'N', 18.00, -66.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Korea, Democratic Peoples Republic Of', 'PRK', '', 'KPW', '', 'N', 40.00, 127.00, 'ASIA',
        0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Portugal', 'PRT', '', 'PTE', '', 'N', 40.00, -7.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Paraguay', 'PRY', '', 'PYG', '', 'N', -23.00, -57.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('French Polynesia', 'PYF', '', 'XPF', '', 'N', -15.00, -140.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Qatar', 'QAT', '', 'QAR', '', 'N', 25.50, 51.25, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Reunion', 'REU', '', 'USD', '', 'N', -21.10, 55.60, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Romania', 'ROM', '', 'RON', '', 'N', 46.00, 25.00, 'EMMEA', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Russian Federation', 'RUS', '', 'RUB', '', 'N', 60.00, 100.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Rwanda', 'RWA', '', 'RWF', '', 'N', -2.00, 30.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Saudi Arabia', 'SAU', 'EO30', 'SAR', '', 'N', 26.00, 44.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Sudan', 'SDN', 'ES20', 'SDP', '', 'N', 15.00, 30.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Senegal', 'SEN', '', 'USD', '', 'N', 14.50, -14.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Singapore', 'SGP', 'EE30', 'SGD', 'Singapore', 'Y', 1.00, 104.30, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('South Georgia And The South Sandwich Islands', 'SGS', '', 'USD', '', 'N', -54.50, -37.00,
        'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('St. Helena', 'SHN', '', 'USD', '', 'N', -32.37, 18.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Svalbard And Jan Mayen Islands', 'SJM', '', 'USD', '', 'N', 77.00, 20.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Solomon Islands', 'SLB', '', 'SBD', '', 'N', -6.00, 155.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Sierra Leone', 'SLE', '', 'USD', '', 'N', 9.00, -12.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('El Salvador', 'SLV', '', 'USD', '', 'N', 13.83, -89.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('San Marino', 'SMR', '', 'USD', '', 'N', 43.93, 12.42, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Somalia', 'SOM', '', 'SOS', '', 'N', 7.00, 47.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('St. Pierre And Miquelon', 'SPM', '', 'USD', '', 'N', 46.83, -56.33, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Republic of Serbia', 'SRB', '', 'USD', '', 'N', 44.48, 20.28, 'EMMEA', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Sao Tome And Principe', 'STP', '', 'USD', '', 'N', 1.00, 6.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Suriname', 'SUR', '', 'USD', '', 'N', 4.00, -56.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Slovakia (slovak Republic)', 'SVK', '', 'SKK', '', 'N', 49.00, 20.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Slovenia', 'SVN', '', 'SIT', '', 'N', 46.00, 15.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Sweden', 'SWE', 'EW30', 'SEK', '', 'Y', 67.00, 15.00, 'Western Europe', 1);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Swaziland', 'SWZ', '', 'USD', '', 'N', -26.50, 31.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Seychelles', 'SYC', '', 'SCR', '', 'N', -5.00, 56.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Syrian Arab Republic', 'SYR', '', 'SYP', '', 'N', 35.00, 38.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Turks And Caicos Islands', 'TCA', '', 'USD', '', 'N', 20.33, -71.33, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Chad', 'TCD', '', 'USD', '', 'N', 15.00, 17.25, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Togo', 'TGO', '', 'USD', '', 'N', 6.25, 1.58, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Thailand', 'THA', 'EF30', 'THB', '', 'N', 16.00, 102.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Tajikistan', 'TJK', '', 'USD', '', 'N', 35.50, 70.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Tokelau', 'TKL', '', 'USD', '', 'N', -9.00, -172.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Turkmenistan', 'TKM', '', 'USD', '', 'N', 39.00, 59.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('East Timor', 'TMP', 'EJ30', 'USD', '', 'N', -9.00, 125.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Tonga', 'TON', '', 'USD', '', 'N', -20.00, -173.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Trinidad And Tobago', 'TTO', '', 'USD', '', 'N', -39.17, -62.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Tunisia', 'TUN', '', 'USD', '', 'N', 33.50, 9.17, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Turkey', 'TUR', '', 'TRY', '', 'N', 39.00, 36.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Tuvalu', 'TUV', '', 'USD', '', 'N', -5.33, 174.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Taiwan', 'TWN', 'E030', 'TWD', 'Taiwan', 'N', 24.00, 121.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Tanzania', 'TZA', '', 'TZS', '', 'N', -6.80, 33.97, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Uganda', 'UGA', '', 'UGX', '', 'N', 2.00, 32.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Ukraine', 'UKR', '', 'UAH', '', 'N', 49.00, 32.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Uruguay', 'URY', '', 'UYP', '', 'N', -32.50, -56.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('United States', 'USA', 'EV30', 'USD', '', 'Y', 37.00, -96.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Uzbekistan', 'UZB', 'E930', 'USD', '', 'N', 41.50, 65.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Vatican City State (holy See)', 'VAT', '', 'USD', '', 'N', 41.90, 12.45, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Saint Vincent And The Grenadines', 'VCT', '', 'USD', '', 'N', 13.33, -60.83, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Venezuela', 'VEN', '', 'USD', '', 'N', 8.00, -65.00, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Virgin Islands (british)', 'VGB', '', 'USD', '', 'N', -18.42, -64.50, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Virgin Islands (u.s.)', 'VIR', '', 'USD', '', 'N', 18.33, -64.83, 'US', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Viet Nam', 'VNM', 'EM30', 'USD', '', 'N', 19.00, 106.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Vanuatu', 'VUT', '', 'USD', '', 'N', 15.00, 168.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Wallis And Futuna Islands', 'WLF', '', 'USD', '', 'N', -13.30, -176.20, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Samoa', 'WSM', '', 'USD', '', 'N', -13.48, -169.00, 'ASIA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Yemen', 'YEM', '', 'YER', '', 'N', 15.75, 44.50, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Serbia', 'YUG', '', 'YUM', '', 'N', 44.00, 20.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('South Africa', 'ZAF', '', 'ZAR', '', 'Y', -30.00, 25.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Zambia', 'ZMB', '', 'ZMW', '', 'N', -15.00, 28.00, 'EMMEA', 0);
INSERT INTO tblCountry (CountryName, ID, FinCtyCode, Currency, Nationality, BillAvailable, Latitude,
                        Longitude, Region, EU)
VALUES ('Zimbabwe', 'ZWE', '', 'ZWD', '', 'N', -20.00, 30.00, 'EMMEA', 0);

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
    KEY `tblCountryISO_CityCode` (`countrycode`),
    KEY `tblCountryISO_CityName` (`CountryName`)
);

--
-- Table structure for table `tblCo_Entities`
--

create table tblCo_Entities
(
    CoCode   char(3)      default '' not null
        primary key,
    CoName   varchar(200) default '' not null,
    Active   int(1)       default 1  not null,
    HvStaff  int(1)       default 0  not null,
    ACCode   char(5)                 not null,
    SignedCo int(2)                  not null
);

INSERT INTO tblCo_Entities (CoCode, CoName, Active, HvStaff, ACCode, SignedCo)
VALUES ('000', 'n/a', 0, 1, '', 0);
INSERT INTO tblCo_Entities (CoCode, CoName, Active, HvStaff, ACCode, SignedCo)
VALUES ('002', 'BtN Access Limited', 1, 0, '', 0);
INSERT INTO tblCo_Entities (CoCode, CoName, Active, HvStaff, ACCode, SignedCo)
VALUES ('003', 'BtN Holdings Limited', 1, 0, '', 0);
INSERT INTO tblCo_Entities (CoCode, CoName, Active, HvStaff, ACCode, SignedCo)
VALUES ('004', 'Telecommunications Intl Networks (HK)Ltd', 1, 0, '', 0);
INSERT INTO tblCo_Entities (CoCode, CoName, Active, HvStaff, ACCode, SignedCo)
VALUES ('005', 'Corporate Access Limited', 1, 0, '50000', 0);

--
-- Table structure for table `tblDepartment`
--


CREATE TABLE `tblDepartment`
(
    `ID`       char(3)  NOT NULL DEFAULT '',
    `DeptName` char(50) NOT NULL DEFAULT '',
    `Active`   int(1)   NOT NULL DEFAULT '1',
    `module` varchar(10) DEFAULT NULL,
    PRIMARY KEY (`ID`)
);

INSERT INTO tblDepartment (ID, DeptName, Active)
VALUES ('FLI', 'Logistics & Inventory', 1);
INSERT INTO tblDepartment (ID, DeptName, Active)
VALUES ('HRS', 'Human Resources', 1);
INSERT INTO tblDepartment (ID, DeptName, Active)
VALUES ('IT', 'IT', 1);
INSERT INTO tblDepartment (ID, DeptName, Active)
VALUES ('LEG', 'Legal', 1);
INSERT INTO tblDepartment (ID, DeptName, Active)
VALUES ('MKT', 'Marketing & Communications', 1);
INSERT INTO tblDepartment (ID, DeptName, Active)
VALUES ('MS', 'Managed Security', 1);

--
-- Table structure for table `tblEMEvent`
--


create table tblEMEvent
(
    ID                  int auto_increment
        primary key,
    Name                varchar(255) not null,
    Type                varchar(20)  not null,
    Status              varchar(10)  null,
    CountryID           varchar(3)   not null,
    City                varchar(80)  not null,
    Address             varchar(255) null,
    ShortDesc           varchar(255) null,
    DetailedDesc        longtext     null,
    StartDate           datetime     not null,
    EndDate             datetime     not null,
    PublishedDate       datetime     null,
    EnrollDeadlineDate  datetime     null,
    URL                 varchar(255) null,
    RequireCEOAppr      bit          not null,
    RequireEventAppr    bit          not null,
    SMTApprDeadlineDate datetime     null,
    EnableEnroll        bit          not null,
    CreatedBy           varchar(12)  not null,
    CreatedDate         datetime     not null,
    UpdatedBy           varchar(12)  null,
    UpdatedDate         datetime     not null
);

INSERT INTO tblEMEvent (ID, Name, Type, Status, CountryID, City, Address, ShortDesc,
                                 DetailedDesc, StartDate, EndDate, PublishedDate,
                                 EnrollDeadlineDate, URL, RequireCEOAppr, RequireEventAppr,
                                 SMTApprDeadlineDate, EnableEnroll, CreatedBy, CreatedDate,
                                 UpdatedBy, UpdatedDate)
VALUES (127, 'Capacity Africa 2019', 'EVENT', 'PUBLISHED', 'CAF', 'Rwanda', '',
        'Contact Info : Sara Yip +852 2888 3576 sswyip@pccwglobal.com', '', '2020-11-05 00:00:00',
        '2020-11-06 00:00:00', '2018-09-13 00:09:15', null,
        'http://www.capacityconferences.com/Capacity-Africa ', false, false, null, true, 'INS',
        '2018-09-13 00:09:15', 'INS', '2018-09-13 00:09:15');

--
-- Table structure for table `tblEMEventEnroll`
--

create table tblEMEventEnroll
(
    ID             int auto_increment
        primary key,
    EventID        int          not null,
    RequesterLogin varchar(12)  not null,
    Status         varchar(20)  not null,
    ReasonCode     varchar(20)  null,
    ReasonOthers   varchar(255) null,
    Justification  varchar(255) null,
    Attend         bit          null,
    SubmittedDate  datetime     null,
    CreatedBy      varchar(12)  not null,
    CreatedDate    datetime     not null,
    UpdatedBy      varchar(12)  null,
    UpdatedDate    datetime     not null,
    constraint FK_tblEMEventEnroll_EVENT_ID
        foreign key (EventID) references tblEMEvent (ID)
);

create index IDX_tblEMEventEnroll_EVENT_ID
    on tblEMEventEnroll (EventID);

INSERT INTO tblEMEventEnroll (ID, EventID, RequesterLogin, Status, ReasonCode,
                                       ReasonOthers, Justification, Attend, SubmittedDate,
                                       CreatedBy, CreatedDate, UpdatedBy, UpdatedDate)
VALUES (208, 127, 'klaw', 'WAITING', 'SPK', '', '95854', false, '2019-10-17 08:16:28', 'wongj',
        '2019-10-17 08:16:28', 'wongj', '2019-10-17 08:16:28');
INSERT INTO tblEMEventEnroll (ID, EventID, RequesterLogin, Status, ReasonCode,
                                       ReasonOthers, Justification, Attend, SubmittedDate,
                                       CreatedBy, CreatedDate, UpdatedBy, UpdatedDate)
VALUES (209, 127, 'klaw', 'WAITING', 'SPK', '', 'yoyo', false, '2019-10-17 08:37:55', 'wongj',
        '2019-10-17 08:37:55', 'wongj', '2019-10-17 08:37:55');
INSERT INTO tblEMEventEnroll (ID, EventID, RequesterLogin, Status, ReasonCode,
                                       ReasonOthers, Justification, Attend, SubmittedDate,
                                       CreatedBy, CreatedDate, UpdatedBy, UpdatedDate)
VALUES (210, 127, 'klaw', 'APPROVED', 'SPK', '', 'ttt', false, '2019-10-17 09:03:34', 'wongj',
        '2019-10-17 09:03:34', 'wongj', '2019-10-17 09:03:34');
INSERT INTO tblEMEventEnroll (ID, EventID, RequesterLogin, Status, ReasonCode,
                                       ReasonOthers, Justification, Attend, SubmittedDate,
                                       CreatedBy, CreatedDate, UpdatedBy, UpdatedDate)
VALUES (211, 127, 'klaw', 'WAITING', 'SPK', '', 'fsadf', false, '2019-10-17 10:12:28', 'wongj',
        '2019-10-17 10:12:28', 'wongj', '2019-10-17 10:12:28');
INSERT INTO tblEMEventEnroll (ID, EventID, RequesterLogin, Status, ReasonCode,
                                       ReasonOthers, Justification, Attend, SubmittedDate,
                                       CreatedBy, CreatedDate, UpdatedBy, UpdatedDate)
VALUES (212, 127, 'klaw', 'WAITING', 'SPK', '', 'fsadf', false, '2019-10-17 10:14:31', 'wongj',
        '2019-10-17 10:14:31', 'wongj', '2019-10-17 10:14:31');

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

INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126846, 'TEStatus', 'Status', null, 1, 'S', 'Saved', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126847, 'TEStatus', 'Status', null, 2, 'W', 'Awaiting Approval', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126848, 'TEStatus', 'Status', null, 3, 'A', 'Approved', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126849, 'TEStatus', 'Status', null, 4, 'D', 'Denied', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126850, 'TEStatus', 'Status', null, 5, 'C', 'Cancelled', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126851, 'TEStatus', 'Status', null, 6, 'H', 'On Hold', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126308, 'TE', 'JEREASON', null, 1, 'ATT', 'Attendance', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126309, 'TE', 'JEREASON', null, 2, 'SPK', 'Speaker', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126310, 'TE', 'JEREASON', null, 3, 'SUP', 'Support', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126311, 'TE', 'JEREASON', null, 4, 'MTC', 'Meet Customer', 1, null);
INSERT INTO tblGenericCode (ID, CodeType, CodeCat, FilterCode, Sequence, CodeValue,
                                     Description, ActiveFlag, CodeSubcat)
VALUES (126312, 'TE', 'JEREASON', null, 5, 'OTH', 'Others', 1, null);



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

INSERT INTO tblGroups (ID, GroupsDescription, Label, budget_significance,
                                region_significance, `read_write`, GroupsDescriptionDetail)
VALUES ('ECR', 'Expenses Claim Requester', 0, 0, 0, 0, 'Expenses Claim Requester');
INSERT INTO tblGroups (ID, GroupsDescription, Label, budget_significance,
                                region_significance, `read_write`, GroupsDescriptionDetail)
VALUES ('INS', 'INsight Default Group', 0, 0, 0, 0, 'Default group for all INsight users');
INSERT INTO tblGroups (ID, GroupsDescription, Label, budget_significance,
                                region_significance, `read_write`, GroupsDescriptionDetail)
VALUES ('UCC', 'Usage consolidation controller', 0, 0, 0, 0, 'Usage consolidation controller');
INSERT INTO tblGroups (ID, GroupsDescription, Label, budget_significance,
                                region_significance, `read_write`, GroupsDescriptionDetail)
VALUES ('UCS', 'Usage consolidation supervisor', 0, 0, 0, 0, 'Usage consolidation supervisor');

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
    `HotelStar1` DECIMAL(2,1) DEFAULT NULL,
    `HotelStar2` DECIMAL(2,1) DEFAULT NULL,
    `HotelStar3` DECIMAL(2,1) DEFAULT NULL,
    `GroupApproval` tinyint(1) DEFAULT NULL,
    `GroupAppr` varchar(20) NULL,
    `GroupApprStatus` char(1) NULL,
    `GroupApprDate` datetime NULL,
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

INSERT INTO tblOvTrvl(OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position, Department,
                      LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1, Flight1, Reason1, Contact1,
                      HotelCh1, AirFare1, Entertainment1, InlandExp1, RecreatExp1, SelfMealExp1,
                      OtherTrvlExp1, DateFrm2, DateTo2, Dest2, City2, Flight2, Reason2, Contact2,
                      HotelCh2, AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                      OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3, Contact3,
                      HotelCh3, AirFare3, Entertainment3, InlandExp3, RecreatExp3, SelfMealExp3,
                      OtherTrvlExp3, Balance, AddRemark, OthrExpDesc, CoverDuty, NoOfApprover,
                      Approver1, Date1, Status1, Approver2, Date2, Status2, Approver3, Date3,
                      Status3, SalesApprover, Status4, Date4, BUCFO, Status5, Date5, CEO, Status6,
                      Date6, ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                      Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES ('TE121470', 121469, '2019-08-17 08:35:35', 'aleung2', 'aleung2', '021', 'IT', 'HKD',
        'Economy', '2019-10-19', '2019-10-20', 'CHN', 'Shanghai', 0.00, '', '12345678', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 0.00, '                ', '                ', 'test200708', 1,
        'QCApprover1', NOW(), 'C', '', NOW(), '0', '',
        NOW(), '0', 'QCApprover5', '0', NOW(), 'marc', '0',
        NOW(), '', '0', NOW(), '', NOW(), '0', 'S',
        '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl(OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position, Department,
                      LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1, Flight1, Reason1, Contact1,
                      HotelCh1, AirFare1, Entertainment1, InlandExp1, RecreatExp1, SelfMealExp1,
                      OtherTrvlExp1, DateFrm2, DateTo2, Dest2, City2, Flight2, Reason2, Contact2,
                      HotelCh2, AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                      OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3, Contact3,
                      HotelCh3, AirFare3, Entertainment3, InlandExp3, RecreatExp3, SelfMealExp3,
                      OtherTrvlExp3, Balance, AddRemark, OthrExpDesc, CoverDuty, NoOfApprover,
                      Approver1, Date1, Status1, Approver2, Date2, Status2, Approver3, Date3,
                      Status3, SalesApprover, Status4, Date4, BUCFO, Status5, Date5, CEO, Status6,
                      Date6, ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                      Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES ('TE121471', 1, '2019-08-17 09:05:18', 'klaw', 'klaw', '021', 'IT', '', 'Economy',
        '2019-10-21', '2019-10-22', 'HKG', 'Hong Kong', 0.00, '', '', 0.00, 0.00, 0.00, 0.00, 0.00,
        0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00, 0.00, 0.00,
        0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00, 0.00, 0.00,
        0.00, 0.00, 0.00, '', '', 'Test7Region', 1, 'QCApprover1', NOW(), 'D', '',
        NOW(), '0', '', NOW(), '0', 'frederickc', '0',
        NOW(), 'marc', '0', NOW(), '', '0', NOW(),
        '', NOW(), '0', 'S', '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl(OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position, Department,
                      LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1, Flight1, Reason1, Contact1,
                      HotelCh1, AirFare1, Entertainment1, InlandExp1, RecreatExp1, SelfMealExp1,
                      OtherTrvlExp1, DateFrm2, DateTo2, Dest2, City2, Flight2, Reason2, Contact2,
                      HotelCh2, AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                      OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3, Contact3,
                      HotelCh3, AirFare3, Entertainment3, InlandExp3, RecreatExp3, SelfMealExp3,
                      OtherTrvlExp3, Balance, AddRemark, OthrExpDesc, CoverDuty, NoOfApprover,
                      Approver1, Date1, Status1, Approver2, Date2, Status2, Approver3, Date3,
                      Status3, SalesApprover, Status4, Date4, BUCFO, Status5, Date5, CEO, Status6,
                      Date6, ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                      Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES ('TE121472', 1, '2018-08-17 09:32:35', 'QCRequester1', 'QCRequester1', '021', 'IT', 'HKD',
        'Economy',
        '2018-10-22', '2018-10-23', 'HKG', 'Hong Kong', 0.00, '', '12345678', 0.00, 0.00, 0.00,
        0.00,
        0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00, 0.00,
        0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, '                ', '                ', 'test200708', 1,
        'QCApprover1', '2018-10-25 11:13:14', 'A', '', NOW(), '0', '',
        NOW(), '0', 'QCApprover5', 'W', '2018-10-25 11:13:14', 'marc', '0',
        NOW(), '', '0', NOW(), '', NOW(), '0', 'W',
        '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl(OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position, Department,
                      LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1, Flight1, Reason1, Contact1,
                      HotelCh1, AirFare1, Entertainment1, InlandExp1, RecreatExp1, SelfMealExp1,
                      OtherTrvlExp1, DateFrm2, DateTo2, Dest2, City2, Flight2, Reason2, Contact2,
                      HotelCh2, AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                      OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3, Contact3,
                      HotelCh3, AirFare3, Entertainment3, InlandExp3, RecreatExp3, SelfMealExp3,
                      OtherTrvlExp3, Balance, AddRemark, OthrExpDesc, CoverDuty, NoOfApprover,
                      Approver1, Date1, Status1, Approver2, Date2, Status2, Approver3, Date3,
                      Status3, SalesApprover, Status4, Date4, BUCFO, Status5, Date5, CEO, Status6,
                      Date6, ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                      Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES ('TE121481', 0, '2018-08-25 15:46:41', 'QCRequester1', 'QCRequester1', '01S', 'IT', 'HKD',
        'Economy',
        '2018-10-26', '2018-10-29', 'CAF', 'Rwanda', 10.00, 'test', '345345', 1.00, 1.00, 1.00,
        1.00, 0.00, 1.00, 1.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 6.00, '                ', '', '', 1,
        'QCApprover1', NOW(), 'W', 'QCApprover2', NOW(), 'W', '',
        NOW(), '0', 'frederickc', '0', NOW(), 'marc', '0',
        NOW(), '', '0', NOW(), '', NOW(), '0', 'W',
        '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl(OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position, Department,
                      LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1, Flight1, Reason1, Contact1,
                      HotelCh1, AirFare1, Entertainment1, InlandExp1, RecreatExp1, SelfMealExp1,
                      OtherTrvlExp1, DateFrm2, DateTo2, Dest2, City2, Flight2, Reason2, Contact2,
                      HotelCh2, AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                      OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3, Contact3,
                      HotelCh3, AirFare3, Entertainment3, InlandExp3, RecreatExp3, SelfMealExp3,
                      OtherTrvlExp3, Balance, AddRemark, OthrExpDesc, CoverDuty, NoOfApprover,
                      Approver1, Date1, Status1, Approver2, Date2, Status2, Approver3, Date3,
                      Status3, SalesApprover, Status4, Date4, BUCFO, Status5, Date5, CEO, Status6,
                      Date6, ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                      Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES ('TE121482', 0, '2018-08-28 12:08:01', 'QCRequester1', 'QCRequester1', '01S', 'IT', 'HKD',
        'Economy', '2018-10-05', '2018-10-31', 'HKG', 'Hong Kong', 10.00, 'event', '688979', 9.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 0.00, 9.00, '                ', '',
        '', 1, 'henryay', NOW(), 'W', '', NOW(), '0', '',
        NOW(), '0', 'QCApprover1', '0', NOW(), 'marc', '0',
        NOW(), '', '0', NOW(), '', NOW(), '0', 'W',
        '', 0, 0, 0, 0, 1);

INSERT INTO tblOvTrvl (ID, OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position,
                                Department, LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1,
                                Flight1, Reason1, Contact1, HotelCh1, AirFare1, Entertainment1,
                                InlandExp1, RecreatExp1, SelfMealExp1, OtherTrvlExp1, DateFrm2,
                                DateTo2, Dest2, City2, Flight2, Reason2, Contact2, HotelCh2,
                                AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                                OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3,
                                Contact3, HotelCh3, AirFare3, Entertainment3, InlandExp3,
                                RecreatExp3, SelfMealExp3, OtherTrvlExp3, Balance, AddRemark,
                                OthrExpDesc, CoverDuty, NoOfApprover, Approver1, Date1, Status1,
                                Approver2, Date2, Status2, Approver3, Date3, Status3, SalesApprover,
                                Status4, Date4, BUCFO, Status5, Date5, CEO, Status6, Date6,
                                ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                                Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES (121376, 'TE121376', 0, '2019-01-31 17:39:36', 'QCRequester1', 'QCRequester1', '', 'IT',
        'HKD', 'Economy', '2019-01-01', '2019-01-02', 'CAN', '123', 1.00, '123', '123', 1.00, 1.00,
        1.00, 1.00, 0.00, 1.00, 1.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 6.00, '', '', 'QCRequester2', 1, 'QCApprover1',
        NOW(), '0', '0', NOW(), '0', '0', NOW(),
        '0', 'frederickc', '0', NOW(), 'QCCEO', '0', NOW(), '', '0',
        NOW(), '', NOW(), '0', 'C', '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl (ID, OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position,
                                Department, LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1,
                                Flight1, Reason1, Contact1, HotelCh1, AirFare1, Entertainment1,
                                InlandExp1, RecreatExp1, SelfMealExp1, OtherTrvlExp1, DateFrm2,
                                DateTo2, Dest2, City2, Flight2, Reason2, Contact2, HotelCh2,
                                AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                                OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3,
                                Contact3, HotelCh3, AirFare3, Entertainment3, InlandExp3,
                                RecreatExp3, SelfMealExp3, OtherTrvlExp3, Balance, AddRemark,
                                OthrExpDesc, CoverDuty, NoOfApprover, Approver1, Date1, Status1,
                                Approver2, Date2, Status2, Approver3, Date3, Status3, SalesApprover,
                                Status4, Date4, BUCFO, Status5, Date5, CEO, Status6, Date6,
                                ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                                Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES (121377, 'TE121377', 0, '2019-02-25 16:39:12', 'QCRequester1', 'QCRequester1', '', 'IT',
        'HKD', 'Economy', '2019-02-04', '2019-02-05', 'HKG', 'Tsim Sha Tsui', 0.00, '123', '123',
        1.00, 1.00, 1.00, 1.00, 0.00, 1.00, 1.00, NOW(), NOW(), '', '', 0.00, '', '',
        0.00, 0.00, 0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '',
        0.00, 0.00, 0.00, 0.00, 0.00, 0.00, 0.00, 6.00, '', '', 'QCRequester1', 1,
        'QCApprover1', NOW(), '0', '0', NOW(), '0', '0',
        NOW(), '0', 'jylfung', '0', NOW(), 'marc', '0',
        NOW(), 'marc', '0', NOW(), '', NOW(), '0',
        'S',
        '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl (ID, OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position,
                                Department, LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1,
                                Flight1, Reason1, Contact1, HotelCh1, AirFare1, Entertainment1,
                                InlandExp1, RecreatExp1, SelfMealExp1, OtherTrvlExp1, DateFrm2,
                                DateTo2, Dest2, City2, Flight2, Reason2, Contact2, HotelCh2,
                                AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                                OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3,
                                Contact3, HotelCh3, AirFare3, Entertainment3, InlandExp3,
                                RecreatExp3, SelfMealExp3, OtherTrvlExp3, Balance, AddRemark,
                                OthrExpDesc, CoverDuty, NoOfApprover, Approver1, Date1, Status1,
                                Approver2, Date2, Status2, Approver3, Date3, Status3, SalesApprover,
                                Status4, Date4, BUCFO, Status5, Date5, CEO, Status6, Date6,
                                ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                                Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES (121378, 'TE121378', 0, '2019-02-01 15:09:44', 'QCRequester1', 'QCRequester1', '', 'IT',
        'HKD', 'Economy', '2019-02-11', '2019-02-12', 'HKG', 'HK', 0.00, '123', '123', 1.00, 1.00,
        1.00, 1.00, 0.00, 1.00, 1.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 6.00, '', '', 'QCApprover1', 1, 'QCApprover1',
        NOW(), 'W', '0', NOW(), '0', '0', NOW(),
        '0', 'frederickc', '0', NOW(), 'QCCEO', '0', NOW(), '', '0',
        NOW(), '', NOW(), '0', 'W', '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl (ID, OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position,
                                Department, LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1,
                                Flight1, Reason1, Contact1, HotelCh1, AirFare1, Entertainment1,
                                InlandExp1, RecreatExp1, SelfMealExp1, OtherTrvlExp1, DateFrm2,
                                DateTo2, Dest2, City2, Flight2, Reason2, Contact2, HotelCh2,
                                AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                                OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3,
                                Contact3, HotelCh3, AirFare3, Entertainment3, InlandExp3,
                                RecreatExp3, SelfMealExp3, OtherTrvlExp3, Balance, AddRemark,
                                OthrExpDesc, CoverDuty, NoOfApprover, Approver1, Date1, Status1,
                                Approver2, Date2, Status2, Approver3, Date3, Status3, SalesApprover,
                                Status4, Date4, BUCFO, Status5, Date5, CEO, Status6, Date6,
                                ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                                Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES (121379, 'TE121379', 0, '2019-02-01 15:14:51', 'QCRequester1', 'QCRequester1', '', 'IT',
        'HKD', 'Economy', '2019-02-04', '2019-02-05', 'HKG', '', 0.00, '123', '123', 1.00, 1.00,
        1.00, 1.00, 0.00, 1.00, 1.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 6.00, '', '', 'QCRequester2', 1, 'QCApprover1',
        NOW(), 'W', '0', NOW(), '0', '0', NOW(),
        '0', 'cs-kkfung', '0', NOW(), 'QCCEO', '0', NOW(), '', '0',
        NOW(), '', NOW(), '0', 'C', '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl (ID, OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position,
                                Department, LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1,
                                Flight1, Reason1, Contact1, HotelCh1, AirFare1, Entertainment1,
                                InlandExp1, RecreatExp1, SelfMealExp1, OtherTrvlExp1, DateFrm2,
                                DateTo2, Dest2, City2, Flight2, Reason2, Contact2, HotelCh2,
                                AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                                OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3,
                                Contact3, HotelCh3, AirFare3, Entertainment3, InlandExp3,
                                RecreatExp3, SelfMealExp3, OtherTrvlExp3, Balance, AddRemark,
                                OthrExpDesc, CoverDuty, NoOfApprover, Approver1, Date1, Status1,
                                Approver2, Date2, Status2, Approver3, Date3, Status3, SalesApprover,
                                Status4, Date4, BUCFO, Status5, Date5, CEO, Status6, Date6,
                                ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                                Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent)
VALUES (121380, 'TE121380', 0, '2019-02-01 15:23:48', 'QCRequester1', 'QCRequester1', '', 'IT',
        'HKD', 'Economy', '2019-02-11', '2019-02-12', 'HKG', '', 0.00, '123', '123', 1.00, 1.00,
        1.00, 1.00, 0.00, 1.00, 1.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 0.00, 6.00, '', '', 'QCRequester1', 1, 'QCApprover1',
        NOW(), 'W', '0', NOW(), '0', '0', NOW(),
        '0', 'frederickc', '0', NOW(), 'QCCEO', '0', NOW(), '', '0',
        NOW(), '', NOW(), '0', 'A', '', 0, 0, 0, 0, 1);
INSERT INTO tblOvTrvl (ID, OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position,
                                Department, LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1,
                                Flight1, Reason1, Contact1, HotelCh1, AirFare1, Entertainment1,
                                InlandExp1, RecreatExp1, SelfMealExp1, OtherTrvlExp1, DateFrm2,
                                DateTo2, Dest2, City2, Flight2, Reason2, Contact2, HotelCh2,
                                AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                                OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3,
                                Contact3, HotelCh3, AirFare3, Entertainment3, InlandExp3,
                                RecreatExp3, SelfMealExp3, OtherTrvlExp3, Balance, AddRemark,
                                OthrExpDesc, CoverDuty, NoOfApprover, Approver1, Date1, Status1,
                                Approver2, Date2, Status2, Approver3, Date3, Status3, SalesApprover,
                                Status4, Date4, BUCFO, Status5, Date5, CEO, Status6, Date6,
                                ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                                Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent,
                                HotelStar1, HotelStar2, HotelStar3, GroupApproval)
VALUES (121513, 'TE121513', 121490, '2019-10-29 14:42:51', 'QCRequester1', 'QCRequester1', '', 'IT',
        'HKD', 'Economy', '2019-10-01', '2019-10-31', 'CHN', 'Shanghai', 10.00, '123', '1', 1.00,
        1.00, 1.00, 1.00, 0.00, 1.00, 1.00, '2019-11-01', '2019-11-08', 'HKG', 'Hong Kong', 10.00,
        '54', '234234', 2.00, 2.00, 2.00, 2.00, 0.00, 2.00, 2.00, '2019-12-26', '2019-12-31', 'CAF',
        'Rwanda', 77.00, '44', '32434', 3.00, 3.00, 3.00, 3.00, 0.00, 3.00, 3.00, 36.00,
        '', '',
        'bennycheng', 1, 'QCApprover1', NOW(), 'W', '', NOW(), '0',
        '', NOW(), '0', 'QCApprover1', '0', NOW(), 'marc', '0',
        NOW(), '', '0', NOW(), '', NOW(), '0', 'W',
        '', 0, 0, 0, 0, 1, 3.0, 2.5, 2.0, NULL);

INSERT INTO tblOvTrvl(ID, OTRefNo, MasterOT, ReqDate, CreatedBy, Requester, Position, Department,
                      LocalCcy, Class, DateFrm1, DateTo1, Dest1, City1, Flight1, Reason1, Contact1,
                      HotelCh1, AirFare1, Entertainment1, InlandExp1, RecreatExp1, SelfMealExp1,
                      OtherTrvlExp1, DateFrm2, DateTo2, Dest2, City2, Flight2, Reason2, Contact2,
                      HotelCh2, AirFare2, Entertainment2, InlandExp2, RecreatExp2, SelfMealExp2,
                      OtherTrvlExp2, DateFrm3, DateTo3, Dest3, City3, Flight3, Reason3, Contact3,
                      HotelCh3, AirFare3, Entertainment3, InlandExp3, RecreatExp3, SelfMealExp3,
                      OtherTrvlExp3, Balance, AddRemark, OthrExpDesc, CoverDuty, NoOfApprover,
                      Approver1, Date1, Status1, Approver2, Date2, Status2, Approver3, Date3,
                      Status3, SalesApprover, Status4, Date4, BUCFO, Status5, Date5, CEO, Status6,
                      Date6, ProcessedBy, ProcessDate, ProcessStatus, FormStatus, HoldReason,
                      Appr_1st_Esc, Appr_n_Esc, Proc_1st_Esc, Proc_n_Esc, JoinEvent, GroupApproval)
VALUES (11, 'TE000011', 0, '2018-08-25 15:46:41', 'QCRequester1', 'QCRequester1', '01S', 'IT', 'HKD',
        'Economy',
        '2018-10-26', '2018-10-29', 'CAF', 'Rwanda', 10.00, 'test', '345345', 1.00, 1.00, 1.00,
        1.00, 0.00, 1.00, 1.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, NOW(), NOW(), '', '', 0.00, '', '', 0.00, 0.00, 0.00,
        0.00, 0.00, 0.00, 0.00, 6.00, '                ', '', '', 1,
        'QCApprover1', NOW(), 'W', 'QCApprover2', NOW(), 'W', '',
        NOW(), '0', 'frederickc', '0', NOW(), 'marc', '0',
        NOW(), '', '0', NOW(), '', NOW(), '0', 'W',
        '', 0, 0, 0, 0, 1, 1);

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
    `Original_file` varchar(200) DEFAULT NULL,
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
    `lastmoddate` timestamp   NOT NULL DEFAULT CURRENT_TIMESTAMP,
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

INSERT INTO tblReportingLevel (LoginName, Supervisor, Department, DeptDetails,
                                        StaffRegionID, PrimarySolutionOwner, BidManager,
                                        LastUpdatedBy, LastModifiedOn)
VALUES ('QCApprover1', 'QCCEO', 'IT', '', 'HTM', '', 'QCCEO', 'QCCEO', '2015-09-14 16:00:15');
INSERT INTO tblReportingLevel (LoginName, Supervisor, Department, DeptDetails,
                                        StaffRegionID, PrimarySolutionOwner, BidManager,
                                        LastUpdatedBy, LastModifiedOn)
VALUES ('QCRequester1', 'QCCEO', 'IT', '', 'ACT', '', 'QCCEO', 'QCCEO', '2015-09-14 16:00:15');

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
    KEY `tblScheduler_Date` (`Date`, `LoginName`),
    KEY `tblScheduler_Start` (`StartHr`, `EndHr`)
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
    PRIMARY KEY (`ID`)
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
    `LastUpdatedBy`  varchar(12) NOT NULL DEFAULT '',
    `LastModifiedOn` datetime                                            NOT NULL DEFAULT '0000-00-00 00:00:00',
    `Pool`           smallint(6)                                         NOT NULL DEFAULT '0',
    `SignedCo`       int(2)                                              NOT NULL DEFAULT '0',
    `Pool_RFQB`      int(11)                                             NOT NULL DEFAULT '0',
    `CostType`       varchar(200)                                        NOT NULL,
    `Filter1`        varchar(255)                                        NOT NULL,
    `Role`           varchar(200)                                        NOT NULL,
    `AutoIncID`      int(11)                                             NOT NULL AUTO_INCREMENT,
    PRIMARY KEY (`AutoIncID`),
    KEY `tblStaffGps_LoginName` (`LoginName`),
    KEY `tblStaffGps_GroupID` (`GroupID`)
);


INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('kli', 'AAA', 0, 0, 0, '', '', NOW(), 0, 0, 0, '', '', '', 101);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('QCRequester1', 'ECR', 0, 0, 0, 'IT', 'SYS', '2015-10-23 20:57:43', 0, 0, 0, '', '', '',
        5774);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('klaw', 'OT', 0, 0, 0, '', 'tracylee', '2010-04-29 17:50:57', 0, 0, 0, '', '', '', 103);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('QCRequester1', 'UCC', 0, 0, 0, 'ALL', 'SYSTEM', '2018-02-05 10:58:42', 0, 0, 0, '', '', '',
        7502);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('marc', 'IPD', 0, 0, 0, '', '', NOW(), 0, 0, 0, '', '', '', 105);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('brehart', 'RSH', 0, 0, 0, '', '', NOW(), 0, 0, 0, '', '', '', 106);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('QCRequester1', 'UCS', 0, 0, 0, 'ALL', 'SYSTEM', '2018-02-05 10:58:42', 0, 0, 0, '', '', '',
        8740);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('atan', 'CR', 0, 5000, 0, '', 'tracylee', '2008-01-29 10:32:38', 0, 0, 0, '', '', '', 108);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('marc', 'CEO', 999999999, 999999999, 0, '', '', NOW(), 0, 0, 0, '', '', '',
        248);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('rsingh', 'FTR', 0, 0, 0, '', 'tracylee', '2007-08-30 15:48:21', 0, 0, 0, '', '', '', 110);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('QCApprover1', 'OT', 0, 0, 0, 'IT', 'SYS', '2015-10-23 20:57:43', 0, 0, 0, '', '', '',
        5780);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('ronnie', 'RSH', 0, 0, 0, '', 'tracylee', '2011-04-07 07:39:17', 0, 0, 0, '', '', '', 4701);
INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('frederickc', 'RSH', 0, 0, 0, '', 'tracylee', '2011-04-07 07:39:17', 0, 0, 0, '', '', '',
        4702);

INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role)
VALUES ('QCRequester2', 'ECR', 0, 0, 0, '', '', NOW(), 0, 0, 0, '', '', '');
--
-- Table structure for table `tblStaffInfo`
--

INSERT INTO tblStaffGps (LoginName, GroupID, BudgetFrm, BudgetTo, Default_Appr, Region,
                                  LastUpdatedBy, LastModifiedOn, Pool, SignedCo, Pool_RFQB,
                                  CostType, Filter1, Role, AutoIncID)
VALUES ('QCProcessor1', 'TEGA', 0, 0, 0, '', '', NOW(), 0, 0, 0, '', '', '', 201);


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
    `LoginName`            varchar(12) NOT NULL DEFAULT '',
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
    `AccountOwner` varchar(12) DEFAULT NULL,
    PRIMARY KEY (`LoginName`),
    KEY `tblStaffInfo_Type` (`Type`)
);


INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('WH', 'Law', 'Ken', 'ken chinese1', '', '01S', '2013-12-02', null, '', '', NOW(), '',
        '', '', '', '', '', '', '+852 3419 3333', 'Sailor', 'Moon', '', NOW(), '', '',
        '',
        '', '', '', NOW(), '', '', '', '', '', '', NOW(), '', '', '', '',
        '', '',
        NOW(), '', '', '', '', '', '', '', '', '', '',
        '',
        '', '', '', null, null, null, null, null, '', 16.0, 11.5, 0.0, 0.0, '', null, null,
        null,
        '', 'HKG', '+852 3419 1111', null, 'IT', 'klaw', '', '', '', '', '', '',
        'df6f58808ebfd3e609c234cf2283a989', '', 'klaw@pccwglobal.com', '', null, null, null, null,
        'CA', '', null, '2099-12-31 00:00:00', 0, '2013-12-02', 0, 0, 1, 1573507746, 'Staff',
        'EDIT', 0, '', '', 'C47E', '051', 1, 9, 'HKD', '+852 2214 4444', '+852 3419 2222',
        '20181114', null, '0', null, null, 'klaw', '2019-11-12 05:29:06', null, null, 1);

INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('QCApprover1', 'Lee', '', null, null, '000', '2007-03-23', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, 14.0, 18.0, 2.0, 0.0, null, null, null, null,
        null, 'HKG', '123-87654321', null, 'IT', 'QCApprover1', '', '', '', '', '', '',
        'UNASSIGNED', null, 'itfyu@pccwglobal.com', '', null, null, null, null, 'CA', '', null,
        '2099-12-31 00:00:00', 0, NOW(), 0, 0, 2, 1573115228, 'Staff', 'NONE', 1, 'GS', '',
        'C47E', '010', 1, 0, 'HKD', '', '', null, null, '0', null, null, 'QCApprover1',
        '2019-11-07 16:33:05', null, null, null);

INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('QCApprover2', 'Lee', '', null, null, '000', '2007-03-23', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, 14.0, 18.0, 2.0, 0.0, null, null, null, null,
        null, 'HKG', '123-87654321', null, 'IT', 'QCApprover2', '', '', '', '', '', '',
        'UNASSIGNED', null, 'itfyu@pccwglobal.com', '', null, null, null, null, 'CA', '', null,
        '2099-12-31 00:00:00', 0, NOW(), 0, 0, 2, 1573115228, 'Staff', 'NONE', 1, 'GS', '',
        'C47E', '010', 1, 0, 'HKD', '', '', null, null, '0', null, null, 'QCApprover2',
        '2019-11-07 16:33:05', null, null, null);

INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('QCRequester1', 'Lee', '', null, null, null, '2010-01-01', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, 25.0, 18.0, 2.0, 0.0, null, null, null, null,
        null, 'HKG', '123-87654321', null, 'IT', 'QCRequester1', '', '', '', '', '', '',
        'UNASSIGNED', null, 'itfyu@pccwglobal.com', '', null, null, null, null, 'CA', '', null,
        '2099-12-31 00:00:00', 0, NOW(), 0, 0, 1, 1573090006, 'Staff', 'NONE', 1, 'GS', '',
        'C47E', '063', 1, 9114, 'USD', '', '', '20190314', null, '0', null, null, 'QCRequester1',
        '2019-11-07 09:26:46', null, null, null);

INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('QCRequester2', 'Lee', '', null, null, null, '2010-01-01', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, 25.0, 18.0, 2.0, 0.0, null, null, null, null,
        null, 'HKG', '123-87654321', null, 'IT', 'QCRequester2', '', '', '', '', '', '',
        'UNASSIGNED', null, 'itfyu@pccwglobal.com', '', null, null, null, null, 'CA', '', null,
        '2099-12-31 00:00:00', 0, NOW(), 0, 0, 1, 1573090006, 'Staff', 'NONE', 1, 'GS', '',
        'C47E', '063', 1, 9114, 'USD', '', '', '20190314', null, '0', null, null, 'QCRequester1',
        '2019-11-07 09:26:46', null, null, null);

INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('Ronnie', 'Klingner', '', '', null, '', NOW(), null, null, null, null, null, null,
        null, null, null, null, '', '', null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, 24.0, 24.0, 22.0, 0.0, null, null, null, null, null, 'USA',
        '123-87654321', null, 'PDT', 'ronnie', '', '', '', '', '', '', 'UNASSIGNED',
        'tpanganiban@pccwglobal.com', 'null@pccwglobal.com', '', null, null, null, null, 'CA',
        'USV', null, '2099-12-31 00:00:00', 0, NOW(), 1, 0, 1, 1539155811, 'Staff', 'NONE',
        0, '', '', 'C40H', '012', 1, null, null, '', '', null, null, '0', null, null, 'SYSTEM',
        '2018-10-03 17:51:56', null, null, null);
INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('Frederick', 'Chui', 'Frederick', '', null, 'MGT', '2005-10-06', null, null, null, null,
        null, null, null, null, null, null, '12345678', '87654321', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, 24.0, 24.0, 0.5, 0.0, null,
        null, null, null, null, 'CHN', '+852 2888 6220', null, 'SAS', 'frederickc', '', '',
        '', '',
        '', '', 'UNASSIGNED', '', 'null@pccwglobal.com', '', null, null, null, null, 'BTN',
        'WEU',
        null, '2099-12-31 00:00:00', 0, '2010-06-17', 0, 2, 1, 1532492047, 'Staff', 'NONE', 1, '',
        '', 'CS69', '029', 1, 9, 'AUD', '', '', '123456789', null, '0', null, null, null, null,
        null, null, null);
INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('C. Marc', 'Halbfinger', '', '', null, '', NOW(), null, null, null, null, null, null,
        null, null, null, null, '', '', null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, 28.0, 40.0, 12.0, 0.0, null, null, null, null, null, 'ISR',
        '123-87654321', null, 'CEO', 'marc', '', '', '', '', '', '', 'UNASSIGNED',
        'klaw@pccwglobal.com', 'nnllai@pccwglobal.com', '', null, null, null, null, 'CA', 'OCEN',
        null, '2099-12-31 00:00:00', 0, NOW(), 0, 0, 2, 1569756179, 'Staff', 'NONE', 0, '',
        '', 'CR80', '030', 1, 9, 'AED', '', '', '12345678', null, '0', null, null, 'marc',
        '2019-09-29 20:10:39', null, null, null);

INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('QCApprover5', 'Lee', '', null, null, '000', '2007-03-23', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, 14.0, 18.0, 2.0, 0.0, null, null, null, null,
        null, 'HKG', '123-87654321', null, 'IT', 'QCApprover5', '', '', '', '', '', '',
        'UNASSIGNED', null, 'itfyu@pccwglobal.com', '', null, null, null, null, 'CA', '', null,
        '2099-12-31 00:00:00', 0, NOW(), 0, 0, 2, 1573115228, 'Staff', 'NONE', 1, 'GS', '',
        'C47E', '010', 1, 0, 'HKD', '', '', null, null, '0', null, null, 'QCApprover5',
        '2019-11-07 16:33:05', null, null, null);

INSERT INTO tblStaffInfo (StaffNameFirst, StaffNameLast, StaffNickname, StaffNameChinese,
                                   ManNo, Title, DateJoined, DateQuit, MaritalStatus, PlaceBorn,
                                   DateBorn, Sex, HkidNumber, PassportNumber, Nationality,
                                   HomeAddress, OverseaAddress, PhoneHome, PhoneMobile,
                                   SpouseNameFirst, SpouseNameLast, SpouseHkidNumber,
                                   SpouseDateBorn, SpouseNationality, SpousePhoneNumber,
                                   Child1NameFirst, Child1NameLast, Child1HkidNumber,
                                   Child1PassportNumber, Child1DateBorn, Child1Sex,
                                   Child1Nationality, Child2NameFirst, Child2NameLast,
                                   Child2HkidNumber, Child2PassportNumber, Child2DateBorn,
                                   Child2Sex, Child2Nationality, Child3NameFirst, Child3NameLast,
                                   Child3HkidNumber, Child3PassportNumber, Child3DateBorn,
                                   Child3Sex, Child3Nationality, EmgNameFirst, EmgNameLast,
                                   EmgNameChinese, EmgRelationship, EmgPhoneHome, EmgPhoneMobile,
                                   BankName, BankBranch, AccountName, AccountType, AccountNumber,
                                   AccountCurrency, BasicSalary, HousingAllowance, YearEndBonus,
                                   AnnualTotal, SalaryCurrency, Grade, LeaveEntitled, LeaveBalance,
                                   LastYrBalance, floaterleave, MedicalClass, GratuityBonus,
                                   ProvidentFund, DateJoinedFund, SpousePassportNumber,
                                   OfficeLocation, WorkPhone, AnnualTotalUS, Department, LoginName,
                                   Password, PasswordHistory1, PasswordHistory2, PasswordHistory3,
                                   PasswordHistory4, PasswordHistory5, Password2, Email_bak, Email,
                                   Original_Email, StaffACCode, StaffCode, CostCentre, PaymentAC,
                                   Type, SubRegionID, LegalEntityID, LastPwdChange, AdminChangePWD,
                                   LastEmailAlert, Disabled, LoginFail, LoginSuccess, PrintTime,
                                   IsStaff, Remedy_Flag, IsTSS, TSS_Team, AreaOfRes, CCC, Company,
                                   ldap, VendorID, PayCurr, Fax, IpPhone, StaffNo, Position,
                                   NonRegular, CreateUser, CreateDate, LastUpdUser, LastUpdDate,
                                   ReqQueueMDM, QueueMDMErr, UserType)
VALUES ('QCProcessor1', 'QCProcessor1', 'QCProcessor1', 'QCProcessor1 chinese1', '', '01S', '2013-12-02', null, '', '', NOW(), '',
        '', '', '', '', '', '', '+852 3419 3333', 'Sailor', 'Moon', '', NOW(), '', '',
        '',
        '', '', '', NOW(), '', '', '', '', '', '', NOW(), '', '', '', '',
        '', '',
        NOW(), '', '', '', '', '', '', '', '', '', '',
        '',
        '', '', '', null, null, null, null, null, '', 16.0, 11.5, 0.0, 0.0, '', null, null,
        null,
        '', 'HKG', '+852 3419 1111', null, 'IT', 'QCProcessor1', '', '', '', '', '', '',
        'df6f58808ebfd3e609c234cf2283a989', '', 'x-qc-klau@pccwglobal.com', '', null, null, null, null,
        'CA', '', null, '2099-12-31 00:00:00', 0, '2013-12-02', 0, 0, 1, 1573507746, 'Staff',
        'EDIT', 0, '', '', 'C47E', '051', 1, 9, 'HKD', '+852 2214 4444', '+852 3419 2222',
        '20181114', null, '0', null, null, 'QCProcessor1', '2019-11-12 05:29:06', null, null, 1);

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

INSERT INTO tblStaffRegion (ID, RegionName, RegionParent, Active, Type, Sequence,
                                     RegionMain, RegionLegal)
VALUES ('ACT', 'Alliance Team', '', 1, 'ACT', 110, 'Alliance Team', 'ACT');
INSERT INTO tblStaffRegion (ID, RegionName, RegionParent, Active, Type, Sequence,
                                     RegionMain, RegionLegal)
VALUES ('CAP', 'Asia and CIS', '', 1, 'CA', 30, 'Asia and CIS', 'PAK');
INSERT INTO tblStaffRegion (ID, RegionName, RegionParent, Active, Type, Sequence,
                                     RegionMain, RegionLegal)
VALUES ('EMW', 'Europe', '', 1, 'EUR', 40, 'Europe', 'EMW');
INSERT INTO tblStaffRegion (ID, RegionName, RegionParent, Active, Type, Sequence,
                                     RegionMain, RegionLegal)
VALUES ('GDS', 'HKT-Global Development Services', '', 1, 'GDS', 50,
        'HKT-Global Development Services', 'GDS');
INSERT INTO tblStaffRegion (ID, RegionName, RegionParent, Active, Type, Sequence,
                                     RegionMain, RegionLegal)
VALUES ('SAO', 'SSAO', '', 1, 'SAO', 70, 'SSAO', 'SAO');
INSERT INTO tblStaffRegion (ID, RegionName, RegionParent, Active, Type, Sequence,
                                     RegionMain, RegionLegal)
VALUES ('USA', 'Americas', '', 1, 'BTNA', 10, 'Americas', 'USA');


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

INSERT INTO tblTitle (ID, TitleName)
VALUES ('01S', 'Commercial Sales III');
INSERT INTO tblTitle (ID, TitleName)
VALUES ('01T', 'abc');
INSERT INTO tblTitle (ID, TitleName)
VALUES ('01U', 'programmer');
INSERT INTO tblTitle (ID, TitleName)
VALUES ('01V', 'Programmer 1219');
INSERT INTO tblTitle (ID, TitleName)
VALUES ('01W', 'system 1219');
INSERT INTO tblTitle (ID, TitleName)
VALUES ('01X', 'ISD Developer');
INSERT INTO tblTitle (ID, TitleName)
VALUES ('01Y', 'Developer');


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
    `LastUpdatedBy`  varchar(12) NOT NULL DEFAULT '',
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
    `LastUpdatedBy`  varchar(12) NOT NULL DEFAULT '',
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

--
-- Table structure for table `tblTEJoinEvent`
--
create table tblTEJoinEvent
(
    ID             int(10) auto_increment
        primary key,
    TEID           int(10)                                 not null,
    TravelPlan     int(10)                                 not null,
    EventID        int(10)                                 null,
    EventName      varchar(255)                            not null,
    JoinReasonCode varchar(10)                             null,
    JoinReasonText text                                    null,
    CreateBy       varchar(40)                             not null,
    CreateDate     timestamp default CURRENT_TIMESTAMP     not null,
    UpdateBy       varchar(40)                             not null,
    UpdateDate     timestamp default '0000-00-00 00:00:00' not null
);

INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (5, 108951, 1, null, '123', 'ATT', '', 'klaw', '2018-05-18 15:51:50', 'klaw',
        '2018-05-18 15:51:50');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (6, 108952, 1, null, '123', 'ATT', '', 'klaw', '2018-05-18 16:18:00', 'klaw',
        '2018-05-18 16:18:00');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (9, 108953, 1, null, '123', 'OTH', '123', 'klaw', '2018-05-18 16:41:39', 'klaw',
        '2018-05-18 16:41:39');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (10, 108953, 2, null, '123', 'ATT', '', 'klaw', '2018-05-18 16:41:39', 'klaw',
        '2018-05-18 16:41:39');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (13, 108955, 1, null, 'testing 2', 'OTH', 'testing 2 reason', 'klaw', '2018-05-21 11:30:12',
        'klaw', '2018-05-21 11:30:12');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (14, 108956, 1, null, '123', 'ATT', '', 'klaw', '2018-05-24 14:39:33', 'klaw',
        '2018-05-24 14:39:33');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (15, 108957, 1, null, '123', 'ATT', '', 'klaw', '2018-05-24 14:55:52', 'klaw',
        '2018-05-24 14:55:52');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (18, 108958, 1, null, 'Event 1', 'OTH', 'Testing', 'klaw', '2018-05-24 15:29:46', 'klaw',
        '2018-05-24 15:29:46');
INSERT INTO tblTEJoinEvent (ID, TEID, TravelPlan, EventID, EventName, JoinReasonCode,
                                     JoinReasonText, CreateBy, CreateDate, UpdateBy, UpdateDate)
VALUES (21, 108960, 1, null, 'Event 1', 'OTH', 'Testing', 'klaw', '2018-05-24 15:50:08', 'klaw',
        '2018-05-24 15:50:08');

--
-- Table structure for table `tblSalesRegion`
--

create table tblSalesRegion
(
    ID          varchar(4)   default '' not null
        primary key,
    Description varchar(200) default '' not null,
    OrderID     int(2)       default 0  not null,
    ServiceID   int(1)       default 0  not null
);


INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('ACT', 'Alliance Team', 12, 0);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('BTN', 'MEA', 3, 1);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('BTNA', 'Americas', 1, 1);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('CA', 'Asia and CIS', 2, 0);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('CRYP', 'Crypetia Services', 10, 1);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('CST', 'Parent', 6, 0);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('EUR', 'Europe', 4, 1);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('GDS', 'HKT-Global Development Services', 9, 1);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('PRS', 'Partner Solutions', 11, 0);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('SAM', 'SAM', 10, 0);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('SAO', 'SSAO', 7, 0);
INSERT INTO tblSalesRegion (ID, Description, OrderID, ServiceID)
VALUES ('VCE', 'Voice', 8, 1);

INSERT INTO `tblExchange` (`CurrencyFrom`, `CurrencyTo`, `Period`, `Rate`, `LastUpdatedBy`, `LastModifiedOn`)
VALUES ('HKD', 'USD', '2016-10-31 13:39:48', 0.12820000, 'fmylee', '2016-10-31 13:39:48');

INSERT INTO `tblVendor` (`ID`, `ACCode`, `EpicorCode`, `AccrualCode`, `CoName`, `Co_Address1`, `Co_Address2`,
`Co_Address3`, `Co_CityID`, `Co_CountryID`, `Address`, `Tel`, `Fax`, `Attn`, `Email`, `Type`, `LastUpdatedBy`,
`LastModifiedOn`, `vendor_status`, `vendor_type`, `GroupID`, `CarrierManager`, `Verifier`, `CR_filtered`,
`PaymentGroup`, `GroupPayer`, `VIMID`)
VALUES (9114, '', 'EM0488', '', '', 'address1', '', '', 957, 'HKG', 'address1\r\nHONG KONG\r\nHong Kong', '', '', '',
'klaw@pccwglobal.com', '', 'cho', '2014-07-23 10:25:47', 'A', 'STAFF', 1, NULL,
'yvonnek ', 0, 0, NULL, '');

CREATE TABLE IF NOT EXISTS `tblTEJustification` (
`ID` int(10) NOT NULL AUTO_INCREMENT,
`TEID` int(10) NOT NULL,
`Type` varchar(10) NOT NULL,
`Justification` text,
`CreateBy` varchar(40) NOT NULL,
`CreateDate` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
`UpdateBy` varchar(40) NOT NULL,
`UpdateDate` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
PRIMARY KEY (`ID`),
KEY idx_TEID (TEID)
);

insert into tblGroups (ID, GroupsDescription, GroupsDescriptionDetail)
values ('TEGA', 'Travel and Entertainment Group Approver', 'Travel and Entertainment Group Approver');

insert into tblGenericCode (CodeType, CodeCat, Sequence, CodeValue, Description, ActiveFlag) values ('TEStatus', 'Status', 3, 'G', 'Awaiting Group Approval', 1);
update tblGenericCode set Sequence = 4 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'A';
update tblGenericCode set Sequence = 5 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'D';
update tblGenericCode set Sequence = 6 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'C';
update tblGenericCode set Sequence = 7 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'H';

insert into tblGroups (ID, GroupsDescription, GroupsDescriptionDetail)
values ('TEPR', 'Travel and Entertainment Pre-release User', 'Travel and Entertainment Pre-release User');

insert into tblStaffGps (LoginName, GroupId, LastUpdatedBy, LastModifiedOn)
values
('QCRequester1', 'TEPR', 'SYSTEM', NOW()),
('QCApprover1', 'TEPR', 'SYSTEM', NOW()),
('QCRequester2', 'TEPR', 'SYSTEM', NOW()),
('QCApprover2', 'TEPR', 'SYSTEM', NOW()),
('frederickc', 'TEPR', 'SYSTEM', NOW()),
('marc', 'TEPR', 'SYSTEM', NOW()),
('QCProcessor1', 'TEPR', 'SYSTEM', NOW());

CREATE TABLE `tblTEEventLog` (
  `ID` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `ReferenceID` int(10) unsigned DEFAULT NULL,
  `LogDate` datetime DEFAULT NULL,
  `LogUser` varchar(20) DEFAULT NULL,
  `DocType` varchar(30) DEFAULT NULL,
  `Action` varchar(200) DEFAULT NULL,
  `Description` text,
  `Attachment` varchar(200) DEFAULT NULL,
  `Filter1` varchar(200) DEFAULT NULL,
  `Hidden` tinyint(1) unsigned NOT NULL DEFAULT '0',
  `OriginalFile` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`ID`)
);