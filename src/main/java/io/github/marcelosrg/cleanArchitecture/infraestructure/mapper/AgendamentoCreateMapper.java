package io.github.marcelosrg.cleanArchitecture.infraestructure.mapper;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.enums.StatusAgendamento;
import io.github.marcelosrg.cleanArchitecture.infraestructure.dtos.AgendamentoCreateRequestDto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoCreateMapper {
    public AgendamentoCreateRequestDto toDto(Agendamento agendamento) {
        return new AgendamentoCreateRequestDto(
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                agendamento.usuario()
        );
    }


    public Agendamento toEntity(AgendamentoCreateRequestDto dto) {
        return new Agendamento(
                null,
                dto.titulo(),
                dto.descricao(),
                dto.dataInicio(),
                dto.dataFim(),
                StatusAgendamento.AGENDADO,
                dto.usuario(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
}
