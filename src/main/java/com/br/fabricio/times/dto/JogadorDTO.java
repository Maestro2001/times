package com.br.fabricio.times.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JogadorDTO {

    private Long id;

    @NotBlank(message = "O nome do jogador é obrigatório.")
    private String nome;

    @NotBlank(message = "A posição é obrigatória.")
    private String posicao;

    @NotNull(message = "O número da camisa é obrigatório.")
    private Integer numeroCamisa;

    @NotNull(message = "O Time deve ser selecionado.")
    private Long timeId;
}