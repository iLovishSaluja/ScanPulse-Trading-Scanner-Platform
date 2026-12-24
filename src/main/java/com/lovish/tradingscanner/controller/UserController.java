package com.lovish.tradingscanner.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lovish.tradingscanner.service.UserService;
import com.lovish.tradingscanner.dto.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

	private static final Logger log = LoggerFactory.getLogger(UserController.class);

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/register")
	public ResponseEntity<UserResponseDto> userRegistration(@Valid @RequestBody RegisterRequestDto userDto) {

		log.info("User registration request received for email: {}", userDto.getEmail());

		return ResponseEntity.status(HttpStatus.CREATED).body(userService.userRegistration(userDto));
	}

	@GetMapping("/getUserById/{id}")
	public ResponseEntity<UserResponseDto> getUserById(@PathVariable("id") String id) {

		log.info("Fetching user with id: {}", id);

		return ResponseEntity.status(HttpStatus.FOUND).body(userService.getUserById(id));
	}

	@GetMapping("/getAllUsers")
	public ResponseEntity<List<UserResponseDto>> getAllUsers() {

		log.info("Fetching all users");

		return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
	}

	@PostMapping("/updateUser/{id}")
	public ResponseEntity<UserResponseDto> updateUser(@PathVariable("id") String id,
			@Valid @RequestBody RegisterRequestDto userDto) {

		log.info("Update request received for user id: {}", id);

		return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(id, userDto));
	}

	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<UserResponseDto> deleteUser(@PathVariable("id") String id) {

		log.info("Delete request received for user id: {}", id);

		return ResponseEntity.status(HttpStatus.OK).body(userService.deleteUser(id));
	}
}