package com.example.clinic.domain.event;

public record PatientRecordCreatedEvent(Long recordId, Long patientId) {}
