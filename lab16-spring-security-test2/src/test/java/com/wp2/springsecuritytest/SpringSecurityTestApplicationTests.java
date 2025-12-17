package com.wp2.springsecuritytest;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.wp2.springsecuritytest.constant.AccountRole;
import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.repository.AccountRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Transactional
class SpringSecurityTestApplicationTests {

	@Autowired
	private AccountRepository accountRepository;
	
	@BeforeEach
	public void setup() {
		Account admin = Account.builder()
				.userId("admin")
				.password("12345")
				.username("adminstrator")
				.email("admin@a.com")
				.roles(List.of(AccountRole.ADMIN))
				.build();
		
		accountRepository.save(admin);					
	}
	
	@Test
	void contextLoads() {
	}

}
