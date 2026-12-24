package com.lovish.tradingscanner.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.dto.UserResponseDto;
import com.lovish.tradingscanner.mapper.UserMapper;
import com.lovish.tradingscanner.repository.UserRepository;
import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.entity.*;
import com.lovish.tradingscanner.exception.*;

import java.util.*;

@Service
public class UserServiceImpl implements UserService {

	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

	@Autowired
	private UserRepository userRepository;

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserResponseDto userRegistration(RegisterRequestDto userDto) {

		log.info("Creating new user with email: {}", userDto.getEmail());

		User user = UserMapper.toEntity(userDto);
		User savedUser = userRepository.save(user);

		log.info("User created successfully with id: {}", savedUser.getId());

		return UserMapper.toResponseDto(savedUser);
	}

	@Override
	public UserResponseDto getUserById(String id) {

		log.info("Fetching user with id: {}", id);

		User user = userRepository.findById(id).orElseThrow(() -> {
			log.warn("User not found with id: {}", id);
			return new UserNotFoundException();
		});

		log.info("User fetched successfully with id: {}", id);

		return UserMapper.toResponseDto(user);
	}

	@Override
	public List<UserResponseDto> getAllUsers() {

		log.info("Fetching all users");

		List<User> users = userRepository.findAll();

		log.info("Total users fetched: {}", users.size());

		return users.stream().map(UserMapper::toResponseDto).toList();
	}

	@Override
	public UserResponseDto updateUser(String id, RegisterRequestDto userDto) {

		log.info("Updating user with id: {}", id);

		User user = userRepository.findById(id).orElseThrow(() -> {
			log.warn("User not found for update. Id: {}", id);
			return new UserNotFoundException();
		});

		user.setUsername(userDto.getUsername());
		user.setEmail(userDto.getEmail());

		User savedUser = userRepository.save(user);

		log.info("User updated successfully with id: {}", id);

		return UserMapper.toResponseDto(savedUser);
	}

	@Override
	public UserResponseDto deleteUser(String id) {

		log.info("Deleting user with id: {}", id);

		User user = userRepository.findById(id).orElseThrow(() -> {
			log.warn("User not found for deletion. Id: {}", id);
			return new UserNotFoundException();
		});

		userRepository.delete(user);

		log.info("User deleted successfully with id: {}", id);

		return UserMapper.toResponseDto(user);
	}
}