package com.example.backend.controller;

import com.example.backend.model.Tarefa;
import com.example.backend.repository.TarefaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*") // Libera o acesso para o Frontend (React)
public class TarefaController {

    private final TarefaRepository repository;

    // Injeção de dependência via construtor
    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // 1. LISTAR (Read) - Retorna todas as tarefas
    @GetMapping
    public List<Tarefa> listarTodas() {
        return repository.findAll();
    }

    // 2. CRIAR (Create) - Salva uma nova tarefa no banco
    @PostMapping
    public Tarefa criar(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    // 3. ATUALIZAR (Update) - Serve para editar dados ou marcar como concluída
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        return repository.findById(id).map(tarefa -> {
            // Atualiza os campos com os dados que vieram do Frontend
            tarefa.setTitulo(tarefaAtualizada.getTitulo());
            tarefa.setDescricao(tarefaAtualizada.getDescricao());
            tarefa.setDataPrazo(tarefaAtualizada.getDataPrazo());
            tarefa.setConcluida(tarefaAtualizada.getConcluida());
            tarefa.setCategoria(tarefaAtualizada.getCategoria());
            return repository.save(tarefa);
        }).orElse(null);
    }

    // 4. DELETAR (Delete) - Remove a tarefa pelo ID
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}