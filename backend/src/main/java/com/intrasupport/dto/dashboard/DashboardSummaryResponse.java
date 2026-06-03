package com.intrasupport.dto.dashboard;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import java.util.Map;

/** FR/EN: DTO immuable pour requetes/reponses API. / Immutable DTO for API requests/responses. */
public record DashboardSummaryResponse(
        long totalTickets,
        Map<String, Long> ticketsByStatus,
        Map<String, Long> ticketsByPriority,
        long inProgressTickets,
        long resolvedTickets,
        long myCreatedTickets,
        long myAssignedTickets
) {
}
