package io.github.marcelosrg.cleanArchitecture.infraestructure.beans;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.gateway.AgendamentoGateway;
import io.github.marcelosrg.cleanArchitecture.core.usecases.*;
import io.github.marcelosrg.cleanArchitecture.infraestructure.gateway.AgendamentoRepositoryGateway;
import io.github.marcelosrg.cleanArchitecture.infraestructure.mapper.AgendamentoEntityMapper;
import io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.entities.AgendamentoEntity;
import io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.repositories.AgendamentoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CriarAgendamentoUseCase criarAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new CriarAgendamentoUseCaseImpl(agendamentoGateway);
    }


    @Bean
    public BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase(AgendamentoGateway agendamentoGateway) {
        return new BuscarAgendamentoPorIdUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public AtualizarAgendamentoUseCase atualizarAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new AtualizarAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public CancelarAgendamentoUseCase cancelarAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new CancelarAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public ConcluirAgendamentoUseCase concluirAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new ConcluirAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public AgendamentoGateway agendamentoGateway(
            AgendamentoRepository repository,
            AgendamentoEntityMapper mapper
    ) {
        return new AgendamentoRepositoryGateway(repository, mapper);
    }
}
