package com.intrasupport.exception;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import java.time.LocalDateTime;
import java.util.Map;

/** FR/EN: DTO immuable pour requetes/reponses API. / Immutable DTO for API requests/responses. */
public record ApiError(
        int status,
        String error,
        String message,
        LocalDateTime timestamp,
        Map<String, String> validationErrors
) {
}
