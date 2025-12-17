package com.wp2.springsecuritytest.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.entity.RefreshToken;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

	@Query("SELECT r FROM RefreshToken r LEFT JOIN FETCH r.account a WHERE r.token = :token")
	Optional<RefreshToken> findByTokenWithAccount(@Param("token") String token);
	
	Optional<RefreshToken> findByToken(String token);

	void deleteByAccount(Account account);
	
}
