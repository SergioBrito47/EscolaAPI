package br.sp.senai.escola.controller;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.sp.senai.escola.exception.RecursoNaoEncontradoException;
import br.sp.senai.escola.model.Aluno;
import br.sp.senai.escola.model.dto.AlunoDTO;
import br.sp.senai.escola.service.AlunoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/aluno")
@Validated
@Tag(name = "Alunos Controller", description = "Operações relacionadas à manutenção de dados dos Alunos")
public class AlunoController {
	@Autowired
	AlunoService service;

	@GetMapping
	public ResponseEntity<List<Aluno>> buscar(){
		return ResponseEntity.ok(service.buscar());
	}
	
	@Operation(
	        summary = "Busca produto pelo ID",
	        description = "Retorna os detalhes de um Aluno específico, se existir."
	    )
	    @ApiResponses({
	        @ApiResponse(responseCode = "200", description = "Aluno encontrado"),
	        @ApiResponse(responseCode = "404", description = "Aluno não encontrado"),
	        @ApiResponse(responseCode = "500", description = "Falha na Aplicação")
	    })		
	@GetMapping("/{id}")
	public ResponseEntity<Aluno> buscarPorId(
			@Parameter(description = "ID do Aluno", required = true) @PathVariable Long id){
		Aluno aluno = service.buscarPorId(id);
		return ResponseEntity.ok(aluno);
	}
	
	@PostMapping
	public ResponseEntity<Aluno> inserir(
			  @RequestBody Aluno aluno){
		return ResponseEntity.ok(service.gravar(aluno));
	}
	
	@PostMapping("/dto")
	public ResponseEntity<?> inserirDTO(
			@Valid @RequestBody AlunoDTO dto
			){

			System.err.println(Locale.getDefault());
		

			if (dto.getNome().equals("Xaxa")) {
				throw new RuntimeException("Seu nome é feio!");
			}

		
		
		return ResponseEntity.ok(dto);
	}
	
	@PostMapping("/lote")
	public ResponseEntity<List<Aluno>> inserirTodos(
			  @RequestBody List<Aluno> alunos){
		return ResponseEntity.ok(service.gravarLista(alunos));
	}	
	
	@PutMapping("/{id}")
	public ResponseEntity<Aluno> alterar(
			  @PathVariable Long id,
			  @RequestBody Aluno aluno){
		return ResponseEntity.ok(service.gravar(aluno));
	}	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> excluir(
			@PathVariable Long id){
		if(service.excluir(id))
			return ResponseEntity.status(
					HttpStatus.OK).build();
		else
			return ResponseEntity.status(
					HttpStatus.BAD_REQUEST).build();
	}
	
	
	
	
}
