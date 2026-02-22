package com.litethinking.support.tickets.api.dto;

import java.time.Instant;

public record TicketResponse(
        String id,
        String customerEmail,
        String subject,
        String description,
        String priority,
        String status,
        Instant createdAt,
        Instant updatedAt
        
) {

}
