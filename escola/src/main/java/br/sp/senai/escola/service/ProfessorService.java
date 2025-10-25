package br.sp.senai.escola.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.sp.senai.escola.model.Professor;
import br.sp.senai.escola.repository.ProfessorRepository;

@Service
public class ProfessorService {

	@Autowired
	ProfessorRepository repo;

	public Professor buscarPorId(Long id) {
		Optional<Professor> p = repo.findById(id);
		return p.orElse(null);
	}

	public List<Professor> buscarTodos() {
		return repo.findAll();
	}
	
	public Professor gravar(Professor p) throws RuntimeException {
		try {
			return repo.save(p);
		}catch (Exception e) {
			throw new RuntimeException("Erro ao tentar"
					+ " gravar um 'Professor'");
		}
	}
	
	public boolean Excluir(Long id) {
		repo.deleteById(id);
		return repo.findById(id).isEmpty();
	}
	

}
