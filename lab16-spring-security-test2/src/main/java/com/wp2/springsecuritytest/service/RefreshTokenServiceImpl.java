package com.wp2.springsecuritytest.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.entity.RefreshToken;
import com.wp2.springsecuritytest.repository.RefreshTokenRepository;
import com.wp2.springsecuritytest.security.JwtTokenProvider;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

	private final RefreshTokenRepository repo;
	private final JwtTokenProvider jwtProvider;
	
	@Override
	public RefreshToken createRefreshToken(Account account, long durationMs) {
		RefreshToken refreshToken =  RefreshToken.builder()
				.token(jwtProvider.generateRefreshToken())
				.account(account)
				.expiryDate(Instant.now().plusMillis(durationMs))
				.revoked(false)
				.build();
		return repo.save(refreshToken);
	}

	@Override
	public boolean validateRefreshToken(String token) {
		return repo.findByToken(token)
				.filter(r -> !r.isRevoked())
				.filter(r -> r.getExpiryDate().isAfter(Instant.now()))
				.isPresent();
	}

	@Override
	@Transactional
	public void revokeRefreshToken(String token) {
		repo.findByToken(token).ifPresent(r -> { r.setRevoked(true); repo.save(r);});
	}

	@Override
	public void revokeRefreshToken(RefreshToken refreshToken) {
		if (refreshToken != null) {
			refreshToken.setRevoked(true);
			repo.save(refreshToken);
		}		
	}
	
	@Override
	@Transactional
	public void revokeAllForAccount(Account account) {
		repo.deleteByAccount(account);
	}

	@Override
	public RefreshToken findByTokenWithAccount(String token) {
		return repo.findByTokenWithAccount(token).orElse(null);
	}

}
