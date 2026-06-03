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
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** FR/EN: DTO immuable pour requetes/reponses API. / Immutable DTO for API requests/responses. */
public record TicketUpdateRequest(
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 5000) String description,
        @NotNull TicketCategory category,
        @NotNull TicketPriority priority,
        @NotNull TicketStatus status,
        Long assignedToId,
        @Size(max = 3000) String internalComment
) {
}
