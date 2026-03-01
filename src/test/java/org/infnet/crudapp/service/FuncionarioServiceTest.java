package org.infnet.crudapp.service;

import org.infnet.crudapp.entity.Funcionario;
import org.infnet.crudapp.repository.FuncionarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FuncionarioServiceTest {

    @Mock
    private FuncionarioRepository funcionarioRepository;

    @InjectMocks
    private FuncionarioService funcionarioService;

    private Funcionario funcionarioMock;

    @BeforeEach
    void setUp() {
        funcionarioMock = new Funcionario();
        funcionarioMock.setId(1L);
        funcionarioMock.setNome("João Silva");
        funcionarioMock.setCargo("Desenvolvedor");
        funcionarioMock.setSalario(5000.0);
    }

    @Test
    void deveBuscarFuncionarioPorIdComSucesso() {
        when(funcionarioRepository.findById(1L)).thenReturn(Optional.of(funcionarioMock));

        Funcionario funcionario = funcionarioService.consultarFuncionarioDb(1L);

        assertEquals("João Silva", funcionario.getNome(), "O nome do funcionário deveria ser João Silva");
    }

    @Test
    void deveInserirFuncionarioComSucesso() {
        when(funcionarioRepository.save(any(Funcionario.class))).thenReturn(funcionarioMock);

        funcionarioService.inserirFuncionarioDb(funcionarioMock);

        verify(funcionarioRepository, times(1)).save(funcionarioMock);
    }

    @Test
    void deveEditarFuncionarioComSucesso() {
        when(funcionarioRepository.findById(1L)).thenReturn(Optional.of(funcionarioMock));

        Funcionario funcionario = funcionarioService.consultarFuncionarioDb(1L);
        assertEquals("João Silva", funcionario.getNome(), "O nome do funcionário deveria ser João Silva");

        funcionario.setNome("Pedro Santos");

        funcionarioService.editarFuncionarioDb(funcionario);
        assertEquals("Pedro Santos", funcionario.getNome(), "O nome do funcionário deveria ser Pedro Santos");
    }

    @Test
    void deveExcluirFuncionarioComSucesso() {
        funcionarioService.excluirFuncionarioDb(1L);
        verify(funcionarioRepository, times(1)).deleteById(1L);
    }

    @Test
    void deveConsultarTodosOsFuncionariosComSucesso() {
        Funcionario funcionarioMock2 = new Funcionario();
        funcionarioMock2.setId(2L);
        funcionarioMock2.setNome("Maria Santos");
        funcionarioMock2.setCargo("Analista de Sistemas");
        funcionarioMock2.setSalario(6000.0);

        List<Funcionario> listaMock = List.of(funcionarioMock, funcionarioMock2);
        when(funcionarioRepository.findAll()).thenReturn(listaMock);

        List<Funcionario> resultado = funcionarioService.consultarFuncionariosDb();

        assertNotNull(resultado, "A lista retornada não deveria ser nula");
        assertEquals(2, resultado.size(), "A lista deveria conter 2 funcionários");
        assertEquals("João Silva", resultado.get(0).getNome());
        assertEquals("Maria Santos", resultado.get(1).getNome());
    }
}