package com.example.clinic.domain.service;

import com.example.clinic.api.dto.PatientRecordRequest;
import com.example.clinic.domain.exception.NotFoundException;
import com.example.clinic.infrastructure.persistence.entity.PatientRecordEntity;
import com.example.clinic.infrastructure.persistence.repository.PatientRecordRepository;
import com.example.clinic.infrastructure.persistence.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientRecordServiceImplTest {
    @Mock PatientRecordRepository recordRepo;
    @Mock PatientRepository patientRepo;
    @Mock ApplicationEventPublisher publisher;
    @InjectMocks PatientRecordServiceImpl service;
    @Test
    void create_shouldFail_ifPatientNotExists() {
        var req = new PatientRecordRequest(10L, LocalDateTime.now(), "diag", "treat", "doc");
        when(patientRepo.existsById(10L)).thenReturn(false);
        assertThrows(NotFoundException.class, () -> service.create(req));
        verify(recordRepo, never()).save(any());
    }
    @Test
    void create_shouldSave_ifPatientExists() {
        var req = new PatientRecordRequest(10L, LocalDateTime.now(), "diag", "treat", "doc");
        when(patientRepo.existsById(10L)).thenReturn(true);
        var saved = new PatientRecordEntity();
        saved.setId(1L);
        saved.setPatientId(10L);
        saved.setVisitDate(req.visitDate());
        saved.setDiagnosis(req.diagnosis());
        saved.setTreatment(req.treatment());
        saved.setDoctorName(req.doctorName());
        when(recordRepo.save(any())).thenReturn(saved);
        var resp = service.create(req);
        assertEquals(1L, resp.id());
        assertEquals(10L, resp.patientId());
        verify(recordRepo).save(any());
    }
}
