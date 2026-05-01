package br.com.foodhub.foodhub_api.dto;

import br.com.foodhub.foodhub_api.entity.UserType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para cadastro de usuário")
public record CreateUserDTO(

        @Schema(example = "Maria Cliente")
        @NotBlank
        String nome,

        @Schema(example = "maria.cliente@mail.com")
        @NotBlank
        @Email
        String email,

        @Schema(example = "maria_cliente")
        @NotBlank
        String login,

        @Schema(example = "123456", minLength = 6)
        @NotBlank
        @Size(min = 6)
        String senha,

        @Schema(example = "Rua Central, 100")
        @NotBlank
        String endereco,

        @Schema(example = "CLIENTE", allowableValues = {"CLIENTE", "DONO_RESTAURANTE"})
        @NotNull
        UserType tipo
) {}
