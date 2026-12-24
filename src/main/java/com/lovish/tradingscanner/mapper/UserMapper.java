package com.lovish.tradingscanner.mapper;

import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.entity.*;

public class UserMapper {

	public static User toEntity(RegisterRequestDto userDto) {
		User user = new User();
		user.setUsername(userDto.getUsername());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());

		return user;
	}

	public static UserResponseDto toResponseDto(User user) {
		UserResponseDto userResponseDto = new UserResponseDto();
		userResponseDto.setId(user.getId());
		userResponseDto.setUsername(user.getUsername());
		userResponseDto.setEmail(user.getEmail());
		return userResponseDto;
	}

	public static ProfileResponse toProfileResponse(User user) {

		ProfileResponse response = new ProfileResponse();
		response.setId(user.getId());
		response.setUsername(user.getUsername());
		response.setEmail(user.getEmail());

		return response;

	}

	public static AuthResponseDto toAuthResponse(User user, String accessToken, String refreshToken) {
		AuthResponseDto response = new AuthResponseDto();
		response.setUsername(user.getUsername());
		response.setEmail(user.getEmail());
		response.setAccessToken(accessToken);
		response.setRefreshToken(refreshToken);

		return response;
	}
}
