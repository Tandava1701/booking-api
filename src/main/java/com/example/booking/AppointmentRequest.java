package com.example.booking;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotBlank @Size(max = 100) String customerName,
        @NotNull @Future LocalDateTime startTime) {
}
