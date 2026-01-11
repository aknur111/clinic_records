package com.example.clinic.domain.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class PatientRecordCreatedListener {
    @EventListener
    public void handle(PatientRecordCreatedEvent event) {
        System.out.println("New record created: recordId=" + event.recordId() + ", patientId=" + event.patientId());
    }
}


