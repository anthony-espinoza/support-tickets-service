package com.litethinking.support.tickets.mapper;

import java.time.Instant;
import java.util.UUID;

import com.litethinking.support.tickets.api.dto.CreateTicketRequest;
import com.litethinking.support.tickets.api.dto.TicketResponse;
import com.litethinking.support.tickets.enums.Status;
import com.litethinking.support.tickets.repository.entity.TicketEntity;

public class TicketMapper {

    public static TicketResponse toResponse(TicketEntity t) {
        return new TicketResponse(
                t.getId(),
                t.getCustomerEmail(),
                t.getSubject(),
                t.getDescription(),
                t.getPriority().name(),
                t.getStatus().name(),
                t.getCreatedAt(),
                t.getUpdatedAt());
    }

    public static TicketEntity toEntity(CreateTicketRequest r) {
        TicketEntity t = new TicketEntity();
        t.setId(UUID.randomUUID().toString());
        t.setCustomerEmail(r.customerEmail());
        t.setSubject(r.subject());
        t.setDescription(r.description());
        t.setPriority(r.priority());

        t.setStatus(Status.OPEN);
        t.setCreatedAt(Instant.now());
        t.setUpdatedAt(Instant.now());
        return t;
    }

}
