package TicketManager.API.dtos.requests;

import jakarta.validation.constraints.NotBlank;

public record TicketRequestDTO(
            @NotBlank String title,
            @NotBlank String description,
            String priority
){}
