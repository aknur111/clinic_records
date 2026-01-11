package com.example.clinic.domain.service;

import com.example.clinic.api.dto.PatientRecordRequest;
import com.example.clinic.api.dto.PatientRecordResponse;
import java.time.LocalDateTime;
import java.util.List;

public interface PatientRecordService {
    PatientRecordResponse create(PatientRecordRequest req);
    PatientRecordResponse get(Long id);
    List<PatientRecordResponse> getByPatient(Long patientId);
    PatientRecordResponse update(Long id, PatientRecordRequest req);
    void delete(Long id);
    List<PatientRecordResponse> getByPatientFiltered(Long patientId, String doctor, LocalDateTime from, LocalDateTime to);
}
