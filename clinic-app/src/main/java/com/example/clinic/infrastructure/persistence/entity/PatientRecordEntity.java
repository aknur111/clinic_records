package com.example.clinic.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "patient_records")
public class PatientRecordEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long patientId;
    @Column(nullable = false)
    private LocalDateTime visitDate;
    @Column(nullable = false)
    private String diagnosis;
    @Column(nullable = false)
    private String treatment;
    @Column(nullable = false)
    private String doctorName;

    public PatientRecordEntity() {}
    public Long getId() {
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public Long getPatientId(){
        return patientId;
    }
    public void setPatientId(Long patientId){
        this.patientId = patientId;
    }

    public LocalDateTime getVisitDate() {
        return visitDate;
    }
    public void setVisitDate(LocalDateTime visitDate){
        this.visitDate = visitDate;
    }

    public String getDiagnosis() {
        return diagnosis;
    }
    public void setDiagnosis(String diagnosis){
        this.diagnosis = diagnosis;
    }
    public String getTreatment(){
        return treatment;
    }
    public void setTreatment(String treatment){
        this.treatment = treatment;
    }
    public String getDoctorName() {
        return doctorName;
    }
    public void setDoctorName(String doctorName){
        this.doctorName = doctorName;
    }
}
