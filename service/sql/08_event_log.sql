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
  `OriginalFile` varchar(200) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`ID`),
  KEY `tblTEEventLog_IDX1` (`DocType`),
  KEY `tblTEEventLog_IDX2` (`ReferenceID`),
  KEY `tblTEEventLog_IDX3` (`DocType`,`ReferenceID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY, ALLOW_WILDCARD, REQUIRE_AUTH)
VALUES
('POST', '/Insight-2.0-teapi/eventLog', 1, NOW(), 'SYSTEM', NOW(), 'SYSTEM', 1, 1),
('GET', '/Insight-2.0-teapi/eventLog/attachment', 1, NOW(), 'SYSTEM', NOW(), 'SYSTEM', 1, 1);


INSERT INTO tblRoleWebRscRel VALUES
((SELECT ID FROM tblWebService WHERE METHOD = 'POST' AND URI = '/Insight-2.0-teapi/eventLog'), 1, NOW(), 'SYSTEM', NOW(), 'SYSTEM', 1),
((SELECT ID FROM tblWebService WHERE METHOD = 'POST' AND URI = '/Insight-2.0-teapi/eventLog'), 2, NOW(), 'SYSTEM', NOW(), 'SYSTEM', 1),
((SELECT ID FROM tblWebService WHERE METHOD = 'GET' AND URI = '/Insight-2.0-teapi/eventLog/attachment'), 1, NOW(), 'SYSTEM', NOW(), 'SYSTEM', 1),
((SELECT ID FROM tblWebService WHERE METHOD = 'GET' AND URI = '/Insight-2.0-teapi/eventLog/attachment'), 2, NOW(), 'SYSTEM', NOW(), 'SYSTEM', 1);
