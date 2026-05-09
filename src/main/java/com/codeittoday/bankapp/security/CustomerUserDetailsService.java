package com.codeittoday.bankapp.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.codeittoday.bankapp.entity.User;
import com.codeittoday.bankapp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class CustomerUserDetailsService implements UserDetailsService{

	private final UserRepository userRepository;
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
//		System.out.println(
//	            "EMAIL RECEIVED: " + email);
//
//	    System.out.println(
//	            userRepository.findAll());

		
		User user = userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User Not found")); 
		
		System.out.println(user);
		return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), List.of(
				new SimpleGrantedAuthority(user.getRole())
				)
				);
	}
}
