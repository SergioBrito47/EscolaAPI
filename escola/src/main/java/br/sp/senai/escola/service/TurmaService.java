package br.sp.senai.escola.service;

import java.security.cert.TrustAnchor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import br.sp.senai.escola.model.Aluno;
import br.sp.senai.escola.model.Professor;
import br.sp.senai.escola.model.Turma;
import br.sp.senai.escola.model.enumerador.EStatus;
import br.sp.senai.escola.repository.AlunoRepository;
import br.sp.senai.escola.repository.DisciplinaRepository;
import br.sp.senai.escola.repository.ProfessorRepository;
import br.sp.senai.escola.repository.TurmaRepository;

@Service
public class TurmaService {

	TurmaRepository repo;
	@Autowired
	ProfessorRepository repoProf;
	@Autowired
	AlunoRepository repoAluno;
	@Autowired
	DisciplinaRepository repoDisc;
	
	public TurmaService(TurmaRepository r) {
		repo = r;
	}
	
	public Turma gravar(Turma turma) {
		var disciplina = turma.getDisciplina();
		if (disciplina != null) {
			var opc = repoDisc.findById(
					          disciplina.getId());
			if(opc.isPresent())
				turma.setDisciplina(opc.get());
		}
		
		var listaAlunos = turma.getAlunos();
		if (!listaAlunos.isEmpty()) {
			Set<Aluno> alunos = 
					new HashSet<>();
			for (Aluno aluno : listaAlunos) {
				Optional<Aluno> opc = repoAluno
						.findById(aluno.getId());
				if (opc.isPresent())
					alunos.add(opc.get());
			}
			turma.setAlunos(alunos);
		}
		
		
		
		var listaProfs = turma.getProfessores();
		if (!listaProfs.isEmpty()) {
			Set<Professor> lstProfs = new HashSet<>();
			for (Professor professor : listaProfs) {
				var opc = repoProf.findById(professor
						.getId());
				if(opc.isPresent())
					lstProfs.add(opc.get());
			}
			turma.setProfessores(lstProfs);
		}
		return repo.save(turma);
	}

	public Turma buscarPorId(Long id) {
		
		Optional<Turma> opc = repo.findById(id);

		Turma tutu = opc.orElse(null);

//		for (Aluno a : tutu.getAlunos()) {
//			System.err.println(a.getNome());
//		}
			
		return tutu; 
	}
	
	public Turma buscarPorTitulo(String titulo) {
		Optional<Turma> opc = repo.findByTitulo(titulo);
		
		return opc.orElse(null);		
	}
	
	public List<Turma> buscar(){
		return repo.findAll();
	}
	
	public Turma alterar(Turma turma) {
		return repo.save(turma);
	}
	
	public boolean excluir(Long id) {
		repo.deleteById(id);
		return (repo.findById(id) != null);
	}
	
	public List<Turma> buscarPorExample(
			String titulo, EStatus status){
		Turma turma = new Turma();
		turma.setTitulo(titulo);
		turma.setStatus(status);
		
		Example<Turma> exemplo = Example.of(turma);
		
		return repo.findAll(exemplo);
		
		
	}
	
}
