-- Create new statuses codes specifically for TE
INSERT INTO tblGenericCode (CodeType, CodeCat, FilterCode, Sequence, CodeValue, Description,
                            ActiveFlag, CodeSubcat)
VALUES ('TEStatus', 'Status', null, 1, 'S', 'Saved', 1, null);
INSERT INTO tblGenericCode (CodeType, CodeCat, FilterCode, Sequence, CodeValue, Description,
                            ActiveFlag, CodeSubcat)
VALUES ('TEStatus', 'Status', null, 2, 'W', 'Awaiting Approval', 1, null);
INSERT INTO tblGenericCode (CodeType, CodeCat, FilterCode, Sequence, CodeValue, Description,
                            ActiveFlag, CodeSubcat)
VALUES ('TEStatus', 'Status', null, 3, 'A', 'Approved', 1, null);
INSERT INTO tblGenericCode (CodeType, CodeCat, FilterCode, Sequence, CodeValue, Description,
                            ActiveFlag, CodeSubcat)
VALUES ('TEStatus', 'Status', null, 4, 'D', 'Denied', 1, null);
INSERT INTO tblGenericCode (CodeType, CodeCat, FilterCode, Sequence, CodeValue, Description,
                            ActiveFlag, CodeSubcat)
VALUES ('TEStatus', 'Status', null, 5, 'C', 'Cancelled', 1, null);
INSERT INTO tblGenericCode (CodeType, CodeCat, FilterCode, Sequence, CodeValue, Description,
                            ActiveFlag, CodeSubcat)
VALUES ('TEStatus', 'Status', null, 6, 'H', 'On Hold', 1, null);

-- Create a new group for view only access to any TE
INSERT INTO tblGroups (ID, GroupsDescription, Label, budget_significance,
                       region_significance, `read_write`, GroupsDescriptionDetail)
VALUES ('TEVO', 'Travel and Entertainment View Only', 0, 0, 0, 0, 'View any T&E Request');

-- Create new web service uris
insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/teRequests', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_1 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/config', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_2 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/actionItems', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_3 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/myRequests', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_4 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/incomingRequests', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_5 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/allRequests', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_6 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/report', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_7 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/salesApprovers', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_8 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/currentUser', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_9 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/staffInfo', 1, now(), 'sys', now(), 'sys', 1, 1);
SET @web_service_id_10 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('POST', '/Insight-2.0-teapi/approveRequest', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_11 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/approvers', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_12 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('POST', '/Insight-2.0-teapi/cache', 1, '2019-10-28 12:41:23', 'sys', '2019-10-28 12:41:33',
        'sys', 1, 1);
SET @web_service_id_13 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('POST', '/Insight-2.0-teapi/denyRequest', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_14 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('POST', '/Insight-2.0-teapi/cancelRequest', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_15 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('POST', '/Insight-2.0-teapi/declineRequest', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_16 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('POST', '/Insight-2.0-teapi/holdRequest', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_17 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('GET', '/Insight-2.0-teapi/relatedTE', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_18 = LAST_INSERT_ID();

insert into tblWebService (METHOD, URI, ISACTIVE, CREATED_DT, CREATED_BY, UPDATED_DT, UPDATED_BY,
                           ALLOW_WILDCARD, REQUIRE_AUTH)
values ('POST', '/Insight-2.0-teapi/submitTE', 1, '2019-10-28 12:41:23', 'sys',
        '2019-10-28 12:41:33', 'sys', 1, 1);
SET @web_service_id_19 = LAST_INSERT_ID();


-- Link new web services with common roles
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_1, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_1, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_2, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_2, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_3, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_3, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_4, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_4, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_5, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_5, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_6, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_6, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_7, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_7, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_8, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_8, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_9, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_9, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_10, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_10, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_11, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_11, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_12, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_12, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_13, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_13, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_14, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_14, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_15, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_15, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_16, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_16, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_17, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_17, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_18, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_18, 2, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_19, 1, now(), 'SYS', null, null, 1);
insert into tblRoleWebRscRel (WEB_RESOURCE_ID, ROLE_ID, CREATED_DT, CREATED_BY, UPDATED_DT,
                              UPDATED_BY, STATE)
values (@web_service_id_19, 2, now(), 'SYS', null, null, 1);

-- Create the new menu
insert into MENU_NODE (PARENT_ID, NAME, DESCRIPTION, PRECEDENCE, URL, FUNCTION_LIST,
                       ACTIVE, PHP_URL, COLOR_ID, SYSTEM_ID, CREATED_DT, CREATED_BY)
values (184, 'Travel and Entertainment (view only)', 'TRAVEL AND ENTERTAINMENT (VIEW ONLY)', 3,
        '/Insight-2.0-te-ui/', 'ELECTRONIC FORM-TRAVEL AND ENTERTAINMENT (VIEW ONLY)', 1, null,
        null, 'INS', now(), 'SYSTEM');

INSERT INTO `FUNCTION` (`FUNCTION_CD`, `NAME`, `STATE`, `CREATED_DT`, `CREATED_BY`, `UPDATED_DT`,
                        `UPDATED_BY`)
VALUES ('ELECTRONIC FORM-TRAVEL AND ENTERTAINMENT (VIEW ONLY)', 'TRAVEL AND ENTERTAINMENT',
        'Active', now(), 'SYSTEM', now(), 'SYSTEM');
SET @function_id = LAST_INSERT_ID();

INSERT INTO `ROLE_FUNCTION_REL` (`FUNCTION_ID`, `ROLE_ID`, `CREATED_DT`, `CREATED_BY`, `UPDATED_DT`,
                                 `UPDATED_BY`, `STATE`)
VALUES (@function_id, 262, now(), 'SYSTEM', now(), 'SYSTEM', 'Active');

 