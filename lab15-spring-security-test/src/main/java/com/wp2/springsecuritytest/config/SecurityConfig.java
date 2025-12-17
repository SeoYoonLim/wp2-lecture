package com.wp2.springsecuritytest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain testFilterChain(HttpSecurity http) {
		
		http
			.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**", "/logout"))
			.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
			.authorizeHttpRequests(request -> request
				.requestMatchers("/h2-console/**").permitAll()
//				.requestMatchers("/**").permitAll()
				.anyRequest().authenticated())
//			.httpBasic(Customizer.withDefaults());		// HTTP Basic Authentication
//			.formLogin(Customizer.withDefaults());		// form-based Login Authentication - Spring Security Default Form
			.formLogin(login -> login					// Custom login form support
				.loginPage("/login")
				.usernameParameter("username")
				.passwordParameter("password")
				.defaultSuccessUrl("/hello")
				.loginProcessingUrl("/loginProc")
				.failureUrl("/login?failure")
				.permitAll())
	        .logout(logout -> logout
                .logoutUrl("/logout") 				// Specifies the URL to trigger logout (default is /logout)
                .logoutSuccessUrl("/login?logout") 	// Redirect URL after successful logout
                .clearAuthentication(true)
                .invalidateHttpSession(true) 		// Invalidates the HTTP session
                .deleteCookies("JSESSIONID", "remember-me") 	// Deletes specified cookies
                .addLogoutHandler((request, response, authentication) -> {
                    // Custom logout logic (e.g., clearing custom tokens)
                    System.out.println("Custom logout handler executed.");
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

}
