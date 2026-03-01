package com.CabBookingManagement.BookingCab.security.jwt;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

	private Key key;
	private final long EXPIRATION = 1000*60*60;  // 1 hour
	
	public JwtUtil(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }
	
	// create token 
	public String generateToken(String userName, String role) {
		
		return Jwts.builder()
				.setSubject(userName)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
				.signWith(key, SignatureAlgorithm.HS256)
				.compact();
		
	}
	
	// extract userName
	public String extractUsername(String token) {
		
		return getClaims(token).getSubject();
		
	}
	
	// validate token
	public boolean validateToken(String token) {
		try {
			getClaims(token);
			return true;
		}
		catch(Exception e) {
			return false;
		}
	}
	
	private Claims getClaims(String token) {
		
		return Jwts.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody();
		
	}
	
}
