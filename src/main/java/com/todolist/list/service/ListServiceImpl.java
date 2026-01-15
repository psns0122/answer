package com.todolist.list.service;

import com.todolist.auth.dto.UserDto;
import com.todolist.auth.mapper.AuthMapper;
import com.todolist.list.dto.*;
import com.todolist.list.exception.ListException;
import com.todolist.list.mapper.ListMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ListServiceImpl implements ListService {
  
  private final ListMapper listMapper;
  private final AuthMapper authMapper;
  
  private Long getCurrentUserId() {
    String loginId = SecurityContextHolder.getContext().getAuthentication().getName();
    UserDto user = authMapper.findByLoginId(loginId);
    if (user == null) throw new ListException("인증된 사용자 정보를 찾을 수 없습니다.", HttpStatus.UNAUTHORIZED);
    return user.getId();
  }
  
  @Override
  public List<TodoResponse> getTodos(LocalDate date) {
  
  }
  
  @Override
  public void addTodo(TodoRequest request) {
  
  }
  
  @Override
  public void updateTodo(Long id, TodoUpdateRequest request) {
  
  }
  
  @Override
  public void deleteTodo(Long id) {
  
  }
  
  @Override
  public void toggleTodo(Long id, boolean completed) {
    // TODO: 아래 코드를 참고하여 나머지 등록, 수정, 삭제 코드에도 예외처리 (exception) 을 적용하세요.
    if (updated == 0) throw new ListException("권한이 없거나 존재하지 않는 할 일입니다.", HttpStatus.FORBIDDEN);
  }
  
  @Override
  public List<CategoryDto> getCategories() {
    return listMapper.findCategories();
  }
}