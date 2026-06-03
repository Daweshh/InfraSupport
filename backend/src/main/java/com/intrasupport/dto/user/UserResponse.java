package com.intrasupport.dto.user;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.enums.Role;

import java.time.LocalDateTime;

/** FR/EN: DTO immuable pour requetes/reponses API. / Immutable DTO for API requests/responses. */
public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        Role role,
        LocalDateTime createdAt
) {
}
