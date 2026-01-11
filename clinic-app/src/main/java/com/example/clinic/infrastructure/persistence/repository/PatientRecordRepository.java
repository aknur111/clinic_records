package com.example.clinic.infrastructure.persistence.repository;

import com.example.clinic.infrastructure.persistence.entity.PatientRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PatientRecordRepository extends JpaRepository<PatientRecordEntity, Long> {
    List<PatientRecordEntity> findByPatientId(Long patientId);
    List<PatientRecordEntity> findByPatientIdAndDoctorName(Long patientId, String doctorName);
    List<PatientRecordEntity> findByPatientIdAndVisitDateBetween(Long patientId, LocalDateTime from, LocalDateTime to);
}
