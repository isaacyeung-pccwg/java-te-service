package com.pccwglobal.insight.te.jdbc.service;

import com.pccwglobal.insight.te.common.vo.ApproverVo;
import com.pccwglobal.insight.te.common.vo.CurrentUserVo;
import com.pccwglobal.insight.te.common.vo.GenericCodeVo;
import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import java.util.List;

public interface NotificationService {

  void notifyApprover(
      CurrentUserVo currentUser,
      TravelAndEntertainmentVo te,
      ApproverVo approver,
      GenericCodeVo newStatus);

  void notifyApprovers(
      CurrentUserVo currentUser,
      TravelAndEntertainmentVo te,
      List<ApproverVo> approvers,
      GenericCodeVo newStatus);

  void notifyRequesterForStatusChange(
      CurrentUserVo currentUser, CurrentUserVo requesterVo, TravelAndEntertainmentVo te, String action);

  void notifyGroupApproval(CurrentUserVo currentUser, TravelAndEntertainmentVo te);

  void notifyRequesterForGroupApprovalStatusChange(
      CurrentUserVo currentUser, CurrentUserVo requesterVo, TravelAndEntertainmentVo te, String action);
}
