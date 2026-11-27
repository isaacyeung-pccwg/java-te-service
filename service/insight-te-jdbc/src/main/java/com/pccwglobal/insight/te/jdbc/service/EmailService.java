package com.pccwglobal.insight.te.jdbc.service;

import com.pccwglobal.insight.te.common.email.EmailRequest;
import org.springframework.stereotype.Component;

@Component
public interface EmailService {

  void sendEmail(EmailRequest emailRequest);
}
