package br.sp.senai.escola.model.dto;

public class TurmaListaDTOclass {
	private Long id;
	private String titulo;
	
	public TurmaListaDTOclass(Long id, String titulo) {
		this.id = id;
		this.titulo = titulo;
	}

	public Long getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	
	

}
