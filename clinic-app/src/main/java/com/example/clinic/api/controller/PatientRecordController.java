package com.example.clinic.api.controller;

import com.example.clinic.api.dto.PatientRecordRequest;
import com.example.clinic.api.dto.PatientRecordResponse;
import com.example.clinic.domain.service.PatientRecordService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/records")
public class PatientRecordController {
    private final PatientRecordService service;
    public PatientRecordController(PatientRecordService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<PatientRecordResponse> create(@Valid @RequestBody PatientRecordRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }
    @GetMapping("/{id}")
    public PatientRecordResponse get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<PatientRecordResponse> getByPatient(
            @PathVariable Long patientId,
            @RequestParam(required = false) String doctor,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        return service.getByPatientFiltered(patientId, doctor, from, to);
    }
    @PutMapping("/{id}")
    public PatientRecordResponse update(@PathVariable Long id, @Valid @RequestBody PatientRecordRequest req) {
        return service.update(id, req);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
