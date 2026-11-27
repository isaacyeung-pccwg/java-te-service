package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import java.util.ArrayList;
import java.util.List;

@JsonAutoDetect
public class CurrentUserVo extends StaffInfoVo {

  private List<RoleVo> roles = new ArrayList<>();
  private List<GroupVo> groups = new ArrayList<>();

  public List<RoleVo> getRoles() {
    return roles;
  }

  public void setRoles(List<RoleVo> roles) {
    this.roles = roles;
  }

  public List<GroupVo> getGroups() {
    return groups;
  }

  public void setGroups(List<GroupVo> groups) {
    this.groups = groups;
  }
}
