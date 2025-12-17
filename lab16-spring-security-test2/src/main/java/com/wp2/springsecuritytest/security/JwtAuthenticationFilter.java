package com.wp2.springsecuritytest.security;

import java.io.IOException;
import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider tokenProvider;

    @Override
    protected void doFilterInternal(
    		HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String bearer = resolveToken(request);
 
        if (StringUtils.hasText(bearer) && tokenProvider.validateToken(bearer)) {
        	var claims = tokenProvider.parseClaims(bearer).getBody();
        	String username = claims.getSubject();
        	var roles = (Collection<String>) claims.get("roles");
        	var authorities = roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
        	var auth = new UsernamePasswordAuthenticationToken(username, null, authorities);
        	SecurityContextHolder.getContext().setAuthentication(auth);
        }
        
        filterChain.doFilter(request, response);
    }

    private String resolveToken(HttpServletRequest request) {
    	String bearer = request.getHeader("Authorization");
    	if (StringUtils.hasText(bearer) && bearer.startsWith("Bearer ")) {
    		return bearer.substring(7);
    	}
    	
    	// 쿠키 기반 Access token 사용 시 (예: cookie name = ACCESS_TOKEN)
    	var cookies = request.getCookies();
    	if (cookies != null) {
	    	for (var c : cookies) {
		    	if ("ACCESS_TOKEN".equals(c.getName())) return c.getValue();
	    	}
    	}
    	
    	return null;
	}
}
