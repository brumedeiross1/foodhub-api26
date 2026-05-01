package br.com.foodhub.foodhub_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String login;
    private String senha;

    @Enumerated(EnumType.STRING)
    private UserType tipo;

    private LocalDateTime dataUltimaAlteracao;

    private String endereco;

    @PrePersist
    @PreUpdate
    public void atualizarData() {
        this.dataUltimaAlteracao = LocalDateTime.now();
    }
}

