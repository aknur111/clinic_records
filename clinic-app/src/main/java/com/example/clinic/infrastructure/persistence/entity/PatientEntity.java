package com.example.clinic.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "patients")
public class PatientEntity {
    @Id
    private Long id;
    public PatientEntity() {}
    public PatientEntity(Long id){
        this.id = id;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }


}
