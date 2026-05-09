package com.codeittoday.bankapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codeittoday.bankapp.dto.LoginRequest;
import com.codeittoday.bankapp.dto.LoginResponse;
import com.codeittoday.bankapp.dto.RegisterRequest;
import com.codeittoday.bankapp.dto.RegisterResponse;
import com.codeittoday.bankapp.exception.UserAlreadyExistsException;
import com.codeittoday.bankapp.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
		var response = authService.loginUser(request);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/register")
	public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest request) throws UserAlreadyExistsException {
		RegisterResponse response = authService.registerUser(request);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/test")
	public String test() {
		return "Hello I am authenticated";
	}
}
