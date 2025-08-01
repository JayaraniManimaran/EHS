package com.medicare.ehr.repository;

import com.medicare.ehr.entity.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Optional<Doctor> findByEmail(String email);

    Optional<Doctor> findByLicenseNumber(String licenseNumber);

    List<Doctor> findBySpecialty(String specialty);

    List<Doctor> findByStatus(Doctor.DoctorStatus status);

    @Query("SELECT d FROM Doctor d WHERE " +
           "LOWER(d.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(d.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(d.specialty) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Doctor> findBySearchTerm(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT d FROM Doctor d WHERE d.specialty = :specialty AND d.status = :status")
    List<Doctor> findBySpecialtyAndStatus(@Param("specialty") String specialty, 
                                         @Param("status") Doctor.DoctorStatus status);

    @Query("SELECT COUNT(d) FROM Doctor d WHERE d.status = :status")
    Long countByStatus(@Param("status") Doctor.DoctorStatus status);

    @Query("SELECT DISTINCT d.specialty FROM Doctor d ORDER BY d.specialty")
    List<String> findAllSpecialties();

    @Query("SELECT d FROM Doctor d WHERE d.yearsOfExperience >= :minExperience")
    List<Doctor> findByMinimumExperience(@Param("minExperience") Integer minExperience);
}