package br.sp.senai.escola.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.sp.senai.escola.model.Turma;
import br.sp.senai.escola.model.dto.ITurmaListaDTOid;
import br.sp.senai.escola.model.dto.TurmaListaDTO;
import br.sp.senai.escola.model.dto.TurmaListaDTOclass;
import br.sp.senai.escola.model.dto.TurmaListaDTOrec;
import br.sp.senai.escola.model.enumerador.EStatus;

@Repository
public interface TurmaRepository 
						extends	
						JpaRepository<Turma, Long>{
	
	Optional<Turma> findByTitulo(String titulo);
	
	@Query("SELECT t FROM Turma t WHERE t.titulo=:xaxa")
	List<Turma> buscarPorTituloJPQLParamDesc(@Param("xaxa") 
									String titulo); 
	
	@Query("SELECT t FROM Turma t WHERE t.titulo=?1")
	List<Turma> buscarPorTituloJPQL(String titulo);	
	
	@Query(nativeQuery=true, 
	value="SELECT * FROM turmas WHERE titulo=:xaxa")
	List<Turma> buscarPorTituloSQL(@Param("xaxa") 
									String titulo);	
	
	@Query("SELECT t FROM Turma t JOIN "
			+ "t.alunos a WHERE a.id = :aluno_id")
	List<Turma> buscarTurmaPorAluno(@Param("aluno_id")
	                                    Long aluno_id);
	
	@Query("SELECT t FROM Turma t LEFT JOIN t.alunos a")
	List<Turma> buscarTurmaLeftJoin();
	
	@Query("SELECT t FROM Turma t JOIN FETCH t.alunos a "
			+ " WHERE t.id = :id") 
	Turma buscarTurmaFetchJoin(@Param("id")	Long id);
	
	@Query("SELECT t.id as id, t.titulo as titulo "
			+ "FROM Turma t WHERE t.status=:status")
	List<TurmaListaDTO> buscarListaCombo(
			@Param("status") EStatus status);
	
	@Query("SELECT  "
			+ "new br.sp.senai.escola.model.dto"
			+ ".TurmaListaDTOrec(t.id as id, t.titulo as titulo) "
			+ "FROM Turma t WHERE t.status=:status")	
	List<TurmaListaDTOrec> buscarListaCombo2(
			@Param("status") EStatus status);	
	
	@Query("SELECT  "
			+ "new br.sp.senai.escola.model.dto"
			+ ".TurmaListaDTOclass(t.id as id, t.titulo as titulo) "
			+ "FROM Turma t WHERE t.status=:status")	
	List<TurmaListaDTOclass> buscarListaCombo3(
			@Param("status") EStatus status);	
	
	
	Page<Turma> findByStatus(EStatus status, Pageable pageable);
	
	//List<Turma> findByStatus(EStatus status);
	
	Page<List<Turma>> findByTituloContains(String titulo, Pageable pageable);
	
	List<Turma> findByTituloNotContains(String titulo);
	
	List<Turma> findByTituloNotContainsIgnoreCase(String titulo);

	Turma findFirstByTituloAndStatus(String titulo, EStatus status);
	
	List<Turma> findByTituloOrStatus(String titulo, EStatus status);
	
	boolean existsByTitulo(String titulo);
	
	boolean existsByTituloAndStatus(String titulo, EStatus status);
	
	List<Turma> findByDtInicioBetween(LocalDate ini, LocalDate fin);
	
	List<Turma> findByStatusAndDtInicioBetween(
			EStatus status,LocalDate ini, LocalDate fin);
	
	long countByStatus(EStatus status);

	ITurmaListaDTOid 
	      findFirstByTituloContains(String titulo);
	
	
	//Optional<Turma> findFirstByTituloStartingWith(String titulo);
	
	//Turma findByAtivoTrue();
	
	//List<Turma> findByAlunoSizeGreaterThan(int qtdAlunos);
	
	List<Turma> findByDtInicioAfter(LocalDate dtIni);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
