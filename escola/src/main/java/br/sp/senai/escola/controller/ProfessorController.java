package br.sp.senai.escola.controller;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.sp.senai.escola.model.Professor;
import br.sp.senai.escola.model.dto.ProfessorRequestDTO;
import br.sp.senai.escola.service.ProfessorService;

@RestController
@RequestMapping("/api/professor")
public class ProfessorController {

	//@Autowired
	ProfessorService service;
	//Exemplo de Instanciação do Service via Construtor
	public ProfessorController(ProfessorService x) {
		this.service = x;
	}
	

	@GetMapping("/{id}")
	public ResponseEntity<Professor> buscarPorId(
			 @PathVariable Long id) {

		var prof = service.buscarPorId(id);

		return (prof == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(prof));
	}

	@GetMapping
	public ResponseEntity<List<Professor>> buscar() {

		return ResponseEntity.ok(service.buscarTodos());

	}
	
	@PostMapping("/beanutil")
	public ResponseEntity<Professor> 
						testarBeanUtil(
			@RequestBody ProfessorRequestDTO profDTO
			){
		
		Professor p = new Professor();
		BeanUtils.copyProperties(profDTO
				,p);
		return ResponseEntity.ok(p);
	}
	
	@PostMapping("/modelmapper")
	public ResponseEntity<?> 
						testarModelMapper(
			@RequestBody ProfessorRequestDTO profDTO){

		ModelMapper mapper = new ModelMapper();
		Type tipo = 
				new TypeToken<Professor>() 
				{}.getType();				
		Professor p = mapper.map(profDTO, tipo);
		return ResponseEntity.ok(p);
	}	
	

	@PostMapping
	public ResponseEntity<?> inserir(@RequestBody 
										Professor prof) {
		try {
			var p = service.gravar(prof);
			return ResponseEntity.ok(p);

		} catch (Exception e) {

			return ResponseEntity.status(
					HttpStatus.INTERNAL_SERVER_ERROR
					).body(e.getMessage());
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> alterar(
				@PathVariable Long id, 
				@RequestBody Professor	professor){
		try {
			return ResponseEntity.ok(
					service.gravar(professor));
		} catch (Exception e) {
			return ResponseEntity.status(
					HttpStatus.INTERNAL_SERVER_ERROR
					).body(e.getMessage());
		}	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(
			@PathVariable Long id){
		
		if (service.Excluir(id)) {
			return ResponseEntity.ok().build();
		}else {
			return ResponseEntity.badRequest().build();
		}
	}
	
	
	
	

}
