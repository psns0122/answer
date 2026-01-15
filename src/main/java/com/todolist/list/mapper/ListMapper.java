package com.todolist.list.mapper;

import com.todolist.list.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ListMapper {
  List<TodoResponse> findAllTodos(@Param("userId") Long userId, @Param("date") LocalDate date);
  void insertTodo(TodoRequest todoRequest);
  int updateTodo(@Param("id") Long id, @Param("userId") Long userId, @Param("req") TodoUpdateRequest req);
  int deleteTodo(@Param("id") Long id, @Param("userId") Long userId);
  int updateTodoStatus(@Param("id") Long id, @Param("userId") Long userId, @Param("completed") boolean completed);
  List<CategoryDto> findCategories();
}