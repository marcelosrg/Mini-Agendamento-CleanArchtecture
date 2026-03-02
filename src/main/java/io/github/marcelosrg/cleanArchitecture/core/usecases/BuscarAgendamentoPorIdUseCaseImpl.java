package io.github.marcelosrg.cleanArchitecture.core.usecases;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.gateway.AgendamentoGateway;

import java.util.UUID;

public class BuscarAgendamentoPorIdUseCaseImpl implements BuscarAgendamentoPorIdUseCase {

    private final AgendamentoGateway agendamentoGateway;

    public BuscarAgendamentoPorIdUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(UUID id) {
        var agendamento = agendamentoGateway.buscarAgendamentoPorId(id);

        if(agendamento == null){
            throw new IllegalArgumentException("Agendamento não encontrado");
        }

        return agendamento;
    }
}
