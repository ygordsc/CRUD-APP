package org.infnet.crudapp.repository;

import org.infnet.crudapp.entity.Funcionario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class FuncionarioRepositoryTest {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Test
    void deveSalvarFuncionarioComSucesso() {
        Funcionario novoFuncionario = new Funcionario();
        novoFuncionario.setNome("Ana Costa");
        novoFuncionario.setCargo("Designer");
        novoFuncionario.setSalario(4500.0);

        Funcionario funcionarioSalvo = funcionarioRepository.save(novoFuncionario);

        assertNotNull(funcionarioSalvo.getId(), "O ID não deveria ser nulo após salvar no banco");
        assertEquals("Ana Costa", funcionarioSalvo.getNome());
    }

    @Test
    void deveBuscarFuncionarioPorId() {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Pedro Alves");
        funcionario.setCargo("Gerente");
        funcionario.setSalario(8000.0);
        Funcionario funcionarioSalvo = funcionarioRepository.save(funcionario);

        Optional<Funcionario> resultado = funcionarioRepository.findById(funcionarioSalvo.getId());

        assertTrue(resultado.isPresent(), "Deveria ter encontrado o funcionário no banco");
        assertEquals("Pedro Alves", resultado.get().getNome());
    }

    @Test
    void deveDeletarFuncionarioComSucesso() {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Lucas");
        funcionario.setCargo("Estagiário");
        funcionario.setSalario(1500.0);
        Funcionario funcionarioSalvo = funcionarioRepository.save(funcionario);
        Long idGerado = funcionarioSalvo.getId();

        funcionarioRepository.deleteById(idGerado);

        Optional<Funcionario> buscaAposDelete = funcionarioRepository.findById(idGerado);
        assertTrue(buscaAposDelete.isEmpty(), "O funcionário deveria ter sido excluído do banco");
    }
}