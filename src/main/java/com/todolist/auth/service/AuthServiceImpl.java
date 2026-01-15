package com.todolist.auth.service;

import com.todolist.auth.dto.*;
import com.todolist.auth.exception.AuthException;
import com.todolist.auth.mapper.AuthMapper;
import com.todolist.global.security.JwtUtil;
import com.todolist.global.util.mail.MailService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
  
  private final AuthMapper authMapper;
  private final MailService mailService;
  private final PasswordEncoder passwordEncoder;
  private final JwtUtil jwtUtil;
  
  @Override
  public AuthResponse login(LoginRequest request, HttpServletResponse response) {
    UserDto user = authMapper.findByLoginId(request.getLoginId());
    if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
      throw new AuthException("아이디 또는 비밀번호가 올바르지 않습니다.", HttpStatus.UNAUTHORIZED);
    }
    
    String accessToken = jwtUtil.generateAccessToken(user);
    String refreshToken = jwtUtil.generateRefreshToken(user);
    
    // 쿠키에 리프레시 토큰 심기
    Cookie cookie = new Cookie("refreshToken", refreshToken);
    cookie.setHttpOnly(true);
    cookie.setPath("/");
    response.addCookie(cookie);
    
    return new AuthResponse(accessToken, user.getLoginId(), user.getName());
  }
  
  @Override
  public void signup(SignupRequest request) {
    if (authMapper.existsByLoginId(request.getLoginId())) {
      throw new AuthException("이미 존재하는 아이디입니다.", HttpStatus.CONFLICT);
    }
    
    String encoded = passwordEncoder.encode(request.getPassword());
    request.setPasswordHash(encoded);
    
    authMapper.insertUser(request);
  }
  @Override
  public boolean existsByLoginId(String loginId) {
    return authMapper.existsByLoginId(loginId);
  }
  
  @Override
  public void findPassword(String email) {
    UserDto user = authMapper.findByEmail(email);
    if (user == null) {
      throw new AuthException("해당 이메일로 가입된 정보가 없습니다.", HttpStatus.NOT_FOUND);
    }
    
    // 8자리 임시 비밀번호 생성
    String tempPassword = UUID.randomUUID().toString().substring(0, 8);
    authMapper.updatePassword(user.getId(), passwordEncoder.encode(tempPassword));
    
    // 메일 발송 (HTML 템플릿 적용)
    String htmlContent = String.format(
        "<h1>안녕하세요, %s님</h1>" +
            "<p>요청하신 임시 비밀번호를 발급해 드립니다.</p>" +
            "<div style='padding:20px; background:#f5f5f5;'><strong>%s</strong></div>" +
            "<p>로그인 후 반드시 비밀번호를 변경해 주세요.</p>" +
            "<img src='cid:logo'>", // 인라인 이미지 참조
        user.getName(), tempPassword
    );
    
    mailService.sendHtmlWithLogo(email, "[TODO] 임시 비밀번호 발급 안내", htmlContent, null);
  }
  
}