package io.github.marcelosrg.cleanArchitecture.infraestructure.gateway;

import io.github.marcelosrg.cleanArchitecture.core.entities.Agendamento;
import io.github.marcelosrg.cleanArchitecture.core.enums.StatusAgendamento;
import io.github.marcelosrg.cleanArchitecture.core.gateway.AgendamentoGateway;
import io.github.marcelosrg.cleanArchitecture.infraestructure.mapper.AgendamentoEntityMapper;
import io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.entities.AgendamentoEntity;
import io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.repositories.AgendamentoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class AgendamentoRepositoryGateway implements AgendamentoGateway {

    private final AgendamentoRepository agendamentoRepository;
    private final AgendamentoEntityMapper entityMapper;

    public AgendamentoRepositoryGateway(AgendamentoRepository agendamentoRepository,AgendamentoEntityMapper entityMapper) {
        this.agendamentoRepository = agendamentoRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Agendamento criarAgendamento(Agendamento agendamento) {

        validarIntervalo(agendamento.dataInicio(), agendamento.dataFim());
        checarConflito(agendamento.usuario(), agendamento.dataInicio(), agendamento.dataFim(), agendamento.id());

        AgendamentoEntity agendamentoEntity = agendamentoRepository.save(entityMapper.toEntity(agendamento));

        return entityMapper.toDomain(agendamentoEntity);
    }

    @Override
    public Agendamento atualizarAgendamento(Agendamento agendamento) {
        return entityMapper.toDomain(agendamentoRepository.save(entityMapper.toEntity(agendamento)));
    }

    @Override
    public Agendamento buscarAgendamentoPorId(UUID id) {
        return agendamentoRepository.findById(id).map(entityMapper::toDomain).orElse(null);
    }

    @Override
    public Agendamento cancelarAgendamento(UUID id) {

        var existente  = agendamentoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado"));
        existente.setStatus(StatusAgendamento.CANCELADO);
        existente.setAtualizadoEm(LocalDateTime.now());
        return entityMapper.toDomain(existente);
    }

    @Override
    public Agendamento concluirAgendamento(UUID id) {

        var existente  = agendamentoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado"));
        existente.setStatus(StatusAgendamento.CONCLUIDO);
        existente.setAtualizadoEm(LocalDateTime.now());
        return entityMapper.toDomain(existente);
    }


    private void validarIntervalo(LocalDateTime dataInicio, LocalDateTime dataFim) {
        if(dataInicio == null || dataFim == null || dataInicio.isBefore(dataFim)) {
            throw new IllegalArgumentException("Intervalo inválido");

        }
    }

    private void checarConflito(String usuario, LocalDateTime dataInicio, LocalDateTime dataFim, UUID ignoreId) {

        boolean conflito = agendamentoRepository.existsConflito(usuario, dataInicio, dataFim, ignoreId);
        if(conflito) {
            throw new IllegalArgumentException("Conflito de agenda!");
        }

    }


}
