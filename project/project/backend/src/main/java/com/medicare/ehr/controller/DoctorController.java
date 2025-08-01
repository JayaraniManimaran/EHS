package com.medicare.ehr.controller;

import com.medicare.ehr.dto.DoctorDTO;
import com.medicare.ehr.entity.Doctor;
import com.medicare.ehr.service.DoctorService;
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
@RequestMapping("/api/doctors")
@Tag(name = "Doctor Management", description = "APIs for managing doctors")
@CrossOrigin(origins = "*", maxAge = 3600)
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    @Operation(summary = "Get all doctors", description = "Retrieve all doctors with pagination")
    public ResponseEntity<Page<DoctorDTO>> getAllDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                   Sort.by(sortBy).descending() : 
                   Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<DoctorDTO> doctors = doctorService.getAllDoctors(pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get doctor by ID", description = "Retrieve a specific doctor by their ID")
    public ResponseEntity<DoctorDTO> getDoctorById(@PathVariable Long id) {
        DoctorDTO doctor = doctorService.getDoctorById(id);
        return ResponseEntity.ok(doctor);
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get doctor by email", description = "Retrieve a specific doctor by their email")
    public ResponseEntity<DoctorDTO> getDoctorByEmail(@PathVariable String email) {
        DoctorDTO doctor = doctorService.getDoctorByEmail(email);
        return ResponseEntity.ok(doctor);
    }

    @GetMapping("/license/{licenseNumber}")
    @Operation(summary = "Get doctor by license number", description = "Retrieve a specific doctor by their license number")
    public ResponseEntity<DoctorDTO> getDoctorByLicenseNumber(@PathVariable String licenseNumber) {
        DoctorDTO doctor = doctorService.getDoctorByLicenseNumber(licenseNumber);
        return ResponseEntity.ok(doctor);
    }

    @PostMapping
    @Operation(summary = "Create new doctor", description = "Create a new doctor record")
    public ResponseEntity<DoctorDTO> createDoctor(@Valid @RequestBody DoctorDTO doctorDTO) {
        DoctorDTO createdDoctor = doctorService.createDoctor(doctorDTO);
        return new ResponseEntity<>(createdDoctor, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update doctor", description = "Update an existing doctor record")
    public ResponseEntity<DoctorDTO> updateDoctor(@PathVariable Long id, 
                                                 @Valid @RequestBody DoctorDTO doctorDTO) {
        DoctorDTO updatedDoctor = doctorService.updateDoctor(id, doctorDTO);
        return ResponseEntity.ok(updatedDoctor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete doctor", description = "Soft delete a doctor record")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Search doctors", description = "Search doctors by name or specialty")
    public ResponseEntity<Page<DoctorDTO>> searchDoctors(
            @RequestParam String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorDTO> doctors = doctorService.searchDoctors(searchTerm, pageable);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/specialty/{specialty}")
    @Operation(summary = "Get doctors by specialty", description = "Retrieve doctors by their specialty")
    public ResponseEntity<List<DoctorDTO>> getDoctorsBySpecialty(@PathVariable String specialty) {
        List<DoctorDTO> doctors = doctorService.getDoctorsBySpecialty(specialty);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/specialty/{specialty}/available")
    @Operation(summary = "Get available doctors by specialty", description = "Retrieve available doctors by their specialty")
    public ResponseEntity<List<DoctorDTO>> getAvailableDoctorsBySpecialty(@PathVariable String specialty) {
        List<DoctorDTO> doctors = doctorService.getAvailableDoctorsBySpecialty(specialty);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get doctors by status", description = "Retrieve doctors by their status")
    public ResponseEntity<List<DoctorDTO>> getDoctorsByStatus(@PathVariable Doctor.DoctorStatus status) {
        List<DoctorDTO> doctors = doctorService.getDoctorsByStatus(status);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/specialties")
    @Operation(summary = "Get all specialties", description = "Retrieve all available specialties")
    public ResponseEntity<List<String>> getAllSpecialties() {
        List<String> specialties = doctorService.getAllSpecialties();
        return ResponseEntity.ok(specialties);
    }

    @GetMapping("/experience/{minExperience}")
    @Operation(summary = "Get doctors by minimum experience", description = "Retrieve doctors with minimum years of experience")
    public ResponseEntity<List<DoctorDTO>> getDoctorsByMinimumExperience(@PathVariable Integer minExperience) {
        List<DoctorDTO> doctors = doctorService.getDoctorsByMinimumExperience(minExperience);
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/count/status/{status}")
    @Operation(summary = "Get doctor count by status", description = "Get the count of doctors by status")
    public ResponseEntity<Long> getDoctorCountByStatus(@PathVariable Doctor.DoctorStatus status) {
        Long count = doctorService.getDoctorCountByStatus(status);
        return ResponseEntity.ok(count);
    }
}