package com.pccwglobal.insight.te.common.vo;

import org.springframework.core.io.Resource;

public class AttachmentVo {
  String originalFileName;
  Resource resource;

  public String getOriginalFileName() {
    return originalFileName;
  }

  public void setOriginalFileName(String originalFileName) {
    this.originalFileName = originalFileName;
  }

  public Resource getResource() {
    return resource;
  }

  public void setResource(Resource resource) {
    this.resource = resource;
  }
}
