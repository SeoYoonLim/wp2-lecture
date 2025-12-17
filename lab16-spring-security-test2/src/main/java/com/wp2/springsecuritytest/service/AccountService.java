package com.wp2.springsecuritytest.service;

import com.wp2.springsecuritytest.entity.Account;

public interface AccountService {
	
	public Account findByUserId(String userId);

}
