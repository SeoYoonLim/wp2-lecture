package com.wp2.springsecuritytest.security;

import java.security.Key;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;

@Component
@Getter
public class JwtTokenProvider {
	
	private final Key key;
	private final long accessExpirationMs;
	private final long refreshExpirationMs;

	public JwtTokenProvider(
		@Value("${jwt.secret}") String secret,
		@Value("${jwt.access-expiration-ms}") long accessExpirationMs,
		@Value("${jwt.refresh-expiration-ms}") long refreshExpirationMs) {
		this.key = Keys.hmacShaKeyFor(secret.getBytes());
		this.accessExpirationMs = accessExpirationMs;
		this.refreshExpirationMs = refreshExpirationMs;
	}

    /** Access Token 생성 */
    public String generateAccessToken(String username, Collection<String> roles) {
    	Date now = new Date();
    	Date exp = new Date(now.getTime() + accessExpirationMs);
    	return Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(now)
                .expiration(exp)
                .signWith(key)
                .compact();
    }

    /** Refresh Token 생성 */
//    public String generateRefreshToken(String username) {
//    	Date now = new Date();
//    	Date exp = new Date(now.getTime() + refreshExpirationMs);
//        return Jwts.builder()
//                .subject(username)
//                .issuedAt(now)
//                .expiration(exp)
//                .signWith(key)
//                .compact();
//    }
    
    // Refresh token은 DB에 저장하므로 opaque UUID 사용하거나 JWT로 만들어도 됨. 예: UUID
    public String generateRefreshToken() {
    	return UUID.randomUUID().toString();
    }
    
    /** JWT 검증 */
    public Jws<Claims> parseClaims(String token) {
    	return Jwts.parser().setSigningKey(key).build().parseClaimsJws(token);
	}
    
    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    /** 토큰에서 username */
    public String getUsername(String token) {
        return Jwts.parser().setSigningKey(key).build()
        		.parseClaimsJws(token).getBody().getSubject();
    }

    /** 토큰에서 roles 추출 */
    public List<String> getRoles(String token) {
        Claims claims = Jwts.parser().setSigningKey(key).build()
        		.parseClaimsJws(token).getBody();

        return claims.get("roles", List.class);
    }
}
