package com.intrasupport.controller;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.history.TicketHistoryResponse;
import com.intrasupport.dto.ticket.*;
import com.intrasupport.entity.User;
import com.intrasupport.security.CurrentUserProvider;
import com.intrasupport.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** FR/EN: Expose des endpoints HTTP REST. / Exposes REST HTTP endpoints. */
@RestController
@RequestMapping("/api/tickets")
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class TicketController {

    private final TicketService ticketService;
    private final CurrentUserProvider currentUserProvider;

    public TicketController(TicketService ticketService, CurrentUserProvider currentUserProvider) {
        this.ticketService = ticketService;
        this.currentUserProvider = currentUserProvider;
    }

    // FR/EN: Endpoint HTTP GET. / HTTP GET endpoint.
    @GetMapping
    public ResponseEntity<List<TicketResponse>> findAll(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Long creatorId,
            @RequestParam(required = false) Long assignedToId,
            @RequestParam(defaultValue = "createdAt") String sort,
            Authentication authentication
    ) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.ok(ticketService.findAll(actor, keyword, status, priority, category, creatorId, assignedToId, sort));
    }

    // FR/EN: Endpoint HTTP GET. / HTTP GET endpoint.
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> findById(@PathVariable Long id, Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.ok(ticketService.findById(id, actor));
    }

    // FR/EN: Endpoint HTTP POST. / HTTP POST endpoint.
    @PostMapping
    public ResponseEntity<TicketResponse> create(@Valid @RequestBody TicketCreateRequest request, Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.create(request, actor));
    }

    // FR/EN: Endpoint HTTP PUT. / HTTP PUT endpoint.
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponse> update(@PathVariable Long id, @Valid @RequestBody TicketUpdateRequest request,
                                                 Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.ok(ticketService.update(id, request, actor));
    }

    // FR/EN: Endpoint HTTP DELETE. / HTTP DELETE endpoint.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        ticketService.delete(id, actor);
        return ResponseEntity.noContent().build();
    }

    // FR/EN: Endpoint HTTP PATCH. / HTTP PATCH endpoint.
    @PatchMapping("/{id}/assign")
    public ResponseEntity<TicketResponse> assign(@PathVariable Long id, @Valid @RequestBody TicketAssignRequest request,
                                                 Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.ok(ticketService.assign(id, request, actor));
    }

    // FR/EN: Endpoint HTTP PATCH. / HTTP PATCH endpoint.
    @PatchMapping("/{id}/status")
    public ResponseEntity<TicketResponse> updateStatus(@PathVariable Long id,
                                                       @Valid @RequestBody TicketStatusUpdateRequest request,
                                                       Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.ok(ticketService.updateStatus(id, request, actor));
    }

    // FR/EN: Endpoint HTTP GET. / HTTP GET endpoint.
    @GetMapping("/{id}/history")
    public ResponseEntity<List<TicketHistoryResponse>> history(@PathVariable Long id, Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.ok(ticketService.getHistory(id, actor));
    }
}
