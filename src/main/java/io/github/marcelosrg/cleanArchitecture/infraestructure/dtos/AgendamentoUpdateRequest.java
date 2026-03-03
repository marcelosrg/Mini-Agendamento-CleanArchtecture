package io.github.marcelosrg.cleanArchitecture.infraestructure.dtos;

import java.time.LocalDateTime;

public record AgendamentoUpdateRequest(
        String titulo,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim
) {
}
