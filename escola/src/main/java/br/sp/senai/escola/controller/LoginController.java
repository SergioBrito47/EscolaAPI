package br.sp.senai.escola.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.sp.senai.escola.model.dto.UsuarioLoginDTO;
import br.sp.senai.escola.service.LoginService;

@RestController
@RequestMapping("/api")
public class LoginController {
	@Autowired
	private LoginService loginService;
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("/login")
	public String login(@RequestBody UsuarioLoginDTO
							usuarioLoginDTO) {
		
		return loginService.autenticar(
				usuarioLoginDTO.email(),
				usuarioLoginDTO.senha(), 
				authenticationManager);
		
	}

}
