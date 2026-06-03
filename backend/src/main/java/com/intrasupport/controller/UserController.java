package com.intrasupport.controller;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.user.UserCreateRequest;
import com.intrasupport.dto.user.UserResponse;
import com.intrasupport.dto.user.UserUpdateRequest;
import com.intrasupport.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** FR/EN: Expose des endpoints HTTP REST. / Exposes REST HTTP endpoints. */
@RestController
@RequestMapping("/api/users")
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // FR/EN: Endpoint HTTP GET. / HTTP GET endpoint.
    @GetMapping
    public ResponseEntity<List<UserResponse>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    // FR/EN: Endpoint HTTP GET. / HTTP GET endpoint.
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    // FR/EN: Endpoint HTTP POST. / HTTP POST endpoint.
    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(request));
    }

    // FR/EN: Endpoint HTTP PUT. / HTTP PUT endpoint.
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        return ResponseEntity.ok(userService.update(id, request));
    }

    // FR/EN: Endpoint HTTP DELETE. / HTTP DELETE endpoint.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
