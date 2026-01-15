package com.todolist.global.exception;

import com.todolist.global.exception.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
  
  // 모든 비즈니스 예외(Auth, List 등)를 한 번에 처리
  @ExceptionHandler(BaseException.class)
  public ResponseEntity<Map<String, String>> handleBusinessException(BaseException e) {
    log.error("Business Exception: {} | Status: {}", e.getMessage(), e.getStatus());
    return ResponseEntity.status(e.getStatus())
        .body(Map.of("message", e.getMessage()));
  }
  
  // 그 외 예상치 못한 모든 예외 처리
  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, String>> handleAll(Exception e) {
    log.error("Unexpected Internal Error: ", e);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(Map.of("message", "서버 내부 오류가 발생했습니다. 관리자에게 문의하세요."));
  }
}