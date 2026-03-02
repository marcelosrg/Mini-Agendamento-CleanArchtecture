package io.github.marcelosrg.cleanArchitecture.core.gateway;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;

import java.util.UUID;

public interface AgendamentoGateway {
    Agendamento criarAgendamento(Agendamento agendamento);
    Agendamento atualizarAgendamento(Agendamento agendamento);
    Agendamento atualizarAgendamento(UUID id);
    Agendamento cancelarAgendamento(UUID id);
    Agendamento concluirAgendamento(Agendamento agendamento);

}
