package com.clinic.service;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Service
public class TokenService {
 @Value("${app.jwt.secret}") private String secret;
 @Value("${app.jwt.expiration-ms}") private long expirationMs;
 private SecretKey signingKey(){return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
 public String generateToken(String email){
  Date now=new Date();
  return Jwts.builder().subject(email).issuedAt(now).expiration(new Date(now.getTime()+expirationMs)).signWith(signingKey()).compact();
 }
 public SecretKey getSigningKey(){return signingKey();}
 public String getEmail(String token){return Jwts.parser().verifyWith(signingKey()).build().parseSignedClaims(token).getPayload().getSubject();}
}
