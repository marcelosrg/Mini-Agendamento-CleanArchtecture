package io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.repositories;

import io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.entities.AgendamentoEntity;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public interface AgendamentoRepository extends JpaRepository<AgendamentoEntity, UUID> {

    @Query("""
        SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END
            FROM AgendamentoEntity a 
            WHERE a.usuario =:usuario
                AND a.status = io.github.marcelosrg.cleanArchitecture.core.enums.StatusAgendamento.AGENDADO
                AND (a.dataInicio < :fim AND a.dataFim > :inicio)
                AND (:ignoreId is NULL OR a.id <> :ignoreId)   
    """)

    boolean existsConflito(@Param("usuario") String usuario,
                           @Param("inicio") LocalDateTime inicio,
                           @Param("fim")LocalDateTime fim,
                           @Param("ignoredId") UUID ignoreId);
}
