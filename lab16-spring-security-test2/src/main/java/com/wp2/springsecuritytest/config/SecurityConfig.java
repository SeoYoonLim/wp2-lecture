package com.wp2.springsecuritytest.config;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.wp2.springsecuritytest.security.CustomLogoutHandler;
import com.wp2.springsecuritytest.security.CustomUserDetailsService;
import com.wp2.springsecuritytest.security.JwtAuthenticationFilter;
import com.wp2.springsecuritytest.security.JwtTokenProvider;

import jakarta.servlet.http.Cookie;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	private final JwtTokenProvider tokenProvider;
	private final CustomUserDetailsService userDetailsService;
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final CustomLogoutHandler customLogoutHandler;
	
	@Bean
	public SecurityFilterChain testFilterChain(HttpSecurity http) {
		
		http
//			.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**", "/auth/**"))
			.csrf(csrf -> csrf.disable())
			.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
			.authorizeHttpRequests(request -> request
				.requestMatchers("/h2-console/**").permitAll()
				.requestMatchers("/auth/**").permitAll()
//				.requestMatchers("/**").permitAll()
				.anyRequest().authenticated())
//			.httpBasic(Customizer.withDefaults());		// HTTP Basic Authentication
//			.formLogin(Customizer.withDefaults());		// form-based Login Authentication - Spring Security Default Form
//			.formLogin(login -> login					// Custom login form support
//				.loginPage("/login")
//				.usernameParameter("username")
//				.passwordParameter("password")
//				.defaultSuccessUrl("/hello")
//				.loginProcessingUrl("/loginProc")
//				.failureUrl("/login?failure")
//				.permitAll())
			.httpBasic(login -> login.disable())
			.formLogin(login -> login.disable())
			.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)			
			.sessionManagement(mgt -> mgt.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.logout(logout -> logout
                .logoutUrl("/auth/logout") 					// Specifies the URL to trigger logout (default is /logout)
                .logoutSuccessUrl("/auth/login?logout") 	// Redirect URL after successful logout
                .clearAuthentication(true)
                .invalidateHttpSession(true) 				// Invalidates the HTTP session
                .deleteCookies("JSESSIONID", "ACCESS_TOKEN", "REFRESH_TOKEN") 	// Deletes specified cookies
                .addLogoutHandler((request, response, authentication) -> {
                	// Custom logout logic (e.g., clearing custom tokens)
                	System.out.println(">>> execute Custom logout handler...");
                	List<String> cookieValues = Arrays.stream(request.getCookies())
                		.filter(c -> c.getName().equals("ACCESS_TOKEN"))
                		.map(c -> c.getValue())
                		.collect(Collectors.toList());
                	if (cookieValues.size() > 0) {
                		String userId = tokenProvider.getUsername(cookieValues.get(0));
                		customLogoutHandler.clearToken(userId);
                	}
                })
                // .logoutSuccessHandler(customLogoutSuccessHandler()) // Use a custom LogoutSuccessHandler
                .permitAll());
			
			return http.build();
	}
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		UserDetails admin = User.withDefaultPasswordEncoder()
//				.username("admin")
//				.password("1234")
//				.roles("ADMIN")
//				.build();
//		
//		return new InMemoryUserDetailsManager(admin);
//	}
	
//	@Bean
//	public PasswordEncoder passwordEncorder() {
//		return new BCryptPasswordEncoder();
//	}
	
	@Bean
	public PasswordEncoder passwordEncorder() {
		DelegatingPasswordEncoder passwordEncorder = (DelegatingPasswordEncoder) PasswordEncoderFactories.createDelegatingPasswordEncoder();
		passwordEncorder.setDefaultPasswordEncoderForMatches(new BCryptPasswordEncoder());
		return passwordEncorder;
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}	
}
