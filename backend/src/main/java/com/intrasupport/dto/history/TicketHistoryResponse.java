package com.intrasupport.dto.history;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.enums.TicketActionType;

import java.time.LocalDateTime;

/** FR/EN: DTO immuable pour requetes/reponses API. / Immutable DTO for API requests/responses. */
public record TicketHistoryResponse(
        Long id,
        TicketActionType actionType,
        String oldValue,
        String newValue,
        Long performedById,
        String performedByName,
        LocalDateTime performedAt,
        String comment
) {
}
