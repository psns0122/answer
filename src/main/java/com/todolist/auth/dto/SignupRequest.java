package com.todolist.auth.dto;

import lombok.Data;

@Data
public class SignupRequest {
  private Long id;
  private String loginId;
  private String password;
  private String passwordHash; // 서비스 단에서 암호화 후 세팅
  private String email;
  private String name;
}