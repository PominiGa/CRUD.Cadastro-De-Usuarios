package com.pominiGabriel.CadastroDeUsuarios.business;

import com.pominiGabriel.CadastroDeUsuarios.dto.AlterarSenhaDTO;
import com.pominiGabriel.CadastroDeUsuarios.dto.LoginDTO;
import com.pominiGabriel.CadastroDeUsuarios.dto.UsuarioCreateDTO;
import com.pominiGabriel.CadastroDeUsuarios.dto.UsuarioUpdateDTO;
import com.pominiGabriel.CadastroDeUsuarios.infrastructure.entitys.Usuario;
import com.pominiGabriel.CadastroDeUsuarios.infrastructure.repository.UsuarioRepository;
import com.pominiGabriel.CadastroDeUsuarios.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public void salvarUsuario(UsuarioCreateDTO dto) {
        Usuario usuario = Usuario.builder()
                .email(dto.getEmail())
                .nome(dto.getNome())
                .senha(passwordEncoder.encode(dto.getSenha()))
                .build();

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

    public void atualizarUsuarioPorEmail(String email, @Valid UsuarioUpdateDTO usuario){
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

    public void alterarSenha(String email, @Valid AlterarSenhaDTO dto) {
        Usuario usuario = buscarUsuarioEmail(email);

        boolean senhaCorreta = passwordEncoder.matches(
                dto.getSenhaAtual(),usuario.getSenha()
        );

        if (!senhaCorreta) {
            throw new RuntimeException("Senha atual inválida");
        }

        usuario.setSenha(passwordEncoder.encode(dto.getNovaSenha()));
        repository.saveAndFlush(usuario);
    }

    public String login(@Valid LoginDTO dto) {
        Usuario usuario = repository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Email ou senha inválidos"));

        if (!passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("Email ou senha inválidos");
        }

        return jwtService.gerarToken(usuario.getEmail());
    }
}
