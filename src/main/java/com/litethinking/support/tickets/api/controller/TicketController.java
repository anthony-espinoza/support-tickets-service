package com.litethinking.support.tickets.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.litethinking.support.tickets.api.dto.CreateTicketRequest;
import com.litethinking.support.tickets.api.dto.TicketResponse;
import com.litethinking.support.tickets.api.dto.UpdateTicketStatusRequest;
import com.litethinking.support.tickets.service.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/tickets")

public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse create(@Valid @RequestBody CreateTicketRequest req) {
        return service.create(req);
    }

    @GetMapping("/{id}")
    public TicketResponse getById(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping
    public List<TicketResponse> find(@RequestParam(required = false) String customerEmail) {
        if (customerEmail == null || customerEmail.isBlank())
            return List.of();
        return service.findByCustomerEmail(customerEmail);
    }

    @PatchMapping("/{id}/status")
    public TicketResponse updateStatus(@PathVariable String id, @Valid @RequestBody UpdateTicketStatusRequest req) {
        return service.updateStatus(id, req.status());
    }
}
