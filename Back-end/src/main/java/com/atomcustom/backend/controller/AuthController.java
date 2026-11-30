package com.atomcustom.backend.controller;

import com.atomcustom.backend.dto.LoginRequest;
import com.atomcustom.backend.dto.LoginResponse;
import com.atomcustom.backend.model.Usuario;
import com.atomcustom.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/registrar")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario registrar(@Valid @RequestBody Usuario usuario) {
        return authService.cadastrar(usuario);
    }
}
