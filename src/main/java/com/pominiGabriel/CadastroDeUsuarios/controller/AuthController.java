package com.pominiGabriel.CadastroDeUsuarios.controller;

import com.pominiGabriel.CadastroDeUsuarios.business.UsuarioService;
import com.pominiGabriel.CadastroDeUsuarios.dto.LoginDTO;
import com.pominiGabriel.CadastroDeUsuarios.dto.LoginResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginDTO dto
            ) {
        String token = usuarioService.login(dto);
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }
}
