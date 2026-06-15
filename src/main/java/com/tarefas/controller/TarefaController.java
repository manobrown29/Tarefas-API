package com.tarefas.controller;

import com.tarefas.model.Status;
import com.tarefas.model.Tarefa;
import com.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    @Autowired
    private TarefaService tarefaService;

    @GetMapping
    public List<Tarefa> listarTodas() {
        return tarefaService.listarTodas();
    }

    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@Valid @RequestBody Tarefa tarefa) {
        tarefa.setStatus(Status.PENDENTE);
        Tarefa salvo = tarefaService.criarTarefa(tarefa);
        return ResponseEntity.status(201).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@Valid @PathVariable Long id, @RequestBody Tarefa tarefa){
        Tarefa atualizado = tarefaService.atualizar(id, tarefa);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        tarefaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaId (@PathVariable Long id){
        return ResponseEntity.ok(tarefaService.buscarTarefaId(id));
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<Tarefa> TarefaConcluido (@PathVariable Long id){
        return ResponseEntity.ok(tarefaService.concluirTarefa(id));
    }

    @PatchMapping("/{id}/reabrir")
    public ResponseEntity<Tarefa> TarefaReabrir (@PathVariable Long id){
        return ResponseEntity.ok(tarefaService.reabrirTarefa(id));
    }
}
