package br.com.foodhub.foodhub_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Dados para validação de login")
public record LoginDTO(
        @Schema(example = "bms1234")
        @NotBlank String login,

        @Schema(example = "123456")
        @NotBlank String senha
) {}
