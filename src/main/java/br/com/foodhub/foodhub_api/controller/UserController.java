package br.com.foodhub.foodhub_api.controller;

import br.com.foodhub.foodhub_api.dto.ChangePasswordDTO;
import br.com.foodhub.foodhub_api.dto.CreateUserDTO;
import br.com.foodhub.foodhub_api.dto.LoginDTO;
import br.com.foodhub.foodhub_api.dto.UpdateUserDTO;
import br.com.foodhub.foodhub_api.entity.User;
import br.com.foodhub.foodhub_api.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @Operation(summary = "Criar usuário", description = "Cadastra um novo usuário cliente ou dono de restaurante.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "type": "about:blank",
                                      "title": "Erro de validação",
                                      "status": 400,
                                      "detail": "Um ou mais campos estão inválidos",
                                      "fields": {
                                        "email": "deve ser um endereço de e-mail bem formado",
                                        "senha": "tamanho deve ser entre 6 e 2147483647"
                                      }
                                    }
                                    """))),
            @ApiResponse(responseCode = "409", description = "E-mail já cadastrado",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "type": "about:blank",
                                      "title": "Erro de negócio",
                                      "status": 409,
                                      "detail": "Email já cadastrado"
                                    }
                                    """)))
    })
    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody @Valid CreateUserDTO dto) {
        service.create(dto);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Buscar usuários por nome", description = "Retorna usuários cujo nome contenha o valor informado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso")
    })
    @GetMapping
    public ResponseEntity<List<User>> buscar(@RequestParam String nome) {
        return ResponseEntity.ok(service.buscar(nome));
    }

    @Operation(summary = "Atualizar usuário", description = "Atualiza dados cadastrais do usuário. Este endpoint não altera senha.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usuário atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "type": "about:blank",
                                      "title": "Não encontrado",
                                      "status": 404,
                                      "detail": "Usuário não encontrado"
                                    }
                                    """)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid UpdateUserDTO dto) {
        service.atualizar(id, dto);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Trocar senha", description = "Troca a senha do usuário em endpoint exclusivo para senha.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Senha alterada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Senha atual inválida",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "type": "about:blank",
                                      "title": "Erro de negócio",
                                      "status": 409,
                                      "detail": "Senha atual inválida"
                                    }
                                    """)))
    })
    @PatchMapping("/{id}/senha")
    public ResponseEntity<Void> trocarSenha(
            @PathVariable Long id,
            @RequestBody @Valid ChangePasswordDTO dto) {
        service.trocarSenha(id, dto);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Validar login", description = "Valida se login e senha correspondem a um usuário cadastrado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resultado da validação de login",
                    content = @Content(schema = @Schema(implementation = Boolean.class),
                            examples = @ExampleObject(value = "true"))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping("/login")
    public ResponseEntity<Boolean> login(@RequestBody @Valid LoginDTO dto) {
        return ResponseEntity.ok(service.login(dto));
    }

    @Operation(summary = "Excluir usuário", description = "Remove um usuário pelo identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usuário excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
