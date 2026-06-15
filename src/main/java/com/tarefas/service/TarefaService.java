package com.tarefas.service;

import com.tarefas.model.Status;
import com.tarefas.model.Tarefa;
import com.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TarefaService {
    @Autowired
    private TarefaRepository tarefaRepository;

    public List<Tarefa> listarTodas(){
        return tarefaRepository.findAll();
    }

    public Tarefa criarTarefa(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    public Tarefa atualizar(Long id,Tarefa tarefa){
        Tarefa tarefaExist= tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));
        tarefaExist.setTitulo(tarefa.getTitulo());
        tarefaExist.setDescricao(tarefa.getDescricao());
        tarefaExist.setDtConclusao(tarefa.getDtConclusao());
        tarefaExist.setDtVencimento(tarefa.getDtVencimento());
        tarefaExist.setStatus(tarefa.getStatus());

        return tarefaRepository.save(tarefaExist);
    }

    public Tarefa buscarTarefaId (Long id){
        return tarefaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tarefa não encontrada! pelo id"));

    }

    public void deletar (Long id){
        tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));

        tarefaRepository.deleteById(id);
    }

    public Tarefa concluirTarefa(Long id){
        Tarefa tarefa = buscarTarefaId(id); //procura tarefa

        tarefa.setStatus(Status.CONCLUIDO);
        return tarefaRepository.save(tarefa);

    }

    public Tarefa reabrirTarefa(Long id){
        Tarefa tarefa = buscarTarefaId(id);

        if (tarefa.getStatus().equals(Status.PENDENTE)){
            throw new RuntimeException("Não é possível reabrir uma tarefa PENDENTE");
        }

        tarefa.setStatus(Status.REABERTA);
        return tarefaRepository.save(tarefa);
    }
}

