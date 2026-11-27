package com.pccwglobal.insight.te.common.utils;

import static com.pccwglobal.insight.te.common.constant.Constant.DEFAULT_DATE_STR;
import static com.pccwglobal.insight.te.common.constant.Constant.DEFAULT_DATE_TIME_STR;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;

public class Utils {

  public static <T extends Comparable<T>> T least(T a, T b) {
    return a == null ? b : (b == null ? a : (a.compareTo(b) < 0 ? a : b));
  }
  
  public static String formatStartDate(String str) {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    if (!StringUtils.isEmpty(str)) {
      try {
        Date startDate = sdf.parse(str);
        return DateFormatUtils.format(startDate, "dd-MMM-yyyy");
      } catch (ParseException e) {
      }
    }
    return "";
  }

  public static String min(String... args) {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    List<String> list = new ArrayList<String>(Arrays.asList(args));
    list.removeIf(Objects::isNull);
    list.removeIf(String::isEmpty);
    list.removeIf(
        str ->
            str.isEmpty()
                || str.equalsIgnoreCase(DEFAULT_DATE_STR)
                || str.equalsIgnoreCase(DEFAULT_DATE_TIME_STR));

    list.sort(
        Comparator.comparing(
            str -> {
              try {
                return sdf.parse(str);
              } catch (ParseException e) {
                e.printStackTrace();
              }
              return null;
            }));
    if (list.size() == 0) {
      return null;
    }
    return list.get(0);
  }

  public static Date min(Date... args) {
    List<Date> list = new ArrayList<Date>(Arrays.asList(args));
    list.removeIf(Objects::isNull);

    return list.size() == 0
        ? null
        : list.stream().distinct().min(Comparator.comparing(Date::getTime)).get();
  }

  public static String formatDate(Date date, String pattern) {
    return DateFormatUtils.format(date, pattern);
  }

  public static String formatStringDate(String date, String pattern)
      throws ParseException {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    return DateFormatUtils.format(sdf.parse(date), pattern);
  }

  public static String formatActionDate(String date, String pattern)
      throws ParseException {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    return DateFormatUtils.format(sdf.parse(date), pattern);
  }

  public static String getDocTypeDesc(String docType) {
    switch (docType) {
      case "ATTACHMENT":
        return "Attachment";
      case "HOLD_REASON":
        return "Hold Reason";
      case "COMMENTS":
        return "Comments";
      case "ACTION":
        return "Action";
      case "STATUS":
        return "Status Change";
      default:
        return "Other";
    }
  }

  public static String filterNonLatinChars(String input) {
    String regex = "[^\\p{L}\\p{N}\\p{P}\\p{Z}]";
    Pattern pattern = Pattern.compile(
        regex,
        Pattern.UNICODE_CHARACTER_CLASS);
    Matcher matcher = pattern.matcher(input);
    return matcher.replaceAll("");
  }

  public static String byteArrayToString(byte[] input) {
    if (input != null) {
      return new String(input);
    }
    return "";
  }
}
