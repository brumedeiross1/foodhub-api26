package br.com.foodhub.foodhub_api.repository;

import br.com.foodhub.foodhub_api.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    Optional<User> findById(Long id);

    List<User> findByNome(String nome);

    Optional<User> findByEmail(String email);

    Optional<User> findByLogin(String login);

    void save(User user);

    void update(User user, Long id);

    void updateSenha(Long id, String novaSenha);

    void delete(Long id);
}
