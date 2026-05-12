package com.codeittoday.bankapp.security;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	@Value("${jwt.secret}")
	private String SECRET;

	public String generateToken(UserDetails userDetails) {

		System.out.println(userDetails);
		Map<String, Object> claims = new HashMap<>();
		claims.put("roles", userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList());

		String token=  Jwts.builder().claims(claims).subject(userDetails.getUsername()).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).signWith(getKey()).compact();
		System.out.println(token);
		return token;
	}

	private SecretKey getKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}

	public String extractUsername(String token) {

		return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload().getSubject();
	}

	public boolean validateToken(String token) {
		// TODO Auto-generated method stub
		return extractAllClaim(token).getExpiration().after(new Date());

	}

	private Claims extractAllClaim(String token) {
		// TODO Auto-generated method stub

		return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
	}

	public List<String> extractRoles(String token) {

		Claims claims = extractAllClaim(token);

		@SuppressWarnings("unchecked")
		List<String> list = claims.get("roles", List.class);
		return list;
	}
}
