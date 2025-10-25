package br.sp.senai.escola.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.sp.senai.escola.exception.RecursoNaoEncontradoException;
import br.sp.senai.escola.model.Aluno;
import br.sp.senai.escola.model.Turma;
import br.sp.senai.escola.repository.AlunoRepository;
import br.sp.senai.escola.repository.TurmaRepository;

@Service
public class AlunoService {

	@Autowired
	AlunoRepository repo;

	@Autowired
	TurmaRepository repoTurma;

	
	public List<Aluno> buscar() {
		return repo.findAll();
	}

	public Aluno buscarPorId(Long id) {
		Optional<Aluno> opc = repo.findById(id);

		return opc.orElseThrow(
				() -> new RecursoNaoEncontradoException());
	}
	
	public List<Aluno> gravarLista(List<Aluno>  alunos) {
		return repo.saveAll(alunos);
	}

	public Aluno gravar(Aluno aluno) {
	  if (aluno.getTurma() != null)
		if (aluno.getTurma().getId() != null) {
			Optional<Turma> tmp = 
				repoTurma.findById(aluno.getTurma().getId());
			
			if (tmp.isPresent())
				aluno.setTurma(tmp.get());
		}
		
		return repo.save(aluno);
	}

	public boolean excluir(Long id) {
		repo.deleteById(id);
		var opc = repo.findById(id);
		return opc.isEmpty();
	}

}
