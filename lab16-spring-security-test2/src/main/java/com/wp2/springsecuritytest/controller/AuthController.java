package com.wp2.springsecuritytest.controller;

import java.net.URI;
import java.util.stream.Collectors;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.entity.RefreshToken;
import com.wp2.springsecuritytest.security.JwtTokenProvider;
import com.wp2.springsecuritytest.service.AccountService;
import com.wp2.springsecuritytest.service.RefreshTokenService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
	
	private final AuthenticationManager authManager;
	private final JwtTokenProvider jwtProvider;
	private final AccountService accountService;
	private final RefreshTokenService refreshTokenService;
	
	@GetMapping("/login")
	public String loginView() {
		return "login";
	}
	
	@GetMapping(value = "/login", params = {"failure"})
	public String loginFailure(Model model) {
		model.addAttribute("failureMessage", "로그인에 실패하였습니다!");
		return "login";
	}
	
//	record LoginReq(String username, String password) { }
	
	@PostMapping("/loginProc")
	public ResponseEntity<Void> loginProc(@RequestParam String username, @RequestParam String password) {
		Authentication authentication = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(username, password));
		
		Account account = accountService.findByUserId(username);
		var roles = authentication.getAuthorities().stream().map(a->a.getAuthority()).collect(Collectors.toList());
		String accessToken = jwtProvider.generateAccessToken(account.getUserId(), roles);
		
		var refreshEntity = refreshTokenService.createRefreshToken(account, jwtProvider.getRefreshExpirationMs());
		String refreshToken = refreshEntity.getToken();

		// 쿠키에 Access/Refresh를 넣어줄 수도 있고, Access는 Authorization: Bearer로 전달할 수도 있음.
		ResponseCookie accessCookie = ResponseCookie.from("ACCESS_TOKEN", accessToken)
//					.httpOnly(true).path("/").maxAge(jwtProvider.getAccessExpirationMs()/1000)
					.httpOnly(true).path("/").maxAge(jwtProvider.getAccessExpirationMs()/100)
					.build();
		ResponseCookie refreshCookie = ResponseCookie.from("REFRESH_TOKEN", refreshToken)
					.httpOnly(true).path("/auth/refresh").maxAge(jwtProvider.getRefreshExpirationMs()/1000)
					.build();
		
		HttpHeaders headers = new HttpHeaders();
		headers.setLocation(URI.create("/hello"));
		headers.add(HttpHeaders.SET_COOKIE, accessCookie.toString());
		headers.add(HttpHeaders.SET_COOKIE, refreshCookie.toString());
				
		return new ResponseEntity<>(headers, HttpStatus.FOUND);
	}
	
	@PostMapping("/refresh")
	public ResponseEntity<Void> refresh(
			@RequestHeader("Referer") String referer,
			@CookieValue(value = "REFRESH_TOKEN", required = false) String refreshToken) {
		if (refreshToken != null && !refreshTokenService.validateRefreshToken(refreshToken)) 
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		
		RefreshToken rt = refreshTokenService.findByTokenWithAccount(refreshToken);
		
		Account account = rt.getAccount();
		var roles = account.getRoles().stream().map(r->r.name()).collect(Collectors.toList());
		String newAccessToken = jwtProvider.generateAccessToken(account.getUserId(), roles);
		
		refreshTokenService.revokeRefreshToken(rt);
		var refreshEntity = refreshTokenService.createRefreshToken(account, jwtProvider.getRefreshExpirationMs());
		String newRefreshToken = refreshEntity.getToken();

		// 쿠키에 Access/Refresh를 넣어줄 수도 있고, Access는 Authorization: Bearer로 전달할 수도 있음.
		ResponseCookie accessCookie = ResponseCookie.from("ACCESS_TOKEN", newAccessToken)
//					.httpOnly(true).path("/").maxAge(jwtProvider.getAccessExpirationMs()/1000)
					.httpOnly(true).path("/").maxAge(jwtProvider.getAccessExpirationMs()/100)
					.build();
		ResponseCookie refreshCookie = ResponseCookie.from("REFRESH_TOKEN", newRefreshToken)
					.httpOnly(true).path("/auth/refresh").maxAge(jwtProvider.getRefreshExpirationMs()/1000)
					.build();
		
		HttpHeaders headers = new HttpHeaders();
		headers.setLocation(URI.create(referer));
		headers.add(HttpHeaders.SET_COOKIE, accessCookie.toString());
		headers.add(HttpHeaders.SET_COOKIE, refreshCookie.toString());
				
		return new ResponseEntity<>(headers, HttpStatus.FOUND);
	}
	
//	@PostMapping("/logout")
//	public ResponseEntity<?> logout(
//			@CookieValue(value = "ACCESS_TOKEN", required = false) String accessToken) {
//		if (accessToken != null) {
//			String userId = jwtProvider.getUsername(accessToken);
//			Account account = accountService.findByUserId(userId);
//			refreshTokenService.revokeAllForAccount(account);
//
//			// blacklist access token in redis for remaining time (예: 만료까지)
//			// 여기선 단순화: 남은 TTL 계산 생략하고 긴 TTL을 설정
//			// blacklistService.blacklistToken(access, 60*60*24);
//		}
//		
//		// Clear cookies
//		ResponseCookie clearAccess = ResponseCookie.from("ACCESS_TOKEN", "").path("/").maxAge(0).httpOnly(true).build();
//		ResponseCookie clearRefresh = ResponseCookie.from("REFRESH_TOKEN", "").path("/auth/refresh").maxAge(0).httpOnly(true).build();
//
//		HttpHeaders headers = new HttpHeaders();
//		headers.setLocation(URI.create("/auth/login"));
//		headers.add(HttpHeaders.SET_COOKIE, clearAccess.toString());
//		headers.add(HttpHeaders.SET_COOKIE, clearRefresh.toString());
//				
//		return new ResponseEntity<>(headers, HttpStatus.FOUND);
//	}	
	
}
