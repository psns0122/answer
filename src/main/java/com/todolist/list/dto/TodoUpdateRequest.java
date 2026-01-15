package com.todolist.list.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TodoUpdateRequest {
  private Long categoryId;
  private String content;
  private LocalDate targetDate;
}