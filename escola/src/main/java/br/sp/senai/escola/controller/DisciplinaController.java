package br.sp.senai.escola.controller;

import java.util.List;

import org.slf4j.helpers.Reporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.sp.senai.escola.model.Aluno;
import br.sp.senai.escola.model.Disciplina;
import br.sp.senai.escola.model.Turma;
import br.sp.senai.escola.model.dto.DisciplinaListaDTO;
import br.sp.senai.escola.model.dto.IDisciplinaListaDTO;
import br.sp.senai.escola.model.enumerador.EStatus;
import br.sp.senai.escola.repository.DisciplinaRepository;
import br.sp.senai.escola.service.DisciplinaService;

@RestController
@RequestMapping("/api/disciplina")
public class DisciplinaController {

	@Autowired
	DisciplinaService service;
	
	@Autowired
	DisciplinaRepository repo;
	
	@GetMapping
	public ResponseEntity<List<Disciplina>> buscar() {
		return ResponseEntity.ok(service.buscar());
	}

	@GetMapping("/teste")
	public List<Disciplina> buscarPorTeste() {
		//return repo.buscarClassPorId(1L);
		//return repo.buscarPorId(1L);
		
		Disciplina discExemplo = new Disciplina();
		discExemplo.setStatus(EStatus.ATIVO);
		discExemplo.setNome("a");
		
		ExampleMatcher match = 
				ExampleMatcher.matching()
				.withStringMatcher(StringMatcher.CONTAINING)
						.withIgnoreCase();
		
		Example<Disciplina> example = 
				Example.of(discExemplo, match);
		
		return repo.findAll(example);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Disciplina> buscarPorId(
			@PathVariable Long id) {
		
		return ResponseEntity.ok(
				service.buscarPorId(id)
				);
	}
	
	@PostMapping()
	public ResponseEntity<Disciplina> inserir(
			@RequestBody Disciplina disciplina) {
		return ResponseEntity.ok(service.gravarDisciplina(disciplina));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Disciplina> alterar(
			@PathVariable Long id,
			@RequestBody Disciplina disciplina
			) {
		return ResponseEntity.ok(service
				.gravarDisciplina(disciplina));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> excluir(
			@PathVariable Long id) {
		
		if (service.excluir(id))
			return ResponseEntity.ok().build();
		else
			return ResponseEntity.badRequest().build();
	}

	
	
}
