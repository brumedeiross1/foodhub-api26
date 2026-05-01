package br.com.foodhub.foodhub_api.service;

import br.com.foodhub.foodhub_api.controller.handlers.BusinessException;
import br.com.foodhub.foodhub_api.controller.handlers.NotFoundException;
import br.com.foodhub.foodhub_api.dto.ChangePasswordDTO;
import br.com.foodhub.foodhub_api.dto.CreateUserDTO;
import br.com.foodhub.foodhub_api.dto.LoginDTO;
import br.com.foodhub.foodhub_api.dto.UpdateUserDTO;
import br.com.foodhub.foodhub_api.entity.User;
import br.com.foodhub.foodhub_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordService passwordService;

    public UserService(UserRepository repository, PasswordService passwordService) {
        this.repository = repository;
        this.passwordService = passwordService;
    }

    public void create(CreateUserDTO dto) {

        repository.findByEmail(dto.email())
                .ifPresent(u -> {
                    throw new BusinessException("Email já cadastrado");
                });

        User user = new User();
        user.setNome(dto.nome());
        user.setEmail(dto.email());
        user.setLogin(dto.login());
        user.setSenha(passwordService.encode(dto.senha()));
        user.setEndereco(dto.endereco());
        user.setTipo(dto.tipo());

        repository.save(user);
    }

    public List<User> buscar(String nome) {
        return repository.findByNome(nome);
    }

    public void atualizar(Long id, UpdateUserDTO dto) {
        repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        User user = new User();
        user.setNome(dto.nome());
        user.setEndereco(dto.endereco());

        repository.update(user, id);
    }

    public void trocarSenha(Long id, ChangePasswordDTO dto) {

        User user = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        if (!passwordService.matches(dto.senhaAtual(), user.getSenha())) {
            throw new BusinessException("Senha atual inválida");
        }

        repository.updateSenha(id, passwordService.encode(dto.novaSenha()));
    }

    public boolean login(LoginDTO dto) {
        return repository.findByLogin(dto.login())
                .map(user -> passwordService.matches(dto.senha(), user.getSenha()))
                .orElse(false);
    }

    public void delete(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        repository.delete(id);
    }
}
