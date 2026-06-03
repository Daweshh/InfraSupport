package com.intrasupport.repository;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.entity.TicketHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** FR/EN: Contrat d acces ou de service. / Access or service contract. */
public interface TicketHistoryRepository extends JpaRepository<TicketHistory, Long> {
    List<TicketHistory> findByTicketIdOrderByPerformedAtAsc(Long ticketId);
}
