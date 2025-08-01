package com.medicare.ehr.service;

import com.medicare.ehr.dto.PatientDTO;
import com.medicare.ehr.entity.Patient;
import com.medicare.ehr.exception.ResourceNotFoundException;
import com.medicare.ehr.repository.PatientRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<PatientDTO> getAllPatients() {
        List<Patient> patients = patientRepository.findAll();
        return patients.stream()
                .map(patient -> modelMapper.map(patient, PatientDTO.class))
                .collect(Collectors.toList());
    }

    public Page<PatientDTO> getAllPatients(Pageable pageable) {
        Page<Patient> patients = patientRepository.findAll(pageable);
        return patients.map(patient -> modelMapper.map(patient, PatientDTO.class));
    }

    public PatientDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return modelMapper.map(patient, PatientDTO.class);
    }

    public PatientDTO getPatientByEmail(String email) {
        Patient patient = patientRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with email: " + email));
        return modelMapper.map(patient, PatientDTO.class);
    }

    public PatientDTO createPatient(PatientDTO patientDTO) {
        // Check if patient with email already exists
        if (patientDTO.getEmail() != null && patientRepository.findByEmail(patientDTO.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Patient with email " + patientDTO.getEmail() + " already exists");
        }

        // Check if patient with phone already exists
        if (patientRepository.findByPhone(patientDTO.getPhone()).isPresent()) {
            throw new IllegalArgumentException("Patient with phone " + patientDTO.getPhone() + " already exists");
        }

        Patient patient = modelMapper.map(patientDTO, Patient.class);
        patient.setStatus(Patient.PatientStatus.ACTIVE);
        Patient savedPatient = patientRepository.save(patient);
        return modelMapper.map(savedPatient, PatientDTO.class);
    }

    public PatientDTO updatePatient(Long id, PatientDTO patientDTO) {
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));

        // Check if email is being changed and if new email already exists
        if (patientDTO.getEmail() != null && !patientDTO.getEmail().equals(existingPatient.getEmail())) {
            if (patientRepository.findByEmail(patientDTO.getEmail()).isPresent()) {
                throw new IllegalArgumentException("Patient with email " + patientDTO.getEmail() + " already exists");
            }
        }

        // Check if phone is being changed and if new phone already exists
        if (!patientDTO.getPhone().equals(existingPatient.getPhone())) {
            if (patientRepository.findByPhone(patientDTO.getPhone()).isPresent()) {
                throw new IllegalArgumentException("Patient with phone " + patientDTO.getPhone() + " already exists");
            }
        }

        // Update fields
        existingPatient.setFirstName(patientDTO.getFirstName());
        existingPatient.setLastName(patientDTO.getLastName());
        existingPatient.setDateOfBirth(patientDTO.getDateOfBirth());
        existingPatient.setGender(patientDTO.getGender());
        existingPatient.setPhone(patientDTO.getPhone());
        existingPatient.setEmail(patientDTO.getEmail());
        existingPatient.setAddress(patientDTO.getAddress());
        existingPatient.setEmergencyContactName(patientDTO.getEmergencyContactName());
        existingPatient.setEmergencyContactPhone(patientDTO.getEmergencyContactPhone());
        existingPatient.setBloodType(patientDTO.getBloodType());
        existingPatient.setAllergies(patientDTO.getAllergies());
        existingPatient.setMedicalConditions(patientDTO.getMedicalConditions());
        
        if (patientDTO.getStatus() != null) {
            existingPatient.setStatus(patientDTO.getStatus());
        }

        Patient updatedPatient = patientRepository.save(existingPatient);
        return modelMapper.map(updatedPatient, PatientDTO.class);
    }

    public void deletePatient(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        
        // Soft delete - change status to INACTIVE instead of hard delete
        patient.setStatus(Patient.PatientStatus.INACTIVE);
        patientRepository.save(patient);
    }

    public Page<PatientDTO> searchPatients(String searchTerm, Pageable pageable) {
        Page<Patient> patients = patientRepository.findBySearchTerm(searchTerm, pageable);
        return patients.map(patient -> modelMapper.map(patient, PatientDTO.class));
    }

    public List<PatientDTO> getPatientsByStatus(Patient.PatientStatus status) {
        List<Patient> patients = patientRepository.findByStatus(status);
        return patients.stream()
                .map(patient -> modelMapper.map(patient, PatientDTO.class))
                .collect(Collectors.toList());
    }

    public Long getPatientCountByStatus(Patient.PatientStatus status) {
        return patientRepository.countByStatus(status);
    }

    public List<PatientDTO> getPatientsByGender(Patient.Gender gender) {
        List<Patient> patients = patientRepository.findByGender(gender);
        return patients.stream()
                .map(patient -> modelMapper.map(patient, PatientDTO.class))
                .collect(Collectors.toList());
    }
}