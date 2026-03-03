package io.github.marcelosrg.cleanArchitecture.infraestructure.gateway;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.gateway.AgendamentoGateway;
import io.github.marcelosrg.cleanArchitecture.infraestructure.mapper.AgendamentoEntityMapper;
import io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.repositories.AgendamentoRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AgendamentoRepositoryGateway implements AgendamentoGateway {

    private final AgendamentoRepository agendamentoRepository;
    private final AgendamentoEntityMapper entityMapper;

    public AgendamentoRepositoryGateway(AgendamentoRepository agendamentoRepository,AgendamentoEntityMapper entityMapper) {
        this.agendamentoRepository = agendamentoRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Agendamento criarAgendamento(Agendamento agendamento) {
        return null;
    }

    @Override
    public Agendamento atualizarAgendamento(Agendamento agendamento) {
        return null;
    }

    @Override
    public Agendamento buscarAgendamentoPorId(UUID id) {
        return null;
    }

    @Override
    public Agendamento cancelarAgendamento(UUID id) {
        return null;
    }

    @Override
    public Agendamento concluirAgendamento(UUID id) {
        return null;
    }
}
