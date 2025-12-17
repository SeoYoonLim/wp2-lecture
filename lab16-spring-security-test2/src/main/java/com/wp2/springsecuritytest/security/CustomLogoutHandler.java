package com.wp2.springsecuritytest.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.service.AccountService;
import com.wp2.springsecuritytest.service.RefreshTokenService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CustomLogoutHandler {
	
	private final AccountService accountService;
	private final RefreshTokenService refreshTokenService;

	public void clearToken(String userId) {
		Account account = accountService.findByUserId(userId);
		refreshTokenService.revokeAllForAccount(account);		
	}
}
