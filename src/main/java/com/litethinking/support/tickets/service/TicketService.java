package com.litethinking.support.tickets.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.litethinking.support.tickets.api.dto.CreateTicketRequest;
import com.litethinking.support.tickets.api.dto.TicketResponse;
import com.litethinking.support.tickets.enums.Status;
import com.litethinking.support.tickets.error.NotFoundException;
import com.litethinking.support.tickets.mapper.TicketMapper;
import com.litethinking.support.tickets.repository.TicketRepository;
import com.litethinking.support.tickets.repository.entity.TicketEntity;

@Service
public class TicketService {

    private final TicketRepository repo;

    public TicketService(TicketRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public TicketResponse create(CreateTicketRequest req) {
        
        TicketEntity t = TicketMapper.toEntity(req);

        t.setId(UUID.randomUUID().toString());
        t.setStatus(Status.OPEN);
        t.setCreatedAt(Instant.now());
        t.setUpdatedAt(Instant.now());

        repo.save(t); // retorno ignorado

        return TicketMapper.toResponse(t);


    }

    @Transactional(readOnly = true)
    public TicketResponse getById(String id) {

        TicketEntity t = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket not found: " + id));

        return TicketMapper.toResponse(t);
    }

    @Transactional
    public TicketResponse updateStatus(String id, Status newStatus) {
        TicketEntity t = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket not found: " + id));

        if (t.getStatus() == Status.CLOSED &&
                (newStatus == Status.OPEN || newStatus == Status.IN_PROGRESS)) {
            throw new IllegalStateException(
                    "Cannot move from CLOSED to " + newStatus);
        }

        t.setStatus(newStatus);
        return TicketMapper.toResponse(repo.save(t));
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> findByCustomerEmail(String customerEmail) {
        List<TicketEntity> tickets = repo.findByCustomerEmail(customerEmail);
        return tickets.stream()
                .map(TicketMapper::toResponse)
                .toList();
    }


    

}