package io.github.marcelosrg.cleanArchitecture.core.usecases;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;

import java.util.UUID;

public interface CancelarAgendamentoUseCase {
    Agendamento execute(UUID id);
}
