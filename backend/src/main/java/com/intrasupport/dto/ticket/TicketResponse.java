package com.intrasupport.dto.ticket;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.enums.TicketCategory;
import com.intrasupport.enums.TicketPriority;
import com.intrasupport.enums.TicketStatus;

import java.time.LocalDateTime;

/** FR/EN: DTO immuable pour requetes/reponses API. / Immutable DTO for API requests/responses. */
public record TicketResponse(
        Long id,
        String title,
        String description,
        TicketCategory category,
        TicketPriority priority,
        TicketStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        Long creatorId,
        String creatorName,
        Long assignedToId,
        String assignedToName,
        String internalComment
) {
}
