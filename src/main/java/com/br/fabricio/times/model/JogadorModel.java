package com.br.fabricio.times.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "jogadores")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JogadorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", length = 100, nullable = false)
    private String nome;

    @Column(name = "posicao", length = 50)
    private String posicao;

    @Column(name = "numero_camisa")
    private Integer numeroCamisa;

    @ManyToOne
    @JoinColumn(name = "time_id", nullable = false)
    private TimeModel time;
}