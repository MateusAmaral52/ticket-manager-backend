package TicketManager.API.controllers;

import TicketManager.API.dtos.requests.TicketRequestDTO;
import TicketManager.API.dtos.responses.TicketResponseDTO;
import TicketManager.API.services.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    public ResponseEntity<TicketResponseDTO> addTicket(
            @RequestBody @Valid TicketRequestDTO req,
            @RequestHeader("X-User-Id") String userId
    ){
        return ResponseEntity.ok(ticketService.create(req, userId));
    }

    @GetMapping
    public ResponseEntity<List<TicketResponseDTO>> getAllTickets(){
        return ResponseEntity.ok(ticketService.findAll());
    }
}
