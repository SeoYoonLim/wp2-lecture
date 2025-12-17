package com.wp2.springsecuritytest.service;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.entity.RefreshToken;

public interface RefreshTokenService {

	public RefreshToken createRefreshToken(Account account, long durationMs);

	public boolean validateRefreshToken(String token);	
	
	public void revokeAllForAccount(Account account);

	public void revokeRefreshToken(String token);
	
	public void revokeRefreshToken(RefreshToken refreshToken);
	
	public RefreshToken findByTokenWithAccount(String token);

}
