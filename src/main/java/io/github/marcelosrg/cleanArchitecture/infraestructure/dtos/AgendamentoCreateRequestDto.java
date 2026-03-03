package io.github.marcelosrg.cleanArchitecture.infraestructure.dtos;

import java.time.LocalDateTime;

public record AgendamentoCreateRequestDto(
        String titulo,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        String usuario
) {
}
