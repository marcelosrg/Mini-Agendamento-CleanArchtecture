package io.github.marcelosrg.cleanArchitecture.infraestructure.persistence.entities;


import io.github.marcelosrg.cleanArchitecture.core.enums.StatusAgendamento;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name ="AGENDAMENTO")
public class AgendamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="ID")
    private UUID id;

    @Column(name= "TITULO")
    private String titulo;

    @Column(name="DESCRICAO")
    private String descricao;

    @Column(name="dataInicio")
    private LocalDateTime dataInicio;

    @Column(name="DataFim")
    private LocalDateTime dataFim;

    @Column(name= "STATUS")
    StatusAgendamento status;

    @Column(name="USUARIO")
    private String usuario;

    @Column(name="CRIADOEM")
    private LocalDateTime criadoEm;

    @Column(name="ATUALIZADODOEM")
    private LocalDateTime atualizadoEm;






}
