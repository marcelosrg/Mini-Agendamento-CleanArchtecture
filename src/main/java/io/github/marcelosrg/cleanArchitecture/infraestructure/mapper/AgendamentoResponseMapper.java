package io.github.marcelosrg.cleanArchitecture.infraestructure.mapper;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.infraestructure.dtos.AgendamentoResponseDto;

import org.springframework.stereotype.Component;

@Component
public class AgendamentoResponseMapper {

    public AgendamentoResponseDto toDto(Agendamento agendamento) {
        return new AgendamentoResponseDto(
                agendamento.id(),
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                agendamento.status(),
                agendamento.usuario(),
                agendamento.criadoEm(),
                agendamento.atualizadoEm()
        );
    }
}
