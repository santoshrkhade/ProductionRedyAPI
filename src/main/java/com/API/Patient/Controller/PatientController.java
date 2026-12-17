package com.API.Patient.Controller;

import com.API.Patient.DTO.PatientCreateRequest;
import com.API.Patient.DTO.PatientPatchRequest;
import com.API.Patient.DTO.PatientResponse;
import com.API.Patient.DTO.PatientUpdateRequest;
import com.API.Patient.Service.PatientService;
import jakarta.validation.Valid;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<PatientResponse> create(@Valid @RequestBody PatientCreateRequest request) {
        PatientResponse created = patientService.createPatient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public Page<PatientResponse> getAll(
            Pageable pageable

    ) {
        return patientService.getAllPatients(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody PatientUpdateRequest request
    ) {
        return ResponseEntity.ok(patientService.updatePatient(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PatientResponse> patch(
            @PathVariable Long id,
            @Valid @RequestBody PatientPatchRequest request
    ) {
        return ResponseEntity.ok(patientService.patchPatient(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<PatientResponse>> searchByName(@PathVariable String name) {
        return ResponseEntity.ok(patientService.searchPatientsByName(name));
    }



}