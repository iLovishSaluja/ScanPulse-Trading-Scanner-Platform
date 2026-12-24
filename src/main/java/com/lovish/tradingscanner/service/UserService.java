package com.lovish.tradingscanner.service;

import com.lovish.tradingscanner.dto.*;
import java.util.*;

public interface UserService {

	UserResponseDto userRegistration(RegisterRequestDto userDto);

	UserResponseDto getUserById(String id);

	List<UserResponseDto> getAllUsers();

	UserResponseDto updateUser(String id, RegisterRequestDto userDto);

	UserResponseDto deleteUser(String id);

}
