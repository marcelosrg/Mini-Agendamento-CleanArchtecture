package io.github.marcelosrg.cleanArchitecture.core.usecases;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;

public interface AtualizarAgendamentoUseCase {
    Agendamento execute(Agendamento agendamento);
}
