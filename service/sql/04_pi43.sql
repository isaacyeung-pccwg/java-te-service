insert into tblGroups (ID, GroupsDescription, GroupsDescriptionDetail)
values ('TEGA', 'Travel and Entertainment Group Approver', 'Travel and Entertainment Group Approver');

-- insert into tblStaffGps (LoginName, GroupID, LastUpdatedBy, LastModifiedOn) values ('QCApprover1', 'TEGA', NOW(), 'SYSTEM');

insert into tblGenericCode (CodeType, CodeCat, Sequence, CodeValue, Description, ActiveFlag) values ('TEStatus', 'Status', 3, 'G', 'Awaiting Group Approval', 1);
update tblGenericCode set Sequence = 4 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'A';
update tblGenericCode set Sequence = 5 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'D';
update tblGenericCode set Sequence = 6 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'C';
update tblGenericCode set Sequence = 7 where CodeType = 'TEStatus' and CodeCat = 'Status' and CodeValue = 'H';

ALTER TABLE `tblOvTrvl`
    ADD COLUMN GroupAppr varchar(20) NULL,
    ADD COLUMN GroupApprStatus char(1) NULL,
    ADD COLUMN GroupApprDate datetime NULL;