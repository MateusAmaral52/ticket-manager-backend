package TicketManager.API.repositories;

import TicketManager.API.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, String> { }
