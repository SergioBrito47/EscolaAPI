package br.sp.senai.escola.Controller;

import br.sp.senai.escola.controller.DisciplinaController;
import br.sp.senai.escola.model.Disciplina;
import br.sp.senai.escola.model.enumerador.EStatus;
import br.sp.senai.escola.service.DisciplinaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class DisciplinaControllerTest {

    private MockMvc mockMvc;

    @Mock
    private DisciplinaService disciplinaService;

    @InjectMocks
    private DisciplinaController disciplinaController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(disciplinaController).build();
    }

    @Test
    void testBuscar() throws Exception {
        // Prepare mock data
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("Matemática");
        disciplina.setStatus(EStatus.ATIVO);

        List<Disciplina> disciplinas = Arrays.asList(disciplina);

        // Mock service call
        when(disciplinaService.buscar()).thenReturn(disciplinas);

        // Perform GET request
        mockMvc.perform(get("/api/disciplina"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].nome").value("Matemática"))
                .andExpect(jsonPath("$[0].status").value("ATIVO"));
    }

    @Test
    void testBuscarPorId() throws Exception {
        // Prepare mock data
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("Português");
        disciplina.setStatus(EStatus.ATIVO);

        // Mock service call
        when(disciplinaService.buscarPorId(anyLong())).thenReturn(disciplina);

        // Perform GET request
        mockMvc.perform(get("/api/disciplina/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nome").value("Português"))
                .andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    void testInserir() throws Exception {
        // Prepare mock data
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("História");
        disciplina.setStatus(EStatus.ATIVO);

        // Mock service call
        when(disciplinaService.gravarDisciplina(any(Disciplina.class))).thenReturn(disciplina);

        // Perform POST request
        mockMvc.perform(post("/api/disciplina")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"História\", \"status\":\"ATIVO\"}"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nome").value("História"))
                .andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    void testAlterar() throws Exception {
        // Prepare mock data
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("Química");
        disciplina.setStatus(EStatus.ATIVO);

        // Mock service call
        when(disciplinaService.gravarDisciplina(any(Disciplina.class))).thenReturn(disciplina);

        // Perform PUT request
        mockMvc.perform(put("/api/disciplina/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Química\", \"status\":\"ATIVO\"}"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nome").value("Química"))
                .andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    void testExcluir() throws Exception {
        // Mock service call
        when(disciplinaService.excluir(anyLong())).thenReturn(true);

        // Perform DELETE request
        mockMvc.perform(delete("/api/disciplina/1"))
                .andExpect(status().isOk());

        // Mock a failure case
        when(disciplinaService.excluir(anyLong())).thenReturn(false);

        // Perform DELETE request and expect bad request
        mockMvc.perform(delete("/api/disciplina/1"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testBuscarPorTeste() throws Exception {
        // Prepare mock data
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("Física");
        disciplina.setStatus(EStatus.ATIVO);

        List<Disciplina> disciplinas = Arrays.asList(disciplina);

        // Mock service call
        when(disciplinaService.buscar()).thenReturn(disciplinas);

        // Perform GET request
        mockMvc.perform(get("/api/disciplina/teste"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].nome").value("Física"))
                .andExpect(jsonPath("$[0].status").value("ATIVO"));
    }
}

