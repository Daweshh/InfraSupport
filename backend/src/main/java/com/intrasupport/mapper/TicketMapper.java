package com.intrasupport.mapper;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.history.TicketHistoryResponse;
import com.intrasupport.dto.ticket.TicketResponse;
import com.intrasupport.entity.Ticket;
import com.intrasupport.entity.TicketHistory;
import org.springframework.stereotype.Component;

@Component
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class TicketMapper {

    public TicketResponse toResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getCategory(),
                ticket.getPriority(),
                ticket.getStatus(),
                ticket.getCreatedAt(),
                ticket.getUpdatedAt(),
                ticket.getCreator().getId(),
                ticket.getCreator().getFirstName() + " " + ticket.getCreator().getLastName(),
                ticket.getAssignedTo() != null ? ticket.getAssignedTo().getId() : null,
                ticket.getAssignedTo() != null ? ticket.getAssignedTo().getFirstName() + " " + ticket.getAssignedTo().getLastName() : null,
                ticket.getInternalComment()
        );
    }

    public TicketHistoryResponse toHistoryResponse(TicketHistory history) {
        return new TicketHistoryResponse(
                history.getId(),
                history.getActionType(),
                history.getOldValue(),
                history.getNewValue(),
                history.getPerformedBy().getId(),
                history.getPerformedBy().getFirstName() + " " + history.getPerformedBy().getLastName(),
                history.getPerformedAt(),
                history.getComment()
        );
    }
}
