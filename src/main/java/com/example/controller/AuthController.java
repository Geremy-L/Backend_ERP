package com.example.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.model.Usuario;
import com.example.repository.UsuarioRepository;
import com.example.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        Optional<Usuario> usuario =
                usuarioRepository.findByNombreUsuario(request.getNombreUsuario());

        if (usuario.isPresent() &&
            passwordEncoder.matches(request.getPassword(), usuario.get().getPassword())) {

            String token = jwtUtil.generateToken(request.getNombreUsuario());

            return new LoginResponse(token);
        }

        throw new RuntimeException("Usuario o contraseña incorrectos");
    }
}