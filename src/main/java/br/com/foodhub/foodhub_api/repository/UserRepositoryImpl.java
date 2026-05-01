package br.com.foodhub.foodhub_api.repository;

import br.com.foodhub.foodhub_api.entity.User;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final JdbcClient jdbcClient;

    public UserRepositoryImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<User> findById(Long id) {
        return this.jdbcClient
                .sql("SELECT * FROM users WHERE id = :id")
                .param("id", id)
                .query(User.class)
                .optional();
    }

    @Override
    public List<User> findByNome(String nome) {
        return jdbcClient.sql("SELECT * FROM users WHERE LOWER(nome) LIKE LOWER(:nome)")
                .param("nome", "%" + nome + "%")
                .query(User.class)
                .list();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jdbcClient.sql("SELECT * FROM users WHERE email = :email")
                .param("email", email)
                .query(User.class)
                .optional();
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return jdbcClient.sql("SELECT * FROM users WHERE login = :login")
                .param("login", login)
                .query(User.class)
                .optional();
    }

    @Override
    public void save(User user) {
        jdbcClient.sql("""
                        INSERT INTO users (nome, email, login, senha, endereco, tipo, data_ultima_alteracao)
                        VALUES (:nome, :email, :login, :senha, :endereco, :tipo, :data)
                        """)
                .param("nome", user.getNome())
                .param("email", user.getEmail())
                .param("login", user.getLogin())
                .param("senha", user.getSenha())
                .param("endereco", user.getEndereco())
                .param("tipo", user.getTipo().name())
                .param("data", LocalDateTime.now())
                .update();
    }

    @Override
    public void update(User user, Long id) {
        jdbcClient.sql("""
                        UPDATE users SET nome = :nome,
                        endereco = :endereco,
                        data_ultima_alteracao = :data
                        WHERE id = :id
                        """)
                .param("id", id)
                .param("nome", user.getNome())
                .param("endereco", user.getEndereco())
                .param("data", LocalDateTime.now())
                .update();
    }

    @Override
    public void updateSenha(Long id, String novaSenha) {
        jdbcClient.sql("""
                        UPDATE users SET senha = :senha,
                        data_ultima_alteracao = :data
                        WHERE id = :id
                        """)
                .param("id", id)
                .param("senha", novaSenha)
                .param("data", LocalDateTime.now())
                .update();
    }

    @Override
    public void delete(Long id) {
        jdbcClient.sql("DELETE FROM users WHERE id = :id")
                .param("id", id)
                .update();
    }
}
