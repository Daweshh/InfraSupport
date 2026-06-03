package com.intrasupport.controller;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.auth.LoginRequest;
import com.intrasupport.dto.auth.LoginResponse;
import com.intrasupport.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/** FR/EN: Expose des endpoints HTTP REST. / Exposes REST HTTP endpoints. */
@RestController
@RequestMapping("/api/auth")
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // FR/EN: Endpoint HTTP POST. / HTTP POST endpoint.
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
