package com.codeittoday.bankapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.codeittoday.bankapp.security.JwtAuthenticationFilter;

import lombok.AllArgsConstructor;

@Configuration
@AllArgsConstructor
public class SecurityConfig {
	
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	    http
	        .csrf(csrf -> csrf.disable())

	        .formLogin(form -> form.disable())
	        .httpBasic(basic -> basic.disable())

	        .sessionManagement(session ->
	                session.sessionCreationPolicy(
	                        SessionCreationPolicy.STATELESS
	                )
	        )

	        .authorizeHttpRequests(auth -> auth

	                .requestMatchers(
	                		HttpMethod.OPTIONS,"/**")
	                .permitAll()
	                .requestMatchers(
	                		HttpMethod.POST,"/login","/register")
	                .permitAll()
	                .requestMatchers(
		                        "/swagger-ui/**",
		                        "/v3/api-docs/**",
		                        "/h2-console/**",
		                        "/actuator/**"
	                      
	                ).permitAll()

	                .anyRequest()
	                .authenticated()
	        )
	        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
	        .headers(header -> header.frameOptions(frame-> frame.sameOrigin()));
		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(
	        AuthenticationConfiguration config)
	        throws Exception {

	    return config.getAuthenticationManager();
	}
	
	  @Bean
	    public WebMvcConfigurer corsConfigurer() {
	        return new WebMvcConfigurer() {

	            @Override
	            public void addCorsMappings(CorsRegistry registry) {

	                registry.addMapping("/**")
	                        .allowedOrigins("http://localhost:3000")
	                        .allowedMethods("*")
	                        .allowedHeaders("*");
	            }
	        };
	        }
}
