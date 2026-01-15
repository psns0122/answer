package com.todolist.auth.dto;

import lombok.Data;

@Data
public class UserDto {
  private Long id;
  private String loginId;
  private String password;
  private String passwordHash;
  private String email;
  private String name;
  private String role = "USER";
}