package com.todolist.list.service;

import com.todolist.list.dto.*;

import java.time.LocalDate;
import java.util.List;

public interface ListService {
  List<TodoResponse> getTodos(LocalDate date);
  void addTodo(TodoRequest request);
  void updateTodo(Long id, TodoUpdateRequest request);
  void deleteTodo(Long id);
  void toggleTodo(Long id, boolean isCompleted);
  List<CategoryDto> getCategories();
}