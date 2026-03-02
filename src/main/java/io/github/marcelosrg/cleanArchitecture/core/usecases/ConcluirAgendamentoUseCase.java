package io.github.marcelosrg.cleanArchitecture.core.usecases;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;

import java.util.UUID;

public interface ConcluirAgendamentoUseCase {
    Agendamento execute(UUID id);
}
