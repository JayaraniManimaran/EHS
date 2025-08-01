package com.medicare.ehr.service;

import com.medicare.ehr.dto.DoctorDTO;
import com.medicare.ehr.entity.Doctor;
import com.medicare.ehr.exception.ResourceNotFoundException;
import com.medicare.ehr.repository.DoctorRepository;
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
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<DoctorDTO> getAllDoctors() {
        List<Doctor> doctors = doctorRepository.findAll();
        return doctors.stream()
                .map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
                .collect(Collectors.toList());
    }

    public Page<DoctorDTO> getAllDoctors(Pageable pageable) {
        Page<Doctor> doctors = doctorRepository.findAll(pageable);
        return doctors.map(doctor -> modelMapper.map(doctor, DoctorDTO.class));
    }

    public DoctorDTO getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        return modelMapper.map(doctor, DoctorDTO.class);
    }

    public DoctorDTO getDoctorByEmail(String email) {
        Doctor doctor = doctorRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with email: " + email));
        return modelMapper.map(doctor, DoctorDTO.class);
    }

    public DoctorDTO getDoctorByLicenseNumber(String licenseNumber) {
        Doctor doctor = doctorRepository.findByLicenseNumber(licenseNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with license number: " + licenseNumber));
        return modelMapper.map(doctor, DoctorDTO.class);
    }

    public DoctorDTO createDoctor(DoctorDTO doctorDTO) {
        // Check if doctor with email already exists
        if (doctorRepository.findByEmail(doctorDTO.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Doctor with email " + doctorDTO.getEmail() + " already exists");
        }

        // Check if doctor with license number already exists
        if (doctorRepository.findByLicenseNumber(doctorDTO.getLicenseNumber()).isPresent()) {
            throw new IllegalArgumentException("Doctor with license number " + doctorDTO.getLicenseNumber() + " already exists");
        }

        Doctor doctor = modelMapper.map(doctorDTO, Doctor.class);
        doctor.setStatus(Doctor.DoctorStatus.AVAILABLE);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return modelMapper.map(savedDoctor, DoctorDTO.class);
    }

    public DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO) {
        Doctor existingDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));

        // Check if email is being changed and if new email already exists
        if (!doctorDTO.getEmail().equals(existingDoctor.getEmail())) {
            if (doctorRepository.findByEmail(doctorDTO.getEmail()).isPresent()) {
                throw new IllegalArgumentException("Doctor with email " + doctorDTO.getEmail() + " already exists");
            }
        }

        // Check if license number is being changed and if new license number already exists
        if (!doctorDTO.getLicenseNumber().equals(existingDoctor.getLicenseNumber())) {
            if (doctorRepository.findByLicenseNumber(doctorDTO.getLicenseNumber()).isPresent()) {
                throw new IllegalArgumentException("Doctor with license number " + doctorDTO.getLicenseNumber() + " already exists");
            }
        }

        // Update fields
        existingDoctor.setFirstName(doctorDTO.getFirstName());
        existingDoctor.setLastName(doctorDTO.getLastName());
        existingDoctor.setSpecialty(doctorDTO.getSpecialty());
        existingDoctor.setLicenseNumber(doctorDTO.getLicenseNumber());
        existingDoctor.setEmail(doctorDTO.getEmail());
        existingDoctor.setPhone(doctorDTO.getPhone());
        existingDoctor.setYearsOfExperience(doctorDTO.getYearsOfExperience());
        existingDoctor.setQualifications(doctorDTO.getQualifications());
        existingDoctor.setConsultationFee(doctorDTO.getConsultationFee());
        
        if (doctorDTO.getStatus() != null) {
            existingDoctor.setStatus(doctorDTO.getStatus());
        }

        Doctor updatedDoctor = doctorRepository.save(existingDoctor);
        return modelMapper.map(updatedDoctor, DoctorDTO.class);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        
        // Soft delete - change status to UNAVAILABLE instead of hard delete
        doctor.setStatus(Doctor.DoctorStatus.UNAVAILABLE);
        doctorRepository.save(doctor);
    }

    public Page<DoctorDTO> searchDoctors(String searchTerm, Pageable pageable) {
        Page<Doctor> doctors = doctorRepository.findBySearchTerm(searchTerm, pageable);
        return doctors.map(doctor -> modelMapper.map(doctor, DoctorDTO.class));
    }

    public List<DoctorDTO> getDoctorsBySpecialty(String specialty) {
        List<Doctor> doctors = doctorRepository.findBySpecialty(specialty);
        return doctors.stream()
                .map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
                .collect(Collectors.toList());
    }

    public List<DoctorDTO> getDoctorsByStatus(Doctor.DoctorStatus status) {
        List<Doctor> doctors = doctorRepository.findByStatus(status);
        return doctors.stream()
                .map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
                .collect(Collectors.toList());
    }

    public List<DoctorDTO> getAvailableDoctorsBySpecialty(String specialty) {
        List<Doctor> doctors = doctorRepository.findBySpecialtyAndStatus(specialty, Doctor.DoctorStatus.AVAILABLE);
        return doctors.stream()
                .map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
                .collect(Collectors.toList());
    }

    public Long getDoctorCountByStatus(Doctor.DoctorStatus status) {
        return doctorRepository.countByStatus(status);
    }

    public List<String> getAllSpecialties() {
        return doctorRepository.findAllSpecialties();
    }

    public List<DoctorDTO> getDoctorsByMinimumExperience(Integer minExperience) {
        List<Doctor> doctors = doctorRepository.findByMinimumExperience(minExperience);
        return doctors.stream()
                .map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
                .collect(Collectors.toList());
    }
}