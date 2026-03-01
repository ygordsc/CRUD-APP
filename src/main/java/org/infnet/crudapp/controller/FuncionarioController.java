package org.infnet.crudapp.controller;

import org.infnet.crudapp.entity.Funcionario;
import org.infnet.crudapp.service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @GetMapping("/busca")
    public Map<String, Object> consultarFuncionario(@RequestParam Long id) {

        Funcionario funcionario = funcionarioService.consultarFuncionarioDb(id);

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("funcionario", funcionario);
        resposta.put("status", "sucesso");

        return resposta;
    }

    @GetMapping("/consulta")
    public Map<String, Object> consultarFuncionarios() {

        List<Funcionario> funcionarios = funcionarioService.consultarFuncionariosDb();

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("funcionarios", funcionarios);
        resposta.put("status", "sucesso");

        return resposta;
    }

    @PostMapping ("/adicionar")
    public Map<String, Object> adicionarFuncionario(@RequestBody Funcionario novoFuncionario) {

        funcionarioService.inserirFuncionarioDb(novoFuncionario);

        return Map.of("status", "sucesso", "mensagem", "Funcionário salvo!");
    }

    @DeleteMapping("/excluir/{id}")
    public Map<String, Object> excluirFuncionario(@PathVariable Long id) {

        funcionarioService.excluirFuncionarioDb(id);

        return Map.of("status", "sucesso", "mensagem", "Funcionário excluído!");
    }

    @PutMapping ("/editar/{id}")
    public Map<String, Object> editarFuncionario(@PathVariable Long id, @RequestBody Funcionario funcionarioEditado) {

        funcionarioEditado.setId(id);

        funcionarioService.editarFuncionarioDb(funcionarioEditado);

        return Map.of("status", "sucesso", "mensagem", "Funcionário atualizado!");
    }
}