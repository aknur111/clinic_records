package com.example.clinic.domain.service;

import com.example.clinic.api.dto.PatientRecordRequest;
import com.example.clinic.api.dto.PatientRecordResponse;
import com.example.clinic.domain.exception.NotFoundException;
import com.example.clinic.infrastructure.persistence.entity.PatientRecordEntity;
import com.example.clinic.infrastructure.persistence.repository.PatientRecordRepository;
import com.example.clinic.infrastructure.persistence.repository.PatientRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import com.example.clinic.domain.event.PatientRecordCreatedEvent;




@Service
@Transactional
public class PatientRecordServiceImpl implements PatientRecordService {

    private final PatientRecordRepository recordRepo;
    private final PatientRepository patientRepo;
    private final ApplicationEventPublisher publisher;
    public PatientRecordServiceImpl(PatientRecordRepository recordRepo, PatientRepository patientRepo, ApplicationEventPublisher publisher) {
        this.recordRepo = recordRepo;
        this.patientRepo = patientRepo;
        this.publisher = publisher;
    }

    @Override
    public PatientRecordResponse create(PatientRecordRequest req) {
        if (!patientRepo.existsById(req.patientId())) {
            throw new NotFoundException("Patient not found: " + req.patientId());
        }
        PatientRecordEntity saved = recordRepo.save(toEntity(req));
        publisher.publishEvent(new PatientRecordCreatedEvent(saved.getId(), saved.getPatientId()));
        return toResponse(saved);
    }



    @Override
    @Transactional(readOnly = true)
    public PatientRecordResponse get(Long id) {
        return recordRepo.findById(id).map(this::toResponse).orElseThrow(() -> new NotFoundException("Record not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientRecordResponse> getByPatient(Long patientId) {
        return recordRepo.findByPatientId(patientId).stream().map(this::toResponse).toList();
    }

    @Override
    public PatientRecordResponse update(Long id, PatientRecordRequest req) {
        if (!patientRepo.existsById(req.patientId())) {
            throw new NotFoundException("Patient not found: " + req.patientId());
        }
        PatientRecordEntity existing = recordRepo.findById(id).orElseThrow(() -> new NotFoundException("Record not found: " + id));
        existing.setPatientId(req.patientId());
        existing.setVisitDate(req.visitDate());
        existing.setDiagnosis(req.diagnosis());
        existing.setTreatment(req.treatment());
        existing.setDoctorName(req.doctorName());
        return toResponse(existing);
    }

    @Override
    public void delete(Long id) {
        if (!recordRepo.existsById(id)) {
            throw new NotFoundException("Record not found: " + id);
        }
        recordRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientRecordResponse> getByPatientFiltered(Long patientId, String doctor, LocalDateTime from, LocalDateTime to) {
        if (doctor != null && (from == null || to == null)) {
            return recordRepo.findByPatientIdAndDoctorName(patientId, doctor).stream().map(this::toResponse).toList();
        }
        if (doctor == null && from != null && to != null) {
            return recordRepo.findByPatientIdAndVisitDateBetween(patientId, from, to).stream().map(this::toResponse).toList();
        }
        return getByPatient(patientId);
    }

    private PatientRecordEntity toEntity(PatientRecordRequest req) {
        PatientRecordEntity e = new PatientRecordEntity();
        e.setPatientId(req.patientId());
        e.setVisitDate(req.visitDate());
        e.setDiagnosis(req.diagnosis());
        e.setTreatment(req.treatment());
        e.setDoctorName(req.doctorName());
        return e;
    }




    private PatientRecordResponse toResponse(PatientRecordEntity e) {
        return new PatientRecordResponse(e.getId(), e.getPatientId(), e.getVisitDate(), e.getDiagnosis(), e.getTreatment(), e.getDoctorName());
    }
}


