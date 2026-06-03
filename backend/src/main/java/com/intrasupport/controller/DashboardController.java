package com.intrasupport.controller;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.dashboard.DashboardSummaryResponse;
import com.intrasupport.entity.User;
import com.intrasupport.security.CurrentUserProvider;
import com.intrasupport.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** FR/EN: Expose des endpoints HTTP REST. / Exposes REST HTTP endpoints. */
@RestController
@RequestMapping("/api/dashboard")
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class DashboardController {

    private final DashboardService dashboardService;
    private final CurrentUserProvider currentUserProvider;

    public DashboardController(DashboardService dashboardService, CurrentUserProvider currentUserProvider) {
        this.dashboardService = dashboardService;
        this.currentUserProvider = currentUserProvider;
    }

    // FR/EN: Endpoint HTTP GET. / HTTP GET endpoint.
    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryResponse> summary(Authentication authentication) {
        User actor = currentUserProvider.getCurrentUser(authentication);
        return ResponseEntity.ok(dashboardService.buildSummary(actor.getId()));
    }
}
