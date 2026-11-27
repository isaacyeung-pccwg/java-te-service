DELETE FROM tblGenericCode WHERE CodeType = 'TE' AND CodeCat IN ('GrpApprEmail', 'GrpApprCC', 'GrpApprFrom');

INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprEmail', 'klaw', '1', 'Christina', 'Insight');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprEmail', 'x-qc-klau@pccwglobal.com', '1', 'Christina', 'Email');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprEmail', 'pshrestha@pccwglobal.com', '1', 'Christina', 'Email');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprEmail', 'itfyu.test', '1', 'Christina', 'Insight');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprEmail', 'twytong', '1', 'Christina', 'Insight');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprEmail', 'pscwong', '1', 'Christina', 'Insight');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprCC', 'angelal', '1', NULL, 'Insight');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprCC', 'te_verification@pccwglobal.com', '1', NULL, 'Email');
INSERT INTO tblGenericCode (CodeType, CodeCat, CodeValue, ActiveFlag, Description, FilterCode) VALUES ('TE', 'GrpApprFrom', 'marc', '1', 'Marc Halbfinger', 'Insight');

