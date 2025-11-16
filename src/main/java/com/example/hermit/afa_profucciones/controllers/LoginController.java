package com.example.hermit.afa_profucciones.controllers;



import com.example.hermit.afa_profucciones.dto.LoginRequest_dto;
import com.example.hermit.afa_profucciones.dto.LoginResponse_dto;
import com.example.hermit.afa_profucciones.dto.LoginResponse_dto.MenuItem;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class LoginController {

    @PostMapping("/login")
    public ResponseEntity<LoginResponse_dto> login(@Valid @RequestBody LoginRequest_dto request) {

        // usuario/clave fake
        String USER_FAKE = "marlon";
        String PASS_FAKE = "123456";

        if (USER_FAKE.equals(request.getUsername()) &&
                PASS_FAKE.equals(request.getPassword())) {

            List<MenuItem> menu = Arrays.asList(
                    new MenuItem("dashboard", "Dashboard"),
                    new MenuItem("profile", "Perfil"),
                    new MenuItem("settings", "Configuración")
            );

            LoginResponse_dto response = new LoginResponse_dto(
                    true,
                    "Login exitoso (fake)",
                    "fake-token-123",
                    menu
            );

            return ResponseEntity.ok(response);
        } else {
            LoginResponse_dto response = new LoginResponse_dto(
                    false,
                    "Credenciales inválidas",
                    "",
                    null
            );

            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
        }
    }
}
