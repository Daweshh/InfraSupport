package com.intrasupport.dto.auth;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** FR/EN: DTO immuable pour requetes/reponses API. / Immutable DTO for API requests/responses. */
public record LoginRequest(
        @NotBlank @Email String email,
        @NotBlank String password
) {
}
