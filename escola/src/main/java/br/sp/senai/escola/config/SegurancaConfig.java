package br.sp.senai.escola.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import br.sp.senai.escola.model.enumerador.EPerfil;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SegurancaConfig {
	@Autowired
	SecurityFilter securityFilter;
	
	@Bean
	public SecurityFilterChain securityFilterChain(
			HttpSecurity http) throws Exception{
		return http.csrf(c -> c.disable())
			.sessionManagement(session -> 
			session.sessionCreationPolicy(
					SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(
					auth -> auth
		.requestMatchers("/v3/api-docs/**",
		        		"/swagger-ui/**",
		        		"/swagger-ui.html").permitAll()
		.requestMatchers("/api/usuario/**").permitAll()
		.requestMatchers(HttpMethod.POST, "/api/login").permitAll()
		.requestMatchers("/api/professor").hasRole(EPerfil.ADMIN.toString())
		.requestMatchers("/api/aluno").hasAnyRole(
				EPerfil.ADMIN.toString(), EPerfil.PROFESSOR.toString())
		.requestMatchers("/api/disciplina").denyAll()
		.anyRequest().authenticated()
					)
		.addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)	
			
			.build();	
	}
	
	@Bean
	public AuthenticationManager authManager(
			AuthenticationConfiguration config) 
					throws Exception {
		return config.getAuthenticationManager();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		System.err.println("AQUI");
		return new BCryptPasswordEncoder();
	}

}
