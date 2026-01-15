package com.todolist.auth.mapper;

import com.todolist.auth.dto.UserDto;
import com.todolist.auth.dto.SignupRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AuthMapper {
  UserDto findByLoginId(@Param("loginId") String loginId);
  boolean existsByLoginId(@Param("loginId") String loginId);
  UserDto findByEmail(@Param("email") String email);
  void updatePassword(@Param("id") Long id, @Param("passwordHash") String passwordHash);
  void insertUser(SignupRequest request);
}