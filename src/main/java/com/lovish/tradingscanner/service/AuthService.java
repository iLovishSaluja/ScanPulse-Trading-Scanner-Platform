package com.lovish.tradingscanner.service;

import com.lovish.tradingscanner.dto.AuthResponseDto;
import com.lovish.tradingscanner.dto.LoginRequestDto;
import com.lovish.tradingscanner.dto.RegisterRequestDto;

public interface AuthService {

	AuthResponseDto register(RegisterRequestDto request);
	
	AuthResponseDto login(LoginRequestDto request);
}
