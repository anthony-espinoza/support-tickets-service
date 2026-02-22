package com.litethinking.support.tickets.api.dto;

import com.litethinking.support.tickets.enums.Status;

import jakarta.validation.constraints.NotNull;

public record UpdateTicketStatusRequest(
        @NotNull Status status) {
}
