package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.exception.AppException;
import com.pccwglobal.insight.te.common.exception.NotFoundException;
import com.pccwglobal.insight.te.common.vo.AttachmentVo;
import com.pccwglobal.insight.te.common.vo.EventLogVo;
import com.pccwglobal.insight.te.jdbc.service.TravelAndEntertainmentService;
import java.io.IOException;
import java.io.InputStream;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class EventLogController {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private TravelAndEntertainmentService service;

  @Autowired
  public EventLogController(TravelAndEntertainmentService service) {
    this.service = service;
  }

  @PostMapping(value = "/eventLog")
  public ResponseEntity<EventLogVo> createEventLog(
      @RequestParam(value = "teId") Integer teId,
      @Valid EventLogVo eventLog,
      @RequestParam(value = "file", required = false) MultipartFile file,
      HttpServletRequest request) throws AppException {
    String currentUsername = request.getHeader("username");

    if ((eventLog == null || StringUtils.isBlank(eventLog.getDescription())) && (file == null || file.isEmpty())) {
      log.error("missing comments and attachment, eventLog = [{}], file = [{}]", eventLog, file);
      throw new AppException("missing comments and attachment");
    }
    if (file != null && !file.isEmpty()) {
      try (InputStream inputStream = file.getInputStream()) {
        String attachmentPath = service.saveAttachment(file.getOriginalFilename(), inputStream);
        EventLogVo eventLogVo =
            service.createAttachmentEventLog(currentUsername, teId, eventLog.getDescription(), attachmentPath, file.getOriginalFilename());
        return new ResponseEntity<>(eventLogVo, HttpStatus.OK);
      } catch (IOException e) {
        log.error("failed to save attachment", e);
        throw new AppException("failed to create event log");
      }
    } else {
      EventLogVo eventLogVo =
          service.createEventLog(currentUsername, teId, eventLog.getDescription());
      return new ResponseEntity<>(eventLogVo, HttpStatus.OK);
    }
  }

  @GetMapping("/eventLog/attachment/{id}")
  public ResponseEntity<Resource> getAttachment(
      @PathVariable Integer id,
      HttpServletRequest request) throws NotFoundException {

    AttachmentVo attachmentVo = service.getAttachment(id);
    Resource fileResource = attachmentVo.getResource();

    // Try to determine file's content type
    String contentType = request.getServletContext().getMimeType(attachmentVo.getOriginalFileName());
    if (contentType == null) {
      contentType = "application/octet-stream";
    }

    return ResponseEntity.ok()
        .contentType(MediaType.parseMediaType(contentType))
        .header(
            HttpHeaders.CONTENT_DISPOSITION,
            "attachment; filename=\"" + attachmentVo.getOriginalFileName() + "\"")
        .body(fileResource);
  }
}
