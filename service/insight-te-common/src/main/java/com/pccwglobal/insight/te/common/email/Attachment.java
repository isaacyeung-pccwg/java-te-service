package com.pccwglobal.insight.te.common.email;

import java.io.File;
import java.io.InputStream;

public class Attachment {

  private String fileName;
  private InputStream input;

  public String getFileName() {
    return fileName;
  }

  public InputStream getInput() {
    return input;
  }

  public Attachment(String fileName, InputStream input) {
    this.fileName = fileName;
    this.input = input;
  }
}
