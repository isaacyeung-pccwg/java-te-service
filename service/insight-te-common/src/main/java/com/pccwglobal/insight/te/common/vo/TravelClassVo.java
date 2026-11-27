package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@JsonAutoDetect
enum TravelClassVo implements Serializable {
  Economy("Economy"),
  Business("Business"),
  First("First");

  private static final Map<String, TravelClassVo> lookup = new HashMap<>();

  static {
    for (TravelClassVo env : TravelClassVo.values()) {
      lookup.put(env.getValue(), env);
    }
  }

  private String value;

  TravelClassVo(String value) {
    this.value = value;
  }

  public static TravelClassVo get(String value) {
    return lookup.get(value);
  }

  public String getValue() {
    return value;
  }
}
