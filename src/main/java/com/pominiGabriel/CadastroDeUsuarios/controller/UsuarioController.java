package com.pominiGabriel.CadastroDeUsuarios.controller;

import com.pominiGabriel.CadastroDeUsuarios.business.UsuarioService;
import com.pominiGabriel.CadastroDeUsuarios.dto.AlterarSenhaDTO;
import com.pominiGabriel.CadastroDeUsuarios.dto.UsuarioCreateDTO;
import com.pominiGabriel.CadastroDeUsuarios.dto.UsuarioResponseDTO;
import com.pominiGabriel.CadastroDeUsuarios.dto.UsuarioUpdateDTO;
import com.pominiGabriel.CadastroDeUsuarios.infrastructure.entitys.Usuario;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(
            @Valid @RequestBody UsuarioCreateDTO dto
    ) {
        usuarioService.salvarUsuario(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<UsuarioResponseDTO> buscarUsuarioPorEmail(
            @RequestParam String email
    ) {
        Usuario usuario = usuarioService.buscarUsuarioEmail(email);

        UsuarioResponseDTO response = new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getEmail(),
                usuario.getNome()
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(
            @RequestParam String email
    ) {
        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorEmail(
            @RequestParam String email,
            @Valid @RequestBody UsuarioUpdateDTO dto
    ) {
        usuarioService.atualizarUsuarioPorEmail(email, dto);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/senha")
    public ResponseEntity<Void> alterarSenha(
            @RequestParam String email,
            @Valid @RequestBody AlterarSenhaDTO dto
            ) {
        usuarioService.alterarSenha(email,dto);
        return ResponseEntity.noContent().build();
    }
}