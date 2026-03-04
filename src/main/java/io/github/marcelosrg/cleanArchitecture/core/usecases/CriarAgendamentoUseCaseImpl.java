package io.github.marcelosrg.cleanArchitecture.core.usecases;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.gateway.AgendamentoGateway;

import java.time.LocalDateTime;
import java.util.UUID;

public class CriarAgendamentoUseCaseImpl implements CriarAgendamentoUseCase {

    private final AgendamentoGateway agendamentoGateway;

    public CriarAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway) {


        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(Agendamento agendamento) {


        validarIntervalo(agendamento.dataInicio(), agendamento.dataFim());
        checarConflito(agendamento.usuario(), agendamento.dataInicio(), agendamento.dataFim(), agendamento.id());
        return agendamentoGateway.criarAgendamento(agendamento);
    }

    private void validarIntervalo(LocalDateTime dataInicio, LocalDateTime dataFim) {
        if(dataInicio == null || dataFim == null || dataInicio.isBefore(dataFim)) {
            throw new IllegalArgumentException("Intervalo inválido");

        }
    }

    private void  checarConflito(String usuario, LocalDateTime dataInicio, LocalDateTime dataFim, UUID ignoreId) {

        if (agendamentoGateway.existeConflito(usuario, inicio, fim, ignoreId)) {
            throw new IllegalArgumentException("Conflito de agenda!");
        }

    }
}
