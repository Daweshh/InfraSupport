package com.intrasupport.service;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.dashboard.DashboardSummaryResponse;
import com.intrasupport.entity.Ticket;
import com.intrasupport.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** FR/EN: Contient la logique metier. / Contains business logic. */
@Service
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class DashboardService {

    private final TicketRepository ticketRepository;

    public DashboardService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public DashboardSummaryResponse buildSummary(Long userId) {
        List<Ticket> tickets = ticketRepository.findAll();

        Map<String, Long> byStatus = tickets.stream()
                .collect(LinkedHashMap::new, (map, ticket) -> map.merge(ticket.getStatus().name(), 1L, Long::sum), Map::putAll);

        Map<String, Long> byPriority = tickets.stream()
                .collect(LinkedHashMap::new, (map, ticket) -> map.merge(ticket.getPriority().name(), 1L, Long::sum), Map::putAll);

        long inProgress = tickets.stream().filter(t -> t.getStatus().name().equals("IN_PROGRESS")).count();
        long resolved = tickets.stream().filter(t -> t.getStatus().name().equals("RESOLVED")).count();
        long mine = tickets.stream().filter(t -> t.getCreator().getId().equals(userId)).count();
        long assigned = tickets.stream().filter(t -> t.getAssignedTo() != null && t.getAssignedTo().getId().equals(userId)).count();

        return new DashboardSummaryResponse(tickets.size(), byStatus, byPriority, inProgress, resolved, mine, assigned);
    }
}
