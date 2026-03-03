package io.github.marcelosrg.cleanArchitecture.infraestructure.mapper;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.enums.StatusAgendamento;
import io.github.marcelosrg.cleanArchitecture.infraestructure.dtos.AgendamentoUpdateRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoUpdateRequestMapper {

    public AgendamentoUpdateRequest toDto(Agendamento agendamento) {
        return new AgendamentoUpdateRequest(
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim()
        );
    }


    public Agendamento merge(AgendamentoUpdateRequest dto, Agendamento agendamento) {
        return new Agendamento(
         agendamento.id(),
         dto.titulo() != null ? dto.titulo() : agendamento.titulo(),
         dto.descricao() != null ? dto.descricao() : agendamento.descricao(),
         dto.dataInicio() != null ? dto.dataInicio() : agendamento.dataInicio(),
         dto.dataFim() != null ? dto.dataFim() : agendamento.dataFim(),
         agendamento.status(),
         agendamento.usuario(),
         agendamento.criadoEm(),
         LocalDateTime.now()
        );
    }


    public Agendamento toEntity(AgendamentoUpdateRequest dto) {
        return new Agendamento(
                null,
                dto.titulo(),
                dto.descricao(),
                dto.dataInicio(),
                dto.dataFim(),
                StatusAgendamento.AGENDADO,
                null,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
}

