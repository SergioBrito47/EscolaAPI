package br.sp.senai.escola.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.sp.senai.escola.model.Disciplina;
import br.sp.senai.escola.repository.DisciplinaRepository;

@Service
public class DisciplinaService {

	@Autowired
	DisciplinaRepository repo;
	
	public Disciplina gravarDisciplina(Disciplina disciplina) {
		return repo.save(disciplina);
	}
	
	public List<Disciplina> buscar(){
		return repo.findAll();
	}
	
	public Disciplina buscarPorId(Long id) {
		return (repo.findById(id)).orElse(null);
	}
	
	public boolean excluir(Long id) {
		if(!repo.existsById(id))
			return false;
		
		try {
			repo.deleteById(id);
			return !repo.existsById(id);
		} catch (Exception e) {
			return false;	
		}
	}
	
}
