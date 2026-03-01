package com.CabBookingManagement.BookingCab.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.CabBookingManagement.BookingCab.security.JwtAccessDeniedHandler;
import com.CabBookingManagement.BookingCab.security.JwtAuthenticationEntryPoint;
import com.CabBookingManagement.BookingCab.security.jwt.JwtFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	private JwtFilter jwtFilter;
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
	private JwtAccessDeniedHandler jwtAccessDeniedHandler;
	
	public SecurityConfig(JwtFilter jwtFilter, 
				JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint,
				JwtAccessDeniedHandler jwtAccessDeniedHandler
			) {
		this.jwtFilter = jwtFilter;
		this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
		this.jwtAccessDeniedHandler = jwtAccessDeniedHandler;
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		
		http.csrf(csrf -> csrf.disable());
		
		http.authorizeHttpRequests(auth -> auth
					.requestMatchers(
								"/api/v1/users/register",
								"/api/v1/auth/authenticate"
							).permitAll()   // this URL is public
					.anyRequest().authenticated()
				);
		
		http.exceptionHandling(ex -> ex
					.authenticationEntryPoint(jwtAuthenticationEntryPoint)
					.accessDeniedHandler(jwtAccessDeniedHandler)
				);
		
		http.sessionManagement(sess ->
					sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				);
		
		http.addFilterBefore(jwtFilter,
					UsernamePasswordAuthenticationFilter.class
				);   // This ensures: JWT Filter runs before Spring’s default login filter.

		
		return http.build();
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	// Authentication Manager Configuration Bean
	@Bean
	public AuthenticationManager authenticationManager
			(AuthenticationConfiguration config) throws Exception{
		
		return config.getAuthenticationManager();
		
	}
	
}
