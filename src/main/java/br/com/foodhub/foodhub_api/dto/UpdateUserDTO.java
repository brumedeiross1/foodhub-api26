package br.com.foodhub.foodhub_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Dados cadastrais atualizáveis do usuário")
public record UpdateUserDTO(
        @Schema(example = "Bruno Atualizado")
        @NotBlank String nome,

        @Schema(example = "Rua Nova, 123")
        @NotBlank String endereco
) {}
