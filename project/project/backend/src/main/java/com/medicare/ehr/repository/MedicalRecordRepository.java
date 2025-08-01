package com.medicare.ehr.repository;

import com.medicare.ehr.entity.Doctor;
import com.medicare.ehr.entity.MedicalRecord;
import com.medicare.ehr.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    List<MedicalRecord> findByPatient(Patient patient);

    List<MedicalRecord> findByDoctor(Doctor doctor);

    List<MedicalRecord> findByRecordType(MedicalRecord.RecordType recordType);

    List<MedicalRecord> findByStatus(MedicalRecord.RecordStatus status);

    @Query("SELECT mr FROM MedicalRecord mr WHERE mr.recordDate BETWEEN :startDate AND :endDate")
    List<MedicalRecord> findByRecordDateBetween(@Param("startDate") LocalDate startDate,
                                               @Param("endDate") LocalDate endDate);

    @Query("SELECT mr FROM MedicalRecord mr WHERE mr.patient = :patient AND mr.status = :status")
    List<MedicalRecord> findByPatientAndStatus(@Param("patient") Patient patient,
                                              @Param("status") MedicalRecord.RecordStatus status);

    @Query("SELECT mr FROM MedicalRecord mr WHERE " +
           "LOWER(mr.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(mr.diagnosis) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<MedicalRecord> findBySearchTerm(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT COUNT(mr) FROM MedicalRecord mr WHERE mr.recordType = :recordType")
    Long countByRecordType(@Param("recordType") MedicalRecord.RecordType recordType);

    @Query("SELECT mr FROM MedicalRecord mr WHERE mr.patient = :patient ORDER BY mr.recordDate DESC")
    List<MedicalRecord> findByPatientOrderByRecordDateDesc(@Param("patient") Patient patient);

    @Query("SELECT mr FROM MedicalRecord mr WHERE mr.doctor = :doctor ORDER BY mr.recordDate DESC")
    List<MedicalRecord> findByDoctorOrderByRecordDateDesc(@Param("doctor") Doctor doctor);

    Page<MedicalRecord> findByPatientOrderByRecordDateDesc(Patient patient, Pageable pageable);

    @Query("SELECT mr FROM MedicalRecord mr WHERE mr.patient = :patient AND mr.recordType = :recordType")
    List<MedicalRecord> findByPatientAndRecordType(@Param("patient") Patient patient,
                                                  @Param("recordType") MedicalRecord.RecordType recordType);
}