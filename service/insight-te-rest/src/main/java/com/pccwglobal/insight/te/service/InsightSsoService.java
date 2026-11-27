package com.pccwglobal.insight.te.service;

import com.pccwglobal.insight.te.common.vo.RoleVo;
import java.util.List;

public interface InsightSsoService {

  List<RoleVo> getRolesOfLogin(String login);
}
