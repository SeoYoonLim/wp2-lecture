package com.wp2.springsecuritytest.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.repository.AccountRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomUserDetailsService implements UserDetailsService {

	private final AccountRepository accountRepository;

	@Override
	public UserDetails loadUserByUsername(String userid) throws UsernameNotFoundException {
		Account account = accountRepository.findByUserId(userid)
				.orElseThrow(() -> new UsernameNotFoundException(userid));

		log.info("==============================================");
		log.info("사용자 입력 아이디: " + userid);
		log.info("데이터베이스 정보: " + account.toString());
		log.info("==============================================");
		
		return new CustomUserDetails(account);
	}

}
