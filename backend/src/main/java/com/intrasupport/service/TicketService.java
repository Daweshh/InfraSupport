package com.intrasupport.service;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.history.TicketHistoryResponse;
import com.intrasupport.dto.ticket.*;
import com.intrasupport.entity.Ticket;
import com.intrasupport.entity.User;
import com.intrasupport.enums.Role;
import com.intrasupport.enums.TicketActionType;
import com.intrasupport.enums.TicketStatus;
import com.intrasupport.exception.ForbiddenOperationException;
import com.intrasupport.exception.ResourceNotFoundException;
import com.intrasupport.mapper.TicketMapper;
import com.intrasupport.repository.TicketHistoryRepository;
import com.intrasupport.repository.TicketRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/** FR/EN: Contient la logique metier. / Contains business logic. */
@Service
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketHistoryRepository ticketHistoryRepository;
    private final TicketMapper ticketMapper;
    private final UserService userService;
    private final TicketHistoryService ticketHistoryService;

    public TicketService(TicketRepository ticketRepository, TicketHistoryRepository ticketHistoryRepository, TicketMapper ticketMapper,
                         UserService userService, TicketHistoryService ticketHistoryService) {
        this.ticketRepository = ticketRepository;
        this.ticketHistoryRepository = ticketHistoryRepository;
        this.ticketMapper = ticketMapper;
        this.userService = userService;
        this.ticketHistoryService = ticketHistoryService;
    }

    public List<TicketResponse> findAll(User actor, String keyword, String status, String priority, String category,
                                        Long creatorId, Long assignedToId, String sort) {
        // Dynamic query: we add filters only when parameters are provided.
        Specification<Ticket> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // A USER can only see their own created tickets.
            if (actor.getRole() == Role.USER) {
                predicates.add(cb.equal(root.get("creator").get("id"), actor.getId()));
            }
            // Keyword search on title or description.
            if (keyword != null && !keyword.isBlank()) {
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("title")), "%" + keyword.toLowerCase() + "%"),
                        cb.like(cb.lower(root.get("description")), "%" + keyword.toLowerCase() + "%")
                ));
            }
            if (status != null && !status.isBlank()) {
                predicates.add(cb.equal(root.get("status").as(String.class), status));
            }
            if (priority != null && !priority.isBlank()) {
                predicates.add(cb.equal(root.get("priority").as(String.class), priority));
            }
            if (category != null && !category.isBlank()) {
                predicates.add(cb.equal(root.get("category").as(String.class), category));
            }
            if (creatorId != null) {
                predicates.add(cb.equal(root.get("creator").get("id"), creatorId));
            }
            if (assignedToId != null) {
                predicates.add(cb.equal(root.get("assignedTo").get("id"), assignedToId));
            }

            // Sorting rule: by priority or by most recent creation date.
            if ("priority".equalsIgnoreCase(sort)) {
                query.orderBy(cb.desc(root.get("priority")), cb.desc(root.get("createdAt")));
            } else {
                query.orderBy(cb.desc(root.get("createdAt")));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return ticketRepository.findAll(spec).stream().map(ticketMapper::toResponse).toList();
    }

    public TicketResponse findById(Long id, User actor) {
        Ticket ticket = getTicketEntity(id);
        if (actor.getRole() == Role.USER && !ticket.getCreator().getId().equals(actor.getId())) {
            throw new ForbiddenOperationException("You can only access your own tickets");
        }
        return ticketMapper.toResponse(ticket);
    }

    public TicketResponse create(TicketCreateRequest request, User actor) {
        // Create new ticket and force initial status to NEW.
        Ticket ticket = new Ticket();
        ticket.setTitle(request.title());
        ticket.setDescription(request.description());
        ticket.setCategory(request.category());
        ticket.setPriority(request.priority());
        ticket.setStatus(TicketStatus.NEW);
        ticket.setCreator(actor);

        Ticket saved = ticketRepository.save(ticket);
        // Log creation to keep traceability.
        ticketHistoryService.log(saved, TicketActionType.CREATED, null, "Ticket created", actor, null);
        return ticketMapper.toResponse(saved);
    }

    public TicketResponse update(Long id, TicketUpdateRequest request, User actor) {
        Ticket ticket = getTicketEntity(id);
        if (actor.getRole() == Role.USER && !ticket.getCreator().getId().equals(actor.getId())) {
            throw new ForbiddenOperationException("You cannot update this ticket");
        }

        // Keep old values to detect what changed and write history lines.
        TicketStatus oldStatus = ticket.getStatus();
        Long oldAssigned = ticket.getAssignedTo() != null ? ticket.getAssignedTo().getId() : null;
        String oldComment = ticket.getInternalComment();

        ticket.setTitle(request.title());
        ticket.setDescription(request.description());
        ticket.setCategory(request.category());
        ticket.setPriority(request.priority());
        ticket.setStatus(request.status());
        ticket.setInternalComment(request.internalComment());

        // If assignedToId is empty, we unassign the ticket.
        if (request.assignedToId() != null) {
            User tech = userService.getUserEntity(request.assignedToId());
            ticket.setAssignedTo(tech);
        } else {
            ticket.setAssignedTo(null);
        }

        Ticket saved = ticketRepository.save(ticket);
        // History entries are added only when a field has really changed.
        if (oldStatus != request.status()) {
            ticketHistoryService.log(saved, TicketActionType.STATUS_CHANGED, oldStatus.name(), request.status().name(), actor, null);
        }
        Long newAssigned = saved.getAssignedTo() != null ? saved.getAssignedTo().getId() : null;
        if ((oldAssigned == null && newAssigned != null) || (oldAssigned != null && !oldAssigned.equals(newAssigned))) {
            ticketHistoryService.log(saved, TicketActionType.ASSIGNED,
                    oldAssigned == null ? null : oldAssigned.toString(),
                    newAssigned == null ? null : newAssigned.toString(), actor, null);
        }
        if ((oldComment == null && request.internalComment() != null)
                || (oldComment != null && !oldComment.equals(request.internalComment()))) {
            ticketHistoryService.log(saved, TicketActionType.INTERNAL_COMMENT_UPDATED, oldComment, request.internalComment(), actor, null);
        }
        ticketHistoryService.log(saved, TicketActionType.UPDATED, null, "Ticket updated", actor, null);

        return ticketMapper.toResponse(saved);
    }

    public void delete(Long id, User actor) {
        Ticket ticket = getTicketEntity(id);
        if (actor.getRole() != Role.ADMIN) {
            throw new ForbiddenOperationException("Only admins can delete tickets");
        }
        ticketHistoryService.log(ticket, TicketActionType.DELETED, ticket.getStatus().name(), "Ticket deleted", actor, null);
        ticketRepository.delete(ticket);
    }

    public TicketResponse assign(Long id, TicketAssignRequest request, User actor) {
        // Only TECHNICIAN and ADMIN can assign tickets.
        if (actor.getRole() == Role.USER) {
            throw new ForbiddenOperationException("You are not allowed to assign tickets");
        }

        Ticket ticket = getTicketEntity(id);
        User technician = userService.getUserEntity(request.technicianId());
        Long oldAssigned = ticket.getAssignedTo() != null ? ticket.getAssignedTo().getId() : null;

        ticket.setAssignedTo(technician);
        // Business rule: when a NEW ticket gets assigned, it becomes IN_PROGRESS.
        if (ticket.getStatus() == TicketStatus.NEW) {
            ticket.setStatus(TicketStatus.IN_PROGRESS);
        }

        Ticket saved = ticketRepository.save(ticket);
        ticketHistoryService.log(saved, TicketActionType.ASSIGNED,
                oldAssigned == null ? null : oldAssigned.toString(),
                technician.getId().toString(), actor, "Ticket assignment updated");

        return ticketMapper.toResponse(saved);
    }

    public TicketResponse updateStatus(Long id, TicketStatusUpdateRequest request, User actor) {
        // USER cannot update status to preserve support workflow.
        if (actor.getRole() == Role.USER) {
            throw new ForbiddenOperationException("You are not allowed to update ticket status");
        }

        Ticket ticket = getTicketEntity(id);
        TicketStatus oldStatus = ticket.getStatus();
        ticket.setStatus(request.status());
        if (request.internalComment() != null) {
            ticket.setInternalComment(request.internalComment());
        }

        Ticket saved = ticketRepository.save(ticket);
        ticketHistoryService.log(saved, TicketActionType.STATUS_CHANGED, oldStatus.name(), request.status().name(), actor, request.internalComment());

        return ticketMapper.toResponse(saved);
    }

    public List<TicketHistoryResponse> getHistory(Long ticketId, User actor) {
        Ticket ticket = getTicketEntity(ticketId);
        if (actor.getRole() == Role.USER && !ticket.getCreator().getId().equals(actor.getId())) {
            throw new ForbiddenOperationException("You cannot view history for this ticket");
        }

        return ticketHistoryRepository.findByTicketIdOrderByPerformedAtAsc(ticketId)
                .stream()
                .map(ticketMapper::toHistoryResponse)
                .toList();
    }

    private Ticket getTicketEntity(Long id) {
        // Centralized helper to avoid duplicated "find by id" + exception code.
        return ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id=" + id));
    }
}
