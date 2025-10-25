package br.sp.senai.escola.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.sp.senai.escola.model.Usuario;

@Repository
public interface UsuarioRepository extends 
					JpaRepository<Usuario, Long>	{
	
	Optional<Usuario> findByEmail(String email);
}






