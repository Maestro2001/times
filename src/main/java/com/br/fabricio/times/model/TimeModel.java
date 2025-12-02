package com.br.fabricio.times.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "times")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TimeModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", length = 100, nullable = false)
    private String nome;

    @Column(name = "cidade", length = 50)
    private String cidade;

    // Relacionamento 1:N (Um Time tem Muitos Jogadores)
    // Mapeado pelo campo 'time' na classe JogadorModel
    @OneToMany(mappedBy = "time", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JogadorModel> jogadores;

}