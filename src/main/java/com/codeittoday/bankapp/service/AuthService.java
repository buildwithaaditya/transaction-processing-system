package com.codeittoday.bankapp.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.codeittoday.bankapp.dto.LoginRequest;
import com.codeittoday.bankapp.dto.LoginResponse;
import com.codeittoday.bankapp.dto.RegisterRequest;
import com.codeittoday.bankapp.dto.RegisterResponse;
import com.codeittoday.bankapp.entity.User;
import com.codeittoday.bankapp.exception.UserAlreadyExistsException;
import com.codeittoday.bankapp.exception.UserNotFoundException;
import com.codeittoday.bankapp.repository.UserRepository;
import com.codeittoday.bankapp.security.JwtService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AuthService {

	
	private final UserRepository userRepository;
	private final JwtService jwtService;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	
	public RegisterResponse registerUser(RegisterRequest request) throws UserAlreadyExistsException {
		// TODO Auto-generated method stub
		
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new UserAlreadyExistsException("User already exists");
		}
		User user = new User(request.getName(),
				request.getEmail()
				,passwordEncoder.encode(
		                        request.getPassword()
		                )
		         ,"ROLE_CUSTOMER"
		         ,LocalDateTime.now());
		
		userRepository.save(user);
		
		
		return new RegisterResponse("User Created Successfully");
	}

	public LoginResponse loginUser(LoginRequest request) {
		
		 
		Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
		UserDetails userDetails = (UserDetails)authentication.getPrincipal();
		
		String token = jwtService.generateToken(userDetails);
		
		return new LoginResponse(token);
	}

	public boolean isValidUser(Long userId) {
		// TODO Auto-generated method stub
		if(!userRepository.existsById(userId))
		return false;
		
		return true;
	}

	public Optional<User> getUserById(Long id) {
		// TODO Auto-generated method stub
		if(!isValidUser(id))throw new UserNotFoundException("User is not valid");
		
		
		return userRepository.findById(id);
	}

}
