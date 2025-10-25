package br.sp.senai.escola.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.sp.senai.escola.model.Professor;
import br.sp.senai.escola.model.dto.ProfessorRequestDTO;

@Mapper(componentModel = "spring") // , uses={ITurmaMapper.class}
public interface IProfessorMapStruct {
	//@Mapping(source = "dtAdmissao", 
	//					numberFormat = "dd/mm/yyyy")
	//@Mapping(source = "id", ignore = true)
	//@Mapping(source="nomeProfessor", target = "nome")
	Professor toModel(ProfessorRequestDTO dto);
	
	ProfessorRequestDTO toDTO(Professor prof);

}
