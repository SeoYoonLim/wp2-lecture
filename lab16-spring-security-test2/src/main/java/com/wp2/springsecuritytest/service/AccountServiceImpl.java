package com.wp2.springsecuritytest.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.repository.AccountRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
	
	private final AccountRepository accountRepository;

	@Override
	public Account findByUserId(String userId) {
		return accountRepository.findByUserId(userId).orElse(null);
	}

}
