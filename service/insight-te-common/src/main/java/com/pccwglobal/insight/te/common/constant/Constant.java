package com.pccwglobal.insight.te.common.constant;

public class Constant {

  public static final String JSON_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
  public static final String JSON_DATE_FORMAT = "yyyy-MM-dd";
  public static final String SQL_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
  public static final String DEFAULT_DATE_STR = "0000-00-00";
  public static final String DEFAULT_DATE_TIME_STR = "0000-00-00 00:00:00";
  public static final String SQL_EMPTY_APPROVER = "0";

  public static final String TE_REQUEST_REF_NO_PREFIX = "TE";

  public static final Integer SQL_LIMIT_MAX = 100;
  public static final Integer SQL_LIMIT_DEFAULT = 25;

  public static final String STATUS_APPROVED = "A";
  public static final String STATUS_CANCELLED = "C";
  public static final String STATUS_DENIED = "D";
  public static final String STATUS_ON_HOLD = "H";
  public static final String STATUS_SAVED = "S";
  public static final String STATUS_AWAITING_APPROVAL = "W";
  public static final String STATUS_DEFAULT = "0";
  public static final String STATUS_AWAITING_GROUP_APPROVAL = "G";

  public static final String USER_GROUP_ID_FIN = "FIN"; // finance team
  public static final String USER_GROUP_ID_SMT = "SMT"; // senior management team
  public static final String USER_GROUP_ID_OT = "OT"; // approver
  public static final String USER_GROUP_ID_RSH = "RSH"; // sales head
  public static final String USER_GROUP_ID_CEO = "CEO"; // ceo group id
  public static final String USER_GROUP_ID_TEVO = "TEVO"; // view only to any TE
  public static final String USER_GROUP_ID_TEGA = "TEGA"; // group approver
  public static final String USER_GROUP_ID_TEPR = "TEPR"; // pre-release user

  public static final String GENERIC_CODE_TYPE_TE_STATUS = "TEStatus";
  public static final String GENERIC_CODE_CAT_TE_STATUS = "Status";

  public static final String GENERIC_CODE_TYPE_TE_JOIN_EVENT_REASON = "TE";
  public static final String GENERIC_CODE_CAT_TE_JOIN_EVENT_REASON = "JEREASON";

  public static final String EVENT_ENROLMENT_STATUS_APPROVED = "APPROVED";

  public static final String TE_ACTION_SAVE = "save";
  public static final String TE_ACTION_CREATE = "create";
  public static final String TE_ACTION_UPDATE = "update";
  public static final String TE_ACTION_CANCEL = "cancel";
  public static final String TE_ACTION_SUBMIT = "submit";
  public static final String TE_ACTION_APPROVE = "approve";
  public static final String TE_ACTION_HOLD = "hold";
  public static final String TE_ACTION_DENY = "deny";
  public static final String TE_ACTION_PRINT = "print";
  public static final String TE_ACTION_EXIT = "exit";

  public static final String JUST_TYPE_TRAVEL_FARE = "TF";
  public static final String JUST_TYPE_HOTEL = "H";
  public static final String JUST_TYPE_ADD_TRPT = "AT";

  public static final String CODE_TYPE_TE = "TE";
  public static final String CODE_CAT_GROUP_EMAIL = "GrpApprEmail";
  public static final String ACTION_TIME_DATE_PATTERN = "yyyy-MM-dd HH:mm:ss";
}
