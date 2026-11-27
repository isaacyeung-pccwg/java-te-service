package com.pccwglobal.insight.te.common.constant;

public class ErrorCode {

  public static final String COMMON_AUTHENTICATION_FAIL_CODE = "E00100000001";
  public static final String COMMON_AUTHENTICATION_FAIL_MSG = "Authentication Failed";
  public static final String COMMON_AUTHORIZATION_FAIL_CODE = "E00100000002";
  public static final String COMMON_AUTHORIZATION_FAIL_MSG = "Authorization Failed";

  public static final String COMMON_FAILED_TO_APPLY_MESSAGE_TEMPLATE = "E00100000003";
  public static final String COMMON_INVALID_DATE_RANGE = "E00100000004";
  public static final String COMMON_FAILED_TO_ADD_ATTACHEMENT_TO_EMAIL = "E00100000005";
  public static final String COMMON_HOLIDAY_ALREADY_EXISTS = "E00100000006";
  public static final String COMMON_INVALID_INPUT_FORMAT = "E00100000007";
  public static final String COMMON_TITLE_NOT_FOUND = "E00100000008";
  public static final String COMMON_DEPARTMENT_NOT_FOUND = "E00100000009";
  public static final String COMMON_UNEXPECTED_ERROR = "E00100000010";
  public static final String COMMON_VALIDATION_ERROR = "E00100000011";
  public static final String COMMON_CURRENT_USER_DO_NOT_HAVE_HR_RIGHT = "E00100000012";
  public static final String COMMON_FAILED_TO_SEND_EMAIL = "E00100000013";
  public static final String COMMON_SECURITY_CONNECTION_FAIL = "E00100000014";
  public static final String COMMON_BAD_REQUEST = "E00100000015";
  public static final String COMMON_LOGIN_USER_NOT_FOUND = "E00100000016";

  // Leave Application Error
  public static final String LA_LEAVE_APP_REF_NO_NOT_FOUND = "E00100100001";
  public static final String LA_OFFICE_WITH_COUNTRY_ID_NOT_FOUND = "E00100100002";
  public static final String LA_LEAVE_APP_INVALID_DATE_RANGE = "E00100100003";
  public static final String LA_CURRENT_USER_NOT_ALLOWED_TO_VIEW_THIS_LEAVE_REQUEST =
      "E00100100004";
  public static final String LA_INVALID_LEAVE_APP_STATUS = "E00100100005";
  public static final String LA_CURRENT_USER_IS_NOT_THE_PROCESSOR_OF_THIS_LEAVE_APP =
      "E00100100006";
  public static final String LA_PROCESSOR_LOGIN_CANNOT_BE_NULL = "E00100100007";
  public static final String LA_LEAVE_REQUEST_DATE_REANGE_OVERLAP = "E00100100008";
  public static final String LA_REQUIRED_AT_LEAST_1_APPROVER = "E00100100009";
  public static final String LA_NUMBER_OF_DAYS_CANNOT_BE_ZERO = "E00100100010";
  public static final String LA_LEAVE_APPROVER_DUPLICATE = "E00100100011";
  public static final String LA_CURRENT_USER_NOT_ALLOWED_TO_SUBMIT_THIS_LEAVE_REQUEST =
      "E00100100012";
  public static final String LA_CURRENT_USER_NOT_ALLOWED_TO_UPDATE_THIS_LEAVE_REQUEST =
      "E00100100013";

  // If add a new error code, please updte {eOffice-svn}/Ref and Doc/EA/SOA Error Message.xlsx
  public static final String TE_INVALID_DATE_RANGE = "E00100200001";
  public static final String TE_ERROR_TE_REQUEST_NOT_FOUND = "E00100200002";
  public static final String TE_CURRENT_USER_NOT_ALLOWED_TO_SUBMIT_THIS_TE_REQUEST = "E00100200003";
  public static final String TE_CURRENT_USER_NOT_ALLOWED_TO_UPDATE_THIS_TE_REQUEST = "E00100200004";
  public static final String TE_CANNOT_SUBMIT_SAVED_STATUS_TE = "E00100200005";
  public static final String TE_REQUIRED_AT_LEAST_1_APPROVER = "E00100200006";
}
