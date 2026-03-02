package io.github.marcelosrg.cleanArchitecture.core.entities;

import io.github.marcelosrg.cleanArchitecture.core.enums.StatusAgendamento;

import java.time.LocalDateTime;
import java.util.UUID;

public record Agendamento(
        UUID id,
        String titulo,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        StatusAgendamento status,
        String usuario,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm
) {}
