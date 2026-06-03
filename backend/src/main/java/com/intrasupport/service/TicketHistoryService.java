package com.intrasupport.service;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.entity.Ticket;
import com.intrasupport.entity.TicketHistory;
import com.intrasupport.entity.User;
import com.intrasupport.enums.TicketActionType;
import com.intrasupport.repository.TicketHistoryRepository;
import org.springframework.stereotype.Service;

/** FR/EN: Contient la logique metier. / Contains business logic. */
@Service
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class TicketHistoryService {

    private final TicketHistoryRepository ticketHistoryRepository;

    public TicketHistoryService(TicketHistoryRepository ticketHistoryRepository) {
        this.ticketHistoryRepository = ticketHistoryRepository;
    }

    public void log(Ticket ticket, TicketActionType actionType, String oldValue, String newValue, User performedBy, String comment) {
        TicketHistory history = new TicketHistory();
        history.setTicket(ticket);
        history.setActionType(actionType);
        history.setOldValue(oldValue);
        history.setNewValue(newValue);
        history.setPerformedBy(performedBy);
        history.setComment(comment);
        ticketHistoryRepository.save(history);
    }
}
