package com.todolist.auth.service;

import com.todolist.auth.dto.AuthResponse;
import com.todolist.auth.dto.LoginRequest;
import com.todolist.auth.dto.SignupRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface AuthService {
  AuthResponse login(LoginRequest request, HttpServletResponse response);
  void signup(SignupRequest request);
  boolean existsByLoginId(String loginId);
  void findPassword(String email);
}