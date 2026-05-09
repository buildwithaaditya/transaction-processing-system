package com.codeittoday.bankapp.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{

	private final JwtService jwtService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String path = request.getServletPath();
		
		if(path.equals("/authenticate")||path.equals("/register")) {
			filterChain.doFilter(request, response);
			System.out.println("auth");
			return;
		}
		String authHeader = request.getHeader("Authorization");
		
		System.out.println(authHeader);
		
		if(authHeader==null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		 String token =
	                authHeader.substring(7);

	        String username =
	                jwtService.extractUsername(token);
	        
	        List<String> roles =
	                jwtService.extractRoles(token);
	        
	        List<SimpleGrantedAuthority> authorities =
	                roles.stream()
	                     .map(SimpleGrantedAuthority::new)
	                     .toList();
	        
	        System.out.println(
	        	    "Authorities: " + authorities
	        	); 
	        
	        if (username != null &&
	                SecurityContextHolder
	                    .getContext()
	                    .getAuthentication() == null &&
	                jwtService.validateToken(token)) {
	        	
	        	UsernamePasswordAuthenticationToken authToken = new 
	        			UsernamePasswordAuthenticationToken(username,
	        					null,
	        					authorities
	        					);
	        	
	        	SecurityContextHolder.getContext()
	        	.setAuthentication(authToken);
	        	
	        	System.out.println(
	        		    SecurityContextHolder
	        		        .getContext()
	        		        .getAuthentication()
	        		);
	        	
	        }
	        
		filterChain.doFilter(request, response);
	}
	
	
}
