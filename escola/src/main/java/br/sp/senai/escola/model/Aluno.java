package br.sp.senai.escola.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.sp.senai.escola.model.enumerador.EStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="alunos")
@Schema(description = "Representação detalhada de um Aluno.")
public class Aluno {
	@Schema(
	        description = "ID único do aluno (somente leitura).",
	        accessMode = Schema.AccessMode.READ_ONLY,
	        example = "50"
	    )	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Schema(
	        description = "Nome completo do aluno.",
	        example = "Carlos Mendes",
	        maxLength = 120
	    )		
	@Column(nullable = false, length = 120)
	private String nome;
	
	@Column(nullable = false, unique = true)
	private String cpf;
	
	@Column(nullable = false, unique = true)
	private String email;
	
	@Column(nullable = false)
	@Enumerated(EnumType.ORDINAL)
	private EStatus status;
	
	@ManyToOne()
	@JoinColumn(name="turma_id"
						, referencedColumnName = "id")
	//@JsonBackReference
	@JsonIdentityInfo(generator = ObjectIdGenerators.
	PropertyGenerator.class, property = "id")	
	private Turma turma;
	
	public Aluno() {}

	public Aluno(Long id, String nome, String cpf, String email, EStatus status, Turma turma) {
		this.id = id;
		this.nome = nome;
		this.cpf = cpf;
		this.email = email;
		this.status = status;
		this.turma = turma;
	}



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

	public EStatus getStatus() {
		return status;
	}

	public void setStatus(EStatus status) {
		this.status = status;
	}

	public Turma getTurma() {
		return turma;
	}

	public void setTurma(Turma turma) {
		this.turma = turma;
	}
	
	
	
	

}
