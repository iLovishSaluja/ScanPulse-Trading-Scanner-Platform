package com.lovish.tradingscanner.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.lovish.tradingscanner.oauth.GoogleOAuth2SuccessHandler;
import com.lovish.tradingscanner.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

	@org.springframework.beans.factory.annotation.Value("${ADMIN_LOCKED:true}")
	private boolean adminLocked;

	private final GoogleOAuth2SuccessHandler googleOAuth2SuccessHandler;
	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	public SecurityConfig(GoogleOAuth2SuccessHandler googleOAuth2SuccessHandler,
			JwtAuthenticationFilter jwtAuthenticationFilter) {

		this.googleOAuth2SuccessHandler = googleOAuth2SuccessHandler;
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())

				.cors(Customizer.withDefaults())
				.authorizeHttpRequests(auth -> auth.requestMatchers("/health").permitAll()
						.requestMatchers("/auth/**", "/oauth2/**", "/login/**").permitAll()
						// Admin-only actions: set ADMIN_LOCKED=false only on your own laptop
						.requestMatchers("/users/**", "/admin/**", "/stocks/addStock", "/stocks/deleteStock/**")
						.access((a, c) -> new org.springframework.security.authorization.AuthorizationDecision(
								!adminLocked && a.get().isAuthenticated() && !(a
										.get() instanceof org.springframework.security.authentication.AnonymousAuthenticationToken)))
						.anyRequest().authenticated())

				.httpBasic(Customizer.withDefaults())

				.oauth2Login(oauth2 -> oauth2.successHandler(googleOAuth2SuccessHandler))

				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}