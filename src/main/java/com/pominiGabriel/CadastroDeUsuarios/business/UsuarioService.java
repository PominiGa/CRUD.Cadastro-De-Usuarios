package com.pominiGabriel.CadastroDeUsuarios.business;

import com.pominiGabriel.CadastroDeUsuarios.infrastructure.entitys.Usuario;
import com.pominiGabriel.CadastroDeUsuarios.infrastructure.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public void salvarUsuario(Usuario usuario){
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public void deletarUsuarioPorEmail(String email) {
        repository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorEmail(String email, Usuario usuario){
        Usuario usuarioEntity = buscarUsuarioEmail(email);

        Usuario usuarioAtualizado = Usuario.builder()
                .id(usuarioEntity.getId())
                .email(email)
                .nome(
                        usuario.getNome() != null
                                ? usuario.getNome()
                                : usuarioEntity.getNome()
                )
                .senha(
                        usuario.getSenha() != null
                                ? passwordEncoder.encode(usuario.getSenha())
                                : usuarioEntity.getSenha()
                )
                .build();

        repository.saveAndFlush(usuarioAtualizado);
    }
}
