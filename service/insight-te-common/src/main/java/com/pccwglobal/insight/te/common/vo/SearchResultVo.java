package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@JsonAutoDetect
public class SearchResultVo implements Serializable {

  public static final long serialVersionUID = 1L;

  private List<SearchResultRecordVo> data = new ArrayList<>();

  private long totalCount;

  private int page;

  public List<SearchResultRecordVo> getData() {
    return data;
  }

  public void setData(List<SearchResultRecordVo> data) {
    this.data = data;
  }

  public long getTotalCount() {
    return totalCount;
  }

  public void setTotalCount(long totalCount) {
    this.totalCount = totalCount;
  }

  public int getPage() {
    return page;
  }

  public void setPage(int page) {
    this.page = page;
  }
}
