package com.wp2.springsecuritytest.security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.wp2.springsecuritytest.constant.AccountRole;
import com.wp2.springsecuritytest.entity.Account;

public class CustomUserDetails implements UserDetails {
	
	private final Account account;

    public CustomUserDetails(Account account) {
		this.account = account;
	}

	@Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authList = new ArrayList<>();

        for (AccountRole role : account.getRoles()) {
            authList.add(new SimpleGrantedAuthority(role.toString()));
        }
        return authList;
    }

    @Override public String getPassword() { return account.getPassword(); }
    @Override public String getUsername() { return account.getUserId(); }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
    
}
