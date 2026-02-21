package TicketManager.API.services;

import TicketManager.API.dtos.requests.TicketRequestDTO;
import TicketManager.API.dtos.responses.TicketResponseDTO;
import TicketManager.API.entities.Ticket;
import TicketManager.API.mappers.TicketMapper;
import TicketManager.API.repositories.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    public TicketResponseDTO create(TicketRequestDTO req, String userId){
        Ticket ticket = ticketMapper.toEntity(req, userId);
        ticketRepository.save(ticket);
        return ticketMapper.toResponse(ticket);
    }

    public List<TicketResponseDTO> findAll(){
        return ticketRepository.findAll()
                .stream()
                .map(ticketMapper::toResponse)
                .toList();
    }
}