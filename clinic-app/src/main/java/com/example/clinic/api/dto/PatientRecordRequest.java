package com.example.clinic.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record PatientRecordRequest(
        @NotNull Long patientId,
        @NotNull LocalDateTime visitDate,
        @NotBlank String diagnosis,
        @NotBlank String treatment,
        @NotBlank String doctorName
) {}
