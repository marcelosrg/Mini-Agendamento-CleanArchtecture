package io.github.marcelosrg.cleanArchitecture.core.gateway;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;

import java.time.LocalDateTime;
import java.util.UUID;

public interface AgendamentoGateway {
    Agendamento criarAgendamento(Agendamento agendamento);
    Agendamento atualizarAgendamento(Agendamento agendamento);
    Agendamento buscarAgendamentoPorId(UUID id);
    Agendamento cancelarAgendamento(UUID id);
    Agendamento concluirAgendamento(UUID id);
    boolean existeConflito(String usuario, LocalDateTime inicio, LocalDateTime fim, UUID ignoreId);

}
