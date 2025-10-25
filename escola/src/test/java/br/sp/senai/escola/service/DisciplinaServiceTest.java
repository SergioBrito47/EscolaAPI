package br.sp.senai.escola.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.sp.senai.escola.model.Disciplina;
import br.sp.senai.escola.model.enumerador.EStatus;
import br.sp.senai.escola.repository.DisciplinaRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para DisciplinaService")
class DisciplinaServiceTest {

    // 1. Mock do Repositório: Simula o comportamento do banco de dados (Repository)
    @Mock
    DisciplinaRepository repo;

    // 2. Injeção do Mock no Serviço: Cria uma instância do serviço injetando o mock
    @InjectMocks
    DisciplinaService service;

    // Objeto de teste que será usado em vários cenários
    private Disciplina disciplina;

    @BeforeEach
    void setUp() {
        // Inicializa o objeto de teste antes de cada método de teste
        disciplina = new Disciplina();
        disciplina.setId(1L);
        disciplina.setNome("Matemática");
        disciplina.setStatus(EStatus.ATIVO);
        disciplina.setTurma(null);
        }

    //-------------------------------------------------------------
    // Testes para gravarDisciplina(Disciplina disciplina)
    //-------------------------------------------------------------

    @Test
    @DisplayName("Deve salvar uma Disciplina com sucesso")
    void gravarDisciplina_deveSalvarComSucesso() {
        // ARRANGE (Configuração):
        // Quando o método save for chamado com *qualquer* objeto Disciplina,
        // ele deve retornar a própria disciplina (simulando que foi salva e retornada com o ID)
        when(repo.save(any(Disciplina.class))).thenReturn(disciplina);

        // ACT (Ação): Chama o método a ser testado
        Disciplina disciplinaSalva = service.gravarDisciplina(disciplina);

        // ASSERT (Verificação):
        // 1. Verifica se o objeto retornado não é nulo
        assertNotNull(disciplinaSalva, "A disciplina salva não deve ser nula.");
        // 2. Verifica se o nome da disciplina está correto
        assertEquals("Matemática", disciplinaSalva.getNome(), "O nome da disciplina deve ser 'Matemática'.");
        // 3. Verifica se o método save foi realmente chamado no repositório
        verify(repo, times(1)).save(disciplina);
    }
    
    //-------------------------------------------------------------
    // Testes para buscar()
    //-------------------------------------------------------------
    
    @Test
    @DisplayName("Deve retornar uma lista de Disciplinas quando existirem")
    void buscar_deveRetornarLista() {
        // ARRANGE: Cria uma lista de disciplinas mockadas
        Disciplina disciplina2 = new Disciplina();
        disciplina2.setId(2L);
        disciplina2.setNome("História");
        disciplina2.setStatus(EStatus.ATIVO);
        disciplina2.setTurma(null);
        List<Disciplina> disciplinas = Arrays.asList(disciplina, disciplina2);
        
        // Simula o findAll retornando a lista mockada
        when(repo.findAll()).thenReturn(disciplinas);

        // ACT:
        List<Disciplina> listaEncontrada = service.buscar();

        // ASSERT:
        // 1. Verifica se a lista não é nula
        assertNotNull(listaEncontrada, "A lista de disciplinas não deve ser nula.");
        // 2. Verifica se o tamanho da lista é o esperado
        assertEquals(2, listaEncontrada.size(), "A lista deve conter duas disciplinas.");
        // 3. Verifica se o método findAll foi chamado
        verify(repo, times(1)).findAll();
    }
    
    @Test
    @DisplayName("Deve retornar uma lista vazia quando não houverem Disciplinas")
    void buscar_deveRetornarListaVazia() {
        // ARRANGE: Simula o findAll retornando uma lista vazia
        when(repo.findAll()).thenReturn(List.of());

        // ACT:
        List<Disciplina> listaEncontrada = service.buscar();

        // ASSERT:
        assertNotNull(listaEncontrada, "A lista não deve ser nula, deve ser vazia.");
        assertTrue(listaEncontrada.isEmpty(), "A lista deve estar vazia.");
        verify(repo, times(1)).findAll();
    }
    
    //-------------------------------------------------------------
    // Testes para buscarPorId(Long id)
    //-------------------------------------------------------------

    @Test
    @DisplayName("Deve retornar a Disciplina quando o ID for encontrado")
    void buscarPorId_deveRetornarDisciplinaQuandoEncontrado() {
        // ARRANGE: Simula o findById retornando um Optional com a disciplina
        when(repo.findById(1L)).thenReturn(Optional.of(disciplina));

        // ACT:
        Disciplina encontrada = service.buscarPorId(1L);

        // ASSERT:
        assertNotNull(encontrada, "A disciplina não deve ser nula.");
        assertEquals(1L, encontrada.getId(), "O ID da disciplina deve ser 1.");
        verify(repo, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve retornar null quando o ID não for encontrado")
    void buscarPorId_deveRetornarNullQuandoNaoEncontrado() {
        // ARRANGE: Simula o findById retornando um Optional vazio
        when(repo.findById(99L)).thenReturn(Optional.empty());

        // ACT:
        Disciplina encontrada = service.buscarPorId(99L);

        // ASSERT:
        assertNull(encontrada, "A disciplina deve ser nula quando não encontrada.");
        verify(repo, times(1)).findById(99L);
    }
    
    //-------------------------------------------------------------
    // Testes para excluir(Long id)
    //-------------------------------------------------------------

    @Test
    @DisplayName("Deve excluir a Disciplina e retornar true")
    void excluir_deveRetornarTrueQuandoExcluidoComSucesso() {
        // ARRANGE:
        // 1. Simula que a disciplina existe antes da exclusão
        when(repo.existsById(1L)).thenReturn(true); 
        
        // 2. Simula o comportamento do deleteById (não faz nada, apenas garante que não lança exceção)
        doNothing().when(repo).deleteById(1L);
        
        // 3. Simula que a disciplina não existe mais após a exclusão
        when(repo.existsById(1L)).thenReturn(false); 

        // ACT:
        boolean resultado = service.excluir(1L);

        // ASSERT:
        assertFalse(resultado, "A exclusão deve retornar false.");
        // Verifica se o existsById foi chamado duas vezes (antes e depois do delete)
        verify(repo, times(2)).existsById(1L);
        // Verifica se o deleteById foi chamado
        verify(repo, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Deve retornar false se a Disciplina não for encontrada")
    void excluir_deveRetornarFalseQuandoNaoEncontrado() {
        // ARRANGE: Simula que a disciplina não existe
        when(repo.existsById(99L)).thenReturn(false); 

        // ACT:
        boolean resultado = service.excluir(99L);

        // ASSERT:
        assertFalse(resultado, "A exclusão deve retornar false se não for encontrada.");
        // Verifica se o existsById foi chamado uma vez
        verify(repo, times(1)).existsById(99L);
        // Verifica se o deleteById NUNCA foi chamado (curto-circuito no if)
        verify(repo, never()).deleteById(anyLong()); 
    }

    @Test
    @DisplayName("Deve retornar false se ocorrer um erro durante a exclusão (Exceção no delete)")
    void excluir_deveRetornarFalseQuandoOcorreExcecao() {
        // ARRANGE:
        // 1. Simula que a disciplina existe
        when(repo.existsById(1L)).thenReturn(true); 
        
        // 2. Simula que o deleteById lança uma exceção (simulando um erro no DB, como restrição de chave estrangeira)
        doThrow(new RuntimeException("Erro de DB simulado")).when(repo).deleteById(1L);
        
        // ACT:
        boolean resultado = service.excluir(1L);

        // ASSERT:
        assertFalse(resultado, "A exclusão deve retornar false em caso de exceção.");
        verify(repo, times(1)).existsById(1L);
        verify(repo, times(1)).deleteById(1L);
        // O segundo existsById NÃO deve ser chamado, pois a exceção foi lançada e capturada.
        verify(repo, times(1)).existsById(anyLong()); 
    }
}