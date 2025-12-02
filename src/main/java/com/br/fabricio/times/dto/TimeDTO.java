package com.br.fabricio.times.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TimeDTO {

    private Long id; // Necessário para operações de edição (Update)

    @NotBlank(message = "O nome do time é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    private String nome;

    @NotBlank(message = "A cidade é obrigatória.")
    private String cidade;

    // Você pode adicionar mais campos conforme a sua entidade TimeModel
}