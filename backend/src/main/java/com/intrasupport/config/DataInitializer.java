package com.intrasupport.config;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.entity.Ticket;
import com.intrasupport.entity.User;
import com.intrasupport.enums.*;
import com.intrasupport.repository.TicketRepository;
import com.intrasupport.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

/** FR/EN: Classe de configuration Spring. / Spring configuration class. */
@Configuration
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(UserRepository userRepository, TicketRepository ticketRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() > 0) return;

            User admin = createUser("Admin", "IntraSupport", "admin@intrasupport.local", "1234", Role.ADMIN, passwordEncoder, userRepository);
            User tech1 = createUser("Alex", "Martin", "tech1@intrasupport.local", "Tech123!", Role.TECHNICIAN, passwordEncoder, userRepository);
            User tech2 = createUser("Sofia", "Nguyen", "tech2@intrasupport.local", "Tech123!", Role.TECHNICIAN, passwordEncoder, userRepository);
            User user1 = createUser("Lucas", "Bernard", "user1@intrasupport.local", "User123!", Role.USER, passwordEncoder, userRepository);
            User user2 = createUser("Emma", "Petit", "user2@intrasupport.local", "User123!", Role.USER, passwordEncoder, userRepository);
            User user3 = createUser("Noah", "Dubois", "user3@intrasupport.local", "User123!", Role.USER, passwordEncoder, userRepository);

            List<Ticket> tickets = List.of(
                    ticket("VPN access issue", "Unable to connect to VPN since morning", TicketCategory.ACCOUNT_ACCESS, TicketPriority.HIGH, TicketStatus.NEW, user1, null),
                    ticket("Laptop very slow", "My workstation freezes during builds", TicketCategory.WORKSTATION, TicketPriority.MEDIUM, TicketStatus.IN_PROGRESS, user2, tech1),
                    ticket("Outlook not opening", "Outlook crashes on startup", TicketCategory.SOFTWARE, TicketPriority.HIGH, TicketStatus.ON_HOLD, user3, tech2),
                    ticket("Broken keyboard", "Several keys do not work", TicketCategory.HARDWARE, TicketPriority.LOW, TicketStatus.RESOLVED, user1, tech1),
                    ticket("Network outage floor 2", "No internet on floor 2", TicketCategory.NETWORK, TicketPriority.CRITICAL, TicketStatus.IN_PROGRESS, user2, tech2),
                    ticket("Printer queue blocked", "Printer jobs stay in queue", TicketCategory.PRINTER, TicketPriority.MEDIUM, TicketStatus.NEW, user3, null),
                    ticket("Softphone no sound", "No audio with internal telephony app", TicketCategory.TELEPHONY, TicketPriority.HIGH, TicketStatus.ON_HOLD, user1, tech2),
                    ticket("Access to shared folder", "Need access to accounting share", TicketCategory.ACCOUNT_ACCESS, TicketPriority.MEDIUM, TicketStatus.RESOLVED, user2, tech1),
                    ticket("Antivirus alert", "Suspicious file detected", TicketCategory.SOFTWARE, TicketPriority.CRITICAL, TicketStatus.CLOSED, user3, tech1),
                    ticket("Misc request", "Need help with peripheral setup", TicketCategory.OTHER, TicketPriority.LOW, TicketStatus.NEW, user1, null)
            );

            ticketRepository.saveAll(tickets);
        };
    }

    private User createUser(String firstName, String lastName, String email, String password, Role role,
                            PasswordEncoder passwordEncoder, UserRepository userRepository) {
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        return userRepository.save(user);
    }

    private Ticket ticket(String title, String description, TicketCategory category, TicketPriority priority,
                          TicketStatus status, User creator, User assignedTo) {
        Ticket ticket = new Ticket();
        ticket.setTitle(title);
        ticket.setDescription(description);
        ticket.setCategory(category);
        ticket.setPriority(priority);
        ticket.setStatus(status);
        ticket.setCreator(creator);
        ticket.setAssignedTo(assignedTo);
        ticket.setInternalComment(null);
        return ticket;
    }
}
