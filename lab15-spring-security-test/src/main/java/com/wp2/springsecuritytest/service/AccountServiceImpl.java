package com.wp2.springsecuritytest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.repository.AccountRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class AccountServiceImpl implements AccountService, UserDetailsService {
	
	@Autowired
	private AccountRepository accountRepository;

	@Override
	public UserDetails loadUserByUsername(String userid) throws UsernameNotFoundException {
		Account account = accountRepository.findByUserId(userid);
		
		if (account == null) {
			throw new UsernameNotFoundException(userid);
		}
		
        log.info("==============================================");
        log.info("사용자 입력 아이디: " + userid);
        log.info("데이터베이스 정보: " + account.toString());
        log.info("==============================================");
		
		return User.builder()
				.username(account.getUserId())
				.password(account.getPassword())
				.roles(account.getRole().toString())
				.build();
	}

}
