package com.todolist.global.security;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtKeys {
  private final SecretKey accessKey;
  private final SecretKey refreshKey;
  
  public JwtKeys(
      @Value("${jwt.access.secret}") String accessSecretB64,
      @Value("${jwt.refresh.secret}") String refreshSecretB64) {
    // Base64로 인코딩된 문자열을 decode하여 HMAC-SHA 키로 변환
    this.accessKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(accessSecretB64));
    this.refreshKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(refreshSecretB64));
  }
  
  public SecretKey accessKey() { return accessKey; }
  public SecretKey refreshKey() { return refreshKey; }
}