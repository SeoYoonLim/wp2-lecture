package com.wp2.springsecuritytest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.wp2.springsecuritytest.constant.AccountRole;
import com.wp2.springsecuritytest.entity.Account;
import com.wp2.springsecuritytest.repository.AccountRepository;

@SpringBootApplication
public class Lab11SpringSecurityTest2Application {
	
	@Autowired
	private AccountRepository accountRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(Lab11SpringSecurityTest2Application.class, args);
	}
	
	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> initializeAccounts();
	}
	
	private void initializeAccounts() {
		accountRepository.save(Account.builder()
				.userId("admin")
				.password(passwordEncoder.encode("1234"))
				.username("Adminstrator")
				.email("admin@a.com")
				.role(AccountRole.ADMIN)
				.build());
		accountRepository.save(Account.builder()
				.userId("hong")
				.password(passwordEncoder.encode("1234"))
				.username("Hong Gil Dong")
				.email("hong@a.com")
				.role(AccountRole.USER)
				.build());
		
		accountRepository.flush();
	}

}
