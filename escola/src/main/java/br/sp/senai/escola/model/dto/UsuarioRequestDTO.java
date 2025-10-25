package br.sp.senai.escola.model.dto;

import br.sp.senai.escola.model.enumerador.EPerfil;

public class UsuarioRequestDTO {
	
	private Long id;
	private String nome;
	private String email;
	private String senha;
	private EPerfil perfil;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public EPerfil getPerfil() {
		return perfil;
	}
	public void setPerfil(EPerfil perfil) {
		this.perfil = perfil;
	}
	
	
}
