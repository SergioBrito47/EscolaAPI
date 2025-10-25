package br.sp.senai.escola.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.sp.senai.escola.model.enumerador.EStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "turmas")
public class Turma {
    // Para JSON (Jackson) - para envio/recebimento de JSON
    @JsonFormat(pattern = "dd/MM/yyyy", locale = "pt-BR")
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(unique = true)
	private String titulo;

    // Para Spring MVC (Data Binding) - para receber do formulário/query param
    @DateTimeFormat(pattern = "dd/MM/yyyy")

	private LocalDate dtInicio;
	
	@Enumerated(EnumType.STRING)
	private EStatus status;
	
	@OneToMany(mappedBy = "turma", 
			fetch = FetchType.LAZY)
	//@JsonBackReference
	//@JsonManagedReference
	//@JsonIgnore
	//@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
	//@JsonIgnore
	private Set<Aluno> alunos = new HashSet<>();
	
	
	@OneToOne
	@JoinColumn(name = "disciplina_id")
	@JsonIgnore
	private Disciplina disciplina;
	
	@ManyToMany(mappedBy = "turmas")
	@JsonIgnore
	private Set<Professor> professores 
							= new HashSet<>();
	

	public Turma() {
	}

	public Disciplina getDisciplina() {
		return disciplina;
	}

	public void setDisciplina(Disciplina disciplina) {
		this.disciplina = disciplina;
	}

	public Set<Professor> getProfessores() {
		return professores;
	}

	public void setProfessores(Set<Professor> professores) {
		this.professores = professores;
	}

	public Turma(Long id, String titulo, LocalDate dtInicio, EStatus status) {
		this.id = id;
		this.titulo = titulo;
		this.dtInicio = dtInicio;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public LocalDate getDtInicio() {
		return dtInicio;
	}

	public void setDtInicio(LocalDate dtInicio) {
		this.dtInicio = dtInicio;
	}

	public EStatus getStatus() {
		return status;
	}

	public void setStatus(EStatus status) {
		this.status = status;
	}

	public Set<Aluno> getAlunos() {
		return alunos;
	}

	public void setAlunos(Set<Aluno> alunos) {
		this.alunos = alunos;
	}
	
}
