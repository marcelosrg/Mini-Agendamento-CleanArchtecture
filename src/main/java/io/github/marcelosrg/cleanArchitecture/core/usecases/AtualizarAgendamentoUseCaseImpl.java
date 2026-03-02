package io.github.marcelosrg.cleanArchitecture.core.usecases;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.gateway.AgendamentoGateway;

import java.time.LocalDateTime;

public class AtualizarAgendamentoUseCaseImpl implements AtualizarAgendamentoUseCase {

    private final AgendamentoGateway agendamentoGateway;

    public AtualizarAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(Agendamento agendamento) {
       var agendamentoExist = agendamentoGateway.buscarAgendamentoPorId(agendamento.id());

       if(agendamentoExist == null){
           throw new IllegalArgumentException("O agendamento não existe");
       }

       return agendamentoGateway.atualizarAgendamento( new Agendamento(
               agendamentoExist.id(),
               agendamento.titulo(),
               agendamento.descricao(),
               agendamento.dataInicio(),
               agendamento.dataFim(),
               agendamentoExist.status(),
               agendamentoExist.usuario(),
               agendamentoExist.criadoEm(),
               LocalDateTime.now()
       ));
    }
}
