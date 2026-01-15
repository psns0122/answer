package com.todolist.global.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
  
  private final JwtUtil jwtUtil;
  
  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {
    
    String path = request.getRequestURI();
    // 로그인/회원가입 등 인증이 필요 없는 경로는 통과
    if (path.startsWith("/api/auth/")) {
      chain.doFilter(request, response);
      return;
    }
    
    String header = request.getHeader("Authorization");
    if (header == null || !header.startsWith("Bearer ")) {
      chain.doFilter(request, response);
      return;
    }
    
    String token = header.substring(7);
    try {
      Claims claims = jwtUtil.validateAccessToken(token);
      String loginId = claims.getSubject();
      
      if (loginId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        // 권한은 기본 ROLE_USER 부여 (필요 시 DB 조회 로직 추가 가능)
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
            loginId, null, Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));
        
        SecurityContextHolder.getContext().setAuthentication(auth);
        log.debug("JWT 인증 성공: {}", loginId);
      }
    } catch (ExpiredJwtException e) {
      log.warn("토큰 만료: {}", e.getMessage());
      response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      response.getWriter().write("Token Expired");
      return;
    } catch (Exception e) {
      log.error("JWT 검증 실패: {}", e.getMessage());
      response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      return;
    }
    
    chain.doFilter(request, response);
  }
}