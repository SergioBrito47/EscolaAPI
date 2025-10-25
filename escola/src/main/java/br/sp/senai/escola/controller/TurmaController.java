package br.sp.senai.escola.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.sp.senai.escola.model.Aluno;
import br.sp.senai.escola.model.Professor;
import br.sp.senai.escola.model.Turma;
import br.sp.senai.escola.model.dto.ITurmaListaDTOid;
import br.sp.senai.escola.model.dto.TurmaListaDTO;
import br.sp.senai.escola.model.dto.TurmaListaDTOclass;
import br.sp.senai.escola.model.dto.TurmaListaDTOrec;
import br.sp.senai.escola.model.enumerador.EStatus;
import br.sp.senai.escola.repository.TurmaRepository;
import br.sp.senai.escola.service.TurmaService;

@RestController
@RequestMapping("/api/turma")
public class TurmaController {

	@Autowired
	TurmaService service;
	
	@Autowired
	TurmaRepository repo;

	@GetMapping("/teste")
    public Page<List<Turma>> testar(
			@PageableDefault(
					size = 3, 
					page = 0, 
					sort = "titulo") 
            		Pageable pageable) {
    		
		return repo.findByTituloContains("Turma", pageable);
		
		//return service.buscarPorExample("Turma Tarde B", EStatus.INATIVO);
		
		//return repo.findFirstByTituloContains("Tarde");
		
		//return repo.buscarListaCombo3(EStatus.ATIVO);
		//return repo.buscarListaCombo2(EStatus.ATIVO);
		//return repo.buscarListaCombo(EStatus.ATIVO);
		//return repo.buscarPorTituloJPQL("Turma Tarde B");
		//return repo.buscarPorTituloJPQL("Turma Tarde B");
		//return repo.buscarPorTituloSQL("Turma Tarde B");
		//return repo.buscarTurmaPorAluno((long)3);
		//return repo.buscarTurmaLeftJoin();
		
		//return repo.buscarTurmaFetchJoin(101L);
		
		
		
		//return repo.buscarPorTitulo("Turma Tarde B");
		//return repo.findByStatus(EStatus.ATIVO);
		//return repo.findByTituloContains("B");
		//return repo.findByTituloNotContains("B");
		//return repo.findByTituloNotContainsIgnoreCase("B");

		//return repo.findFirstByStatus(EStatus.ATIVO);

		//return repo.findFirstByTituloAndStatus("Turma Tarde B", EStatus.INATIVO);
		//return repo.findByTituloOrStatus("Turma Tarde B", EStatus.ATIVO);
		//return repo.existsByTitulo("Turma Tarde C");
		//return repo.existsByTituloAndStatus("Turma Tarde B", EStatus.INATIVO);
		//return repo.findByDtInicioBetween(LocalDate.of(2025, 9, 3), LocalDate.of(2025, 9, 4));
		//return repo.findByStatusAndDtInicioBetween(EStatus.ATIVO, LocalDate.of(2025, 9, 3), LocalDate.of(2025, 9, 4));
		
		//return repo.countByStatus(EStatus.ATIVO);
		
	}
	
	
	
	
	
	@PostMapping()
	public ResponseEntity<Turma> inserir(@RequestBody Turma turma) {

		return ResponseEntity.ok(service.gravar(turma));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
		Turma turma = service.buscarPorId(id);
		if (turma == null)
			return ResponseEntity.notFound().build();
		else
			return ResponseEntity.ok(turma);
	}

	@GetMapping
	public ResponseEntity<List<Turma>> buscar() {

		System.err.println(Locale.getDefault());
		
		List<Turma> turmas = service.buscar();
		for (Turma turma : turmas) {
			System.err.println(turma.getDtInicio());
		}
		
		if (turmas.isEmpty())
			return ResponseEntity.notFound().build();

		return ResponseEntity.ok(turmas);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Turma> alterar(@PathVariable Long id, @RequestBody Turma turma) {
		turma.setId(id);
		var tmp = service.buscarPorId(id);
		if (tmp == null)
			return ResponseEntity.notFound().build();
		else {
			return ResponseEntity.ok(service.alterar(turma));
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Turma> excluir(
			@PathVariable Long id){
		
		Turma turma = service.buscarPorId(id);
		if (turma == null)
			return ResponseEntity.notFound().build();
		else {
			if (service.excluir(id))
				return ResponseEntity.ok(
						turma);
			else
				return ResponseEntity.badRequest()
						.build();
		}
	}
	
	@GetMapping("buscar/{titulo}")
	public ResponseEntity<Turma> buscarPorTitulo(
			@PathVariable String titulo) {
		
		var turma = service.buscarPorTitulo(titulo);
		if (turma==null)
			return ResponseEntity.notFound().build();
		else
			return ResponseEntity.ok(turma);
	}
	

}
