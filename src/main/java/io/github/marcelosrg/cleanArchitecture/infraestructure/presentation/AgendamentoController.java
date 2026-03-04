package io.github.marcelosrg.cleanArchitecture.infraestructure.presentation;

import io.github.marcelosrg.cleanArchitecture.core.usecases.*;
import io.github.marcelosrg.cleanArchitecture.infraestructure.mapper.AgendamentoCreateMapper;
import io.github.marcelosrg.cleanArchitecture.infraestructure.mapper.AgendamentoResponseMapper;
import io.github.marcelosrg.cleanArchitecture.infraestructure.mapper.AgendamentoUpdateRequestMapper;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/agendamentos")
public class AgendamentoController {

    private final CriarAgendamentoUseCase criarAgendamentoUseCase;
    private final BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase;
    private final AtualizarAgendamentoUseCase atualizarAgendamentoUseCase;
    private final CancelarAgendamentoUseCase cancelarAgendamentoUseCase;
    private final ConcluirAgendamentoUseCase concluirAgendamentoUseCase;
    private final AgendamentoCreateMapper  agendamentoCreateMapper;
    private final AgendamentoResponseMapper agendamentoResponseMapper;
    private final AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper;

    public AgendamentoController(CriarAgendamentoUseCase criarAgendamentoUseCase,
                                 BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase,
                                 AtualizarAgendamentoUseCase atualizarAgendamentoUseCase,
                                 CancelarAgendamentoUseCase cancelarAgendamentoUseCase,
                                 ConcluirAgendamentoUseCase concluirAgendamentoUseCase,
                                 AgendamentoCreateMapper agendamentoCreateMapper,
                                 AgendamentoResponseMapper agendamentoResponseMapper,
                                 AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper) {

        this.criarAgendamentoUseCase = criarAgendamentoUseCase;
        this.buscarAgendamentoPorIdUseCase = buscarAgendamentoPorIdUseCase;
        this.atualizarAgendamentoUseCase = atualizarAgendamentoUseCase;
        this.cancelarAgendamentoUseCase = cancelarAgendamentoUseCase;
        this.concluirAgendamentoUseCase = concluirAgendamentoUseCase;
        this.agendamentoCreateMapper = agendamentoCreateMapper;
        this.agendamentoResponseMapper = agendamentoResponseMapper;
        this.agendamentoUpdateRequestMapper = agendamentoUpdateRequestMapper;
    }
}
