package com.example.clinic.api.dto;

import java.time.LocalDateTime;

public record PatientRecordResponse(
        Long id,
        Long patientId,
        LocalDateTime visitDate,
        String diagnosis,
        String treatment,
        String doctorName
) {}
