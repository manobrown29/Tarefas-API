package com.tarefas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O Titulo é Obrigatório")
    private String titulo;

    private String descricao;

    private LocalDateTime dtVencimento;
    private LocalDateTime dtConclusao;

    @NotNull(message = "Por favor insira o status")
    @Enumerated(EnumType.STRING)
    private Status status;
}
