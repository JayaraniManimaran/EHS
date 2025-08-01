package com.medicare.ehr.controller;

import com.medicare.ehr.dto.PatientDTO;
import com.medicare.ehr.entity.Patient;
import com.medicare.ehr.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@Tag(name = "Patient Management", description = "APIs for managing patients")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    @Operation(summary = "Get all patients", description = "Retrieve all patients with pagination")
    public ResponseEntity<Page<PatientDTO>> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                   Sort.by(sortBy).descending() : 
                   Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<PatientDTO> patients = patientService.getAllPatients(pageable);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get patient by ID", description = "Retrieve a specific patient by their ID")
    public ResponseEntity<PatientDTO> getPatientById(@PathVariable Long id) {
        PatientDTO patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get patient by email", description = "Retrieve a specific patient by their email")
    public ResponseEntity<PatientDTO> getPatientByEmail(@PathVariable String email) {
        PatientDTO patient = patientService.getPatientByEmail(email);
        return ResponseEntity.ok(patient);
    }

    @PostMapping
    @Operation(summary = "Create new patient", description = "Create a new patient record")
    public ResponseEntity<PatientDTO> createPatient(@Valid @RequestBody PatientDTO patientDTO) {
        PatientDTO createdPatient = patientService.createPatient(patientDTO);
        return new ResponseEntity<>(createdPatient, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update patient", description = "Update an existing patient record")
    public ResponseEntity<PatientDTO> updatePatient(@PathVariable Long id, 
                                                   @Valid @RequestBody PatientDTO patientDTO) {
        PatientDTO updatedPatient = patientService.updatePatient(id, patientDTO);
        return ResponseEntity.ok(updatedPatient);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete patient", description = "Soft delete a patient record")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Search patients", description = "Search patients by name, email, or phone")
    public ResponseEntity<Page<PatientDTO>> searchPatients(
            @RequestParam String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<PatientDTO> patients = patientService.searchPatients(searchTerm, pageable);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get patients by status", description = "Retrieve patients by their status")
    public ResponseEntity<List<PatientDTO>> getPatientsByStatus(@PathVariable Patient.PatientStatus status) {
        List<PatientDTO> patients = patientService.getPatientsByStatus(status);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/gender/{gender}")
    @Operation(summary = "Get patients by gender", description = "Retrieve patients by their gender")
    public ResponseEntity<List<PatientDTO>> getPatientsByGender(@PathVariable Patient.Gender gender) {
        List<PatientDTO> patients = patientService.getPatientsByGender(gender);
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/count/status/{status}")
    @Operation(summary = "Get patient count by status", description = "Get the count of patients by status")
    public ResponseEntity<Long> getPatientCountByStatus(@PathVariable Patient.PatientStatus status) {
        Long count = patientService.getPatientCountByStatus(status);
        return ResponseEntity.ok(count);
    }
}