package org.infnet.crudapp.service;

import org.infnet.crudapp.entity.Funcionario;
import org.infnet.crudapp.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {
    private FuncionarioRepository funcionarioRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    public List<Funcionario> consultarFuncionariosDb() {
        return funcionarioRepository.findAll();
    }

    public Funcionario consultarFuncionarioDb(Long id) {
        return funcionarioRepository.findById(id).get();
    }

    public void inserirFuncionarioDb(Funcionario funcionario) {
        funcionarioRepository.save(funcionario);
    }

    public void editarFuncionarioDb(Funcionario funcionario) { funcionarioRepository.save(funcionario); }

    public void excluirFuncionarioDb(Long id) {
        funcionarioRepository.deleteById(id);
    }
}
