package com.api.GerenciadorTeste.controller;

import com.api.GerenciadorTeste.model.Tarefa;
import com.api.GerenciadorTeste.repository.TarefaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // LISTAR TAREFAS
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tarefas", repository.findAll());
        return "tarefas";
    }

    // ADICIONAR TAREFA
    @PostMapping("/adicionar")
    public String adicionar(@RequestParam String descricao,
                            @RequestParam String prioridade) {

        Tarefa tarefa = new Tarefa();
        tarefa.setDescricao(descricao);
        tarefa.setPrioridade(prioridade);

        repository.save(tarefa);

        return "redirect:/tarefas";
    }

    // DELETAR TAREFA (ao clicar e apertar botão)
    @PostMapping("/deletar")
    public String deletar(@RequestParam Long id) {

        repository.deleteById(id);

        return "redirect:/tarefas";
    }
}
