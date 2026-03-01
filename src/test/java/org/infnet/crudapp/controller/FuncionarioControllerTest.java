package org.infnet.crudapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.infnet.crudapp.entity.Funcionario;
import org.infnet.crudapp.service.FuncionarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FuncionarioController.class)
class FuncionarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FuncionarioService funcionarioService;

    @Autowired
    private ObjectMapper objectMapper;

    private Funcionario funcionarioMock;

    @BeforeEach
    void setUp() {
        funcionarioMock = new Funcionario();
        funcionarioMock.setId(1L);
        funcionarioMock.setNome("Carlos Silva");
        funcionarioMock.setCargo("Desenvolvedor");
        funcionarioMock.setSalario(5000.0);
    }

    @Test
    void deveBuscarFuncionarioPorIdRetornandoStatus200() throws Exception {
        when(funcionarioService.consultarFuncionarioDb(1L)).thenReturn(funcionarioMock);

        mockMvc.perform(get("/busca").param("id", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("sucesso"))
                .andExpect(jsonPath("$.funcionario.nome").value("Carlos Silva"))
                .andExpect(jsonPath("$.funcionario.cargo").value("Desenvolvedor"));
    }

    @Test
    void deveListarTodosOsFuncionariosRetornandoStatus200() throws Exception {
        List<Funcionario> lista = List.of(funcionarioMock);
        when(funcionarioService.consultarFuncionariosDb()).thenReturn(lista);

        mockMvc.perform(get("/consulta"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.funcionarios[0].nome").value("Carlos Silva"));
    }

    @Test
    void deveAdicionarFuncionarioRetornandoStatus201Created() throws Exception {
        doNothing().when(funcionarioService).inserirFuncionarioDb(any(Funcionario.class));

        mockMvc.perform(post("/adicionar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(funcionarioMock)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensagem").value("Funcionário salvo!"));
    }

    @Test
    void deveAtualizarFuncionarioRetornandoStatus200() throws Exception {
        doNothing().when(funcionarioService).editarFuncionarioDb(any(Funcionario.class));

        mockMvc.perform(put("/editar/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(funcionarioMock)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensagem").value("Funcionário atualizado!"));
    }

    @Test
    void deveExcluirFuncionarioRetornandoStatus200() throws Exception {
        doNothing().when(funcionarioService).excluirFuncionarioDb(1L);

        mockMvc.perform(delete("/excluir/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensagem").value("Funcionário excluído!"));
    }
}