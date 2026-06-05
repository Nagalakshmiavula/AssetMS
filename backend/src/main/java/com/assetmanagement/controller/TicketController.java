package com.assetmanagement.controller;

import com.assetmanagement.dto.TicketRequest;
import com.assetmanagement.entity.Ticket;
import com.assetmanagement.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<String> createTicket(@RequestBody TicketRequest request) {
        return ResponseEntity.ok(ticketService.createTicket(request));
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTicketStatus(@PathVariable Long id,
                                                     @RequestBody TicketRequest request) {
        return ResponseEntity.ok(ticketService.updateTicketStatus(id, request.getTicketStatus()));
    }
}
