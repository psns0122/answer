package com.todolist.auth.controller;

import com.todolist.auth.dto.*;
import com.todolist.auth.service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
  
  private final AuthService authService;
  
  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request, HttpServletResponse response) {
    return ResponseEntity.ok(authService.login(request, response));
  }
  
  @PostMapping("/signup")
  public ResponseEntity<Void> signup(@RequestBody SignupRequest request) {
    authService.signup(request);
    return ResponseEntity.ok().build();
  }
  
  // 아이디 중복 확인: true면 중복, false면 사용 가능
  @GetMapping("/check-id")
  public ResponseEntity<Boolean> checkId(@RequestParam String loginId) {
    return ResponseEntity.ok(authService.existsByLoginId(loginId));
  }
  
  // 비밀번호 찾기 (이메일 발송)
  @PostMapping("/password/find")
  public ResponseEntity<Void> findPassword(@RequestBody Map<String, String> body) {
    String email = body.get("email");
    authService.findPassword(email);
    return ResponseEntity.ok().build();
  }
}