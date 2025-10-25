package br.sp.senai.escola.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.sp.senai.escola.model.Disciplina;
import br.sp.senai.escola.model.dto.DisciplinaListaDTO;
import br.sp.senai.escola.model.dto.IDisciplinaListaDTO;

@Repository
public interface DisciplinaRepository 
	extends JpaRepository<Disciplina, Long>{
	
	@Query("SELECT d.id as id, d.nome as nome "
			+ "FROM Disciplina d WHERE d.id=:id")
	 IDisciplinaListaDTO buscarPorId(@Param("id") 
	 										Long id);
	
	@Query("SELECT new br.sp.senai.escola.model.dto."
			+ "DisciplinaListaDTO(d.id, d.nome) "
			+ "FROM Disciplina d WHERE d.id=:id")
	DisciplinaListaDTO buscarClassPorId(@Param("id") 
		Long id);

}
