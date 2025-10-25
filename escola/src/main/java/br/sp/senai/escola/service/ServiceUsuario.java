package br.sp.senai.escola.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.sp.senai.escola.model.Usuario;
import br.sp.senai.escola.repository.UsuarioRepository;

@Service
public class ServiceUsuario {
	@Autowired
	UsuarioRepository repo;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public List<Usuario> buscar(){
		return repo.findAll();
	}
	
	public Usuario gravar(Usuario usuario) {
		usuario.setSenha(
				passwordEncoder.encode(
						usuario.getSenha()
						)
				);
		return repo.save(usuario);
	}
	
	public void excluir(Long id) {
		repo.deleteById(id);
	}

}
