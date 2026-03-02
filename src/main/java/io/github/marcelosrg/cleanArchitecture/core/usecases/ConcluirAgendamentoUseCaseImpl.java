package io.github.marcelosrg.cleanArchitecture.core.usecases;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.gateway.AgendamentoGateway;

import java.util.UUID;

public class ConcluirAgendamentoUseCaseImpl implements CancelarAgendamentoUseCase {

    private final AgendamentoGateway agendamentoGateway;

    public ConcluirAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(UUID id) {
       if(agendamentoGateway.buscarAgendamentoPorId(id) == null){
           throw new IllegalArgumentException("Agendamento não encontrado");
       }

       return agendamentoGateway.concluirAgendamento(id);
    }
}
