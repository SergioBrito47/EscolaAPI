package br.sp.senai.escola.service;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;

import br.sp.senai.escola.model.Usuario;
import br.sp.senai.escola.repository.UsuarioRepository;

@Service
public class LoginService 
			implements UserDetailsService {

	@Value("${jwt.chave}")
	private String chaveJWT;
	
	@Autowired
	UsuarioRepository repo;
	
	public String autenticar(String usuario
			, String senha, AuthenticationManager 
			                 authenticationManager) {
		var usuarioSenha = 
				new UsernamePasswordAuthenticationToken
				    (usuario, senha);
		var usuarioLogado = authenticationManager.
						authenticate(usuarioSenha);
		
		return gerarToken(
				(Usuario) usuarioLogado.getPrincipal());
	}

	private String gerarToken(Usuario usuario) {
		try {
			Algorithm algorithm = Algorithm.HMAC256(chaveJWT);
			String token = JWT.create()
					.withIssuer("API do SENAI")
					.withSubject(usuario.getEmail())
					.withExpiresAt(
							Instant.now().plusSeconds(3600)
							)
					.sign(algorithm);
			
			return token;
		} catch (JWTCreationException e) {
			throw new RuntimeException("Erro ao gerar token JWT", e);
		}
	}
	
	public String validarToken(String token) {
		try {
			Algorithm algorithm = Algorithm.HMAC256(
					chaveJWT.getBytes());
			return JWT.require(algorithm)
					.withIssuer("API do SENAI").build()
					.verify(token).getSubject();

		} catch (JWTCreationException e) {
			return "";
			// throw new RuntimeException("Token inválido", e);
		} catch (IllegalArgumentException e) {
			throw new RuntimeException("Token inválido", e);
		} catch (com.auth0.jwt.exceptions.JWTVerificationException e) {
			throw new RuntimeException("Token inválido", e);
		}

	}	

	@Override
	public UserDetails loadUserByUsername(String username) 
							throws UsernameNotFoundException {

		Usuario usuario = repo.findByEmail(username)
				.orElseThrow(
						()-> 
						new UsernameNotFoundException(
								"Usuário não encontrado")
						);
		
		return usuario;
	}
	
	
	
	
	
	
	
	
}
