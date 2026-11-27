package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.exception.AppException;
import com.pccwglobal.insight.te.common.exception.NotFoundException;
import com.pccwglobal.insight.te.common.exception.UnauthorizedException;
import com.pccwglobal.insight.te.common.vo.ApiError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice(basePackages = {"com.pccwglobal.insight.te.controller"})
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  @Override
  protected ResponseEntity<Object> handleTypeMismatch(
      TypeMismatchException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
    log.error("TypeMismatchException", ex);
    ApiError error = new ApiError();
    error.setStatus(HttpStatus.BAD_REQUEST.value());
    error.setMessage(ex.getMessage());
    error.setError(HttpStatus.BAD_REQUEST.getReasonPhrase());
    if (ex.getPropertyName() != null) {
      error.getErrors().put(ex.getPropertyName(), ex.getMessage());
    }
    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(
      MethodArgumentNotValidException ex,
      HttpHeaders headers,
      HttpStatus status,
      WebRequest request) {
    log.error("MethodArgumentNotValidException", ex);
    ApiError error = new ApiError();
    error.setStatus(HttpStatus.BAD_REQUEST.value());
    error.setMessage("request parameter type mismatch");
    error.setError(HttpStatus.BAD_REQUEST.getReasonPhrase());
    ex.getParameter();
    if (ex.getParameter().getParameterName() != null) {
      error.getErrors().put(ex.getParameter().getParameterName(), ex.getMessage());
    }
    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({Exception.class})
  public ResponseEntity<ApiError> handleAll(final Exception ex, final WebRequest request) {
    log.error("unexpected exception", ex);
    final ApiError error = new ApiError();
    error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
    error.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
    error.setMessage("Server error. Please contact administrators.");
    HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
    if (ex instanceof NotFoundException) {
      status = HttpStatus.NOT_FOUND;
    } else if (ex instanceof UnauthorizedException) {
      status = HttpStatus.UNAUTHORIZED;
    } else if (ex instanceof AppException) {
      status = HttpStatus.BAD_REQUEST;
      error.setMessage(ex.getMessage());
    }
    log.debug("returning error {} and status code {}", error, status);
    return new ResponseEntity<ApiError>(error, new HttpHeaders(), status);
  }
}
