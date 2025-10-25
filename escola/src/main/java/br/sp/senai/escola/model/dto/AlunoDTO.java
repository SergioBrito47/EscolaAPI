package br.sp.senai.escola.model.dto;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class AlunoDTO {
	private Long id;
	
	@Size(min=2, max=120, 
	message = "O nome deve ter ao menos 2 caracteres " + "e no máximo 120!")
	private String nome;
	
	@CPF(message="{cpf.invalido}")
	private String cpf;
	
	@Email(message = "e-mail Inválido!")
	private String email;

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

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	
	//@Pattern(regexp = "\\d{5}-\\d{3}"
	//		, message = "CEP deve estar no formato 00000-000")
	//private String CEP;
	//@NotBlank(message="Status Inválido")
	//private EStatus status;
	
//	@PositiveOrZero(message="Idade Inválida!")
//	private int idade;
//	
//	@Max(value=3, message="Você não pode ser tão alto!")
//	private float altura;
//	
//	@PastOrPresent
//	private LocalDate dtNascimento;
//	
//	@Valid
//	private Turma turma;
//	
//	@NotNull
//	private List<String> gostos;
	
	

}
