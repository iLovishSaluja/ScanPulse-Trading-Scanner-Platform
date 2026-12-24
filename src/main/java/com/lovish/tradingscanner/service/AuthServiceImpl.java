package com.lovish.tradingscanner.service;

import com.lovish.tradingscanner.entity.*;
import com.lovish.tradingscanner.mapper.UserMapper;
import com.lovish.tradingscanner.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.lovish.tradingscanner.exception.*;
import com.lovish.tradingscanner.dto.*;

@Service
public class AuthServiceImpl implements AuthService {

	private final UserRepository userRepo;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public AuthServiceImpl(UserRepository userRepo, PasswordEncoder passwordEncoder, JwtService jwtService) {
		this.userRepo = userRepo;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	public AuthResponseDto register(RegisterRequestDto dto) {

		if (userRepo.existsByUsername(dto.getUsername())) {
			throw new UsernameAlreadyExistsException(dto.getUsername());
		}

		if (userRepo.existsByEmail(dto.getEmail())) {
			throw new EmailAlreadyExistsException(dto.getEmail());
		}

		User user = UserMapper.toEntity(dto);
		user.setPassword(passwordEncoder.encode(dto.getPassword()));

		User savedUser = userRepo.save(user);

		String accessToken = jwtService.generateAccessToken(savedUser);

		String refreshToken = jwtService.generateRefreshToken(savedUser);

		return UserMapper.toAuthResponse(savedUser, accessToken, refreshToken);

	}

	public AuthResponseDto login(LoginRequestDto dto) {

		User user = userRepo.findByEmailOrUsername(dto.getEmailOrUsername(), dto.getEmailOrUsername())
				.orElseThrow(() -> {
					return new UserNotFoundException();
				});

		if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
			throw new InvalidCredentialsException();
		}
		String accessToken = jwtService.generateAccessToken(user);

		String refreshToken = jwtService.generateRefreshToken(user);
		return UserMapper.toAuthResponse(user, accessToken, refreshToken);
	}
}
