package br.sp.senai.escola.model.dto;

public class DisciplinaListaDTO {
	private Long id;
	private String nome;

	public DisciplinaListaDTO(Long id, String nome) {
		this.id = id;
		this.nome = nome;
	}
	public Long getId() {
		return id;
	}
	public String getNome() {
		return nome;
	}
	
	
	
	
}
