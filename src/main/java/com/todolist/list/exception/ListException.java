package com.todolist.list.exception;

import com.todolist.global.exception.BaseException;
import org.springframework.http.HttpStatus;

public class ListException extends BaseException {
  public ListException(String message, HttpStatus status) {
    super(message, status);
  }
}