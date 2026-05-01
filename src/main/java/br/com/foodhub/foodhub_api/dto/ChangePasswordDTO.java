package br.com.foodhub.foodhub_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para troca de senha")
public record ChangePasswordDTO(
        @Schema(example = "123456")
        @NotBlank String senhaAtual,

        @Schema(example = "1234567", minLength = 6)
        @NotBlank
        @Size(min = 6)
        String novaSenha
) {}
