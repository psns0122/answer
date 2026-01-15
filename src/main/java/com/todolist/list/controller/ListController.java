package com.todolist.list.controller;

import com.todolist.list.dto.*;
import com.todolist.list.service.ListService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/list")
@RequiredArgsConstructor
public class ListController {
  
  private final ListService listService;
  
  @GetMapping("/todos")
  public ResponseEntity<List<TodoResponse>> getTodos(@RequestParam(required = false) LocalDate date) {
    return ResponseEntity.ok(listService.getTodos(date));
  }
  
  @PostMapping("/todos")
  public ResponseEntity<Void> addTodo(@RequestBody TodoRequest request) {
    listService.addTodo(request);
    return ResponseEntity.ok().build();
  }
  
  @PatchMapping("/todos/{id}")
  public ResponseEntity<Void> updateTodo(@PathVariable Long id, @RequestBody TodoUpdateRequest request) {
    listService.updateTodo(id, request);
    return ResponseEntity.ok().build();
  }
  
  @DeleteMapping("/todos/{id}")
  public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
    listService.deleteTodo(id);
    return ResponseEntity.ok().build();
  }
  
  @PatchMapping("/todos/{id}/status")
  public ResponseEntity<Void> toggleTodo(@PathVariable Long id, @RequestBody ToggleRequest req) {
    listService.toggleTodo(id, req.isCompleted());
    return ResponseEntity.ok().build();
  }
  
  @GetMapping("/categories")
  public ResponseEntity<List<CategoryDto>> getCategories() {
    return ResponseEntity.ok(listService.getCategories());
  }
}