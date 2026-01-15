package com.todolist.list.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TodoResponse {
  private Long id;
  private String content;
  private boolean completed;
  private LocalDate targetDate;
  private Long categoryId;
  private String categoryName;
}