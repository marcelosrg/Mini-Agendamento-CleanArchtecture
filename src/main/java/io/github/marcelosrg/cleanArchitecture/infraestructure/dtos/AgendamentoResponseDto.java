package io.github.marcelosrg.cleanArchitecture.infraestructure.dtos;

import io.github.marcelosrg.cleanArchitecture.core.enums.StatusAgendamento;

import java.time.LocalDateTime;
import java.util.UUID;

public record AgendamentoResponseDto (
        UUID id,
        String titulo,
        String descricao,
        LocalDateTime dataInicial,
        LocalDateTime dataFim,
        StatusAgendamento status,
        String usuario,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm
){
}
