package com.example.booking;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotBlank @Size(max = 100) String customerName,
        @NotBlank @Size(max = 20) String phoneNumber,
        @NotNull @Future LocalDateTime startTime) {
    public AppointmentRequest(String customerName, LocalDateTime startTime) {
        this(customerName, "", startTime);
    }
}
