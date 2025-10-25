package br.sp.senai.escola.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.sp.senai.escola.repository.UsuarioRepository;
import br.sp.senai.escola.service.LoginService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityFilter  extends OncePerRequestFilter {
	@Autowired
	LoginService loginService;
	
	@Autowired
	UsuarioRepository usuarioRepository;

	@Override
	protected void doFilterInternal(
			HttpServletRequest request, 
			HttpServletResponse response, 
			FilterChain filterChain)
			throws ServletException, IOException {
		
		String token = request.getHeader("Authorization");

		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
		}

		if (token != null && !token.isEmpty()) {
			String usuario = loginService.validarToken(token);
			System.err.println(usuario);
			if (!usuario.isEmpty()) {
				
				UserDetails usuarioDetails = loginService.loadUserByUsername(usuario);
						//usuarioRepository.findByLogin(usuario);
				
				UsernamePasswordAuthenticationToken authentication = 
						new UsernamePasswordAuthenticationToken(usuario,
						null, 
						usuarioDetails.getAuthorities());
				
				SecurityContextHolder.getContext()
							.setAuthentication(authentication);
			}
		}

		filterChain.doFilter(request, response);
		
	}
}
