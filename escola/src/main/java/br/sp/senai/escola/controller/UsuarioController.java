package br.sp.senai.escola.controller;

import java.lang.reflect.Type;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.sp.senai.escola.model.Usuario;
import br.sp.senai.escola.model.dto.UsuarioRequestDTO;
import br.sp.senai.escola.model.dto.UsuarioResponseDTO;
import br.sp.senai.escola.service.ServiceUsuario;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {
	@Autowired
	private ServiceUsuario service;

	@GetMapping
	public ResponseEntity<List<UsuarioResponseDTO>> buscarTodos() {

		ModelMapper mapper = new ModelMapper();
		Type tipo = new TypeToken<List<UsuarioResponseDTO>>() {
		}.getType();
		List<UsuarioResponseDTO> usuarios = mapper.map(service.buscar(), tipo);
		return ResponseEntity.ok(usuarios);

	}

	@PostMapping
	public ResponseEntity<UsuarioResponseDTO> inserir(@RequestBody UsuarioRequestDTO dto) {

		dto.setId(null);
		return ResponseEntity.ok(gravar(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<UsuarioResponseDTO> alterar(@RequestBody UsuarioRequestDTO dto, @PathVariable Long id) {

		dto.setId(id);
		return ResponseEntity.ok(gravar(dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> excluir(@PathVariable Long id) {
		service.excluir(id);
		return ResponseEntity.ok().build();
	}

	private UsuarioResponseDTO gravar(UsuarioRequestDTO dto) {
		ModelMapper mapper = new ModelMapper();
		Type tipo = new TypeToken<Usuario>() {
		}.getType();
		Usuario usuario = mapper.map(dto, tipo);
		
		Usuario usu = service.gravar(usuario);
		tipo = new TypeToken<UsuarioResponseDTO>() {
		}.getType();
		UsuarioResponseDTO respDTO = mapper.map(usu, tipo);

		return respDTO;
	}

}
