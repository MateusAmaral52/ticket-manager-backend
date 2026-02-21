package TicketManager.API.mappers;

import TicketManager.API.dtos.requests.TicketRequestDTO;
import TicketManager.API.dtos.responses.TicketResponseDTO;
import TicketManager.API.entities.Ticket;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TicketMapper {

    public Ticket toEntity(TicketRequestDTO req, String userId){
        return Ticket.builder()
                .title(req.title())
                .description(req.description())
                .priority(req.priority())
                .status("OPEN")
                .userId(userId)
                .createdAt(LocalDateTime.now())
                .build();
    }

    public TicketResponseDTO toResponse(Ticket t){
        return new TicketResponseDTO(
                t.getId(),
                t.getTitle(),
                t.getDescription(),
                t.getStatus(),
                t.getPriority(),
                t.getUserId(),
                t.getCreatedAt()
        );
    }
}