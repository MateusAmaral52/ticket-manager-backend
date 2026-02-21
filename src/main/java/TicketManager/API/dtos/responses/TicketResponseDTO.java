package TicketManager.API.dtos.responses;

import java.time.LocalDateTime;

public record TicketResponseDTO(
        String id,
        String title,
        String description,
        String status,
        String priority,
        String userId,
        LocalDateTime createdAt
){}