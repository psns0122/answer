package com.todolist.global.security;

import com.todolist.auth.dto.UserDto;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
  private final JwtKeys jwtKeys;
  
  public JwtUtil(JwtKeys jwtKeys) {
    this.jwtKeys = jwtKeys;
  }
  
  // Access Token: 30분 (짧은 수명)
  public String generateAccessToken(UserDto user) {
    return Jwts.builder()
        .setSubject(user.getLoginId())
        .claim("name", user.getName())
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
        .signWith(jwtKeys.accessKey(), SignatureAlgorithm.HS256)
        .compact();
  }
  
  // Refresh Token: 12시간 (긴 수명, 쿠키용)
  public String generateRefreshToken(UserDto user) {
    return Jwts.builder()
        .setSubject(user.getLoginId())
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 12))
        .signWith(jwtKeys.refreshKey(), SignatureAlgorithm.HS256)
        .compact();
  }
  
  public Claims validateAccessToken(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(jwtKeys.accessKey())
        .build()
        .parseClaimsJws(token)
        .getBody();
  }
  
  public Claims validateRefreshToken(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(jwtKeys.refreshKey())
        .build()
        .parseClaimsJws(token)
        .getBody();
  }
}