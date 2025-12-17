package com.wp2.springsecuritytest.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wp2.springsecuritytest.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
	
	public Optional<Account> findByUserId(String userId);

}
