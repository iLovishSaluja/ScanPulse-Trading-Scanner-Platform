
package com.lovish.tradingscanner.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.entity.User;
import com.lovish.tradingscanner.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private final UserRepository userRepo;

	public CustomUserDetailsService(UserRepository userRepo) {
		super();
		this.userRepo = userRepo;
	}

	@Override
	public UserDetails loadUserByUsername(String username) {

		User user = userRepo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));

		String password = user.getPassword();

		// Google users don't have a local password.
		// Give Spring Security an empty value so UserDetails
		// can still be created for JWT authentication.
		if (password == null) {
			password = "";
		}

		return org.springframework.security.core.userdetails.User.builder().username(user.getUsername())
				.password(password).authorities("USER").build();
	}
}
