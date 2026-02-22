package com.litethinking.support.tickets.api.dto;

import com.litethinking.support.tickets.enums.Priority;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTicketRequest(
                @NotNull @Email String customerEmail,
                @NotNull @Size(min = 5, max = 80, message = "Subject debe tener 5-80 caracteres") String subject,
                @NotNull @NotBlank(message = "Descripción obligatoria") String description,
                @NotNull(message = "Prioridad obligatoria") Priority priority) {

}
