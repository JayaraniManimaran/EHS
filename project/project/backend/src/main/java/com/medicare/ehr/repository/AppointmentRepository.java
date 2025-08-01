package com.medicare.ehr.repository;

import com.medicare.ehr.entity.Appointment;
import com.medicare.ehr.entity.Doctor;
import com.medicare.ehr.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatient(Patient patient);

    List<Appointment> findByDoctor(Doctor doctor);

    List<Appointment> findByStatus(Appointment.AppointmentStatus status);

    @Query("SELECT a FROM Appointment a WHERE a.appointmentDateTime BETWEEN :startDate AND :endDate")
    List<Appointment> findByAppointmentDateTimeBetween(@Param("startDate") LocalDateTime startDate,
                                                      @Param("endDate") LocalDateTime endDate);

    @Query("SELECT a FROM Appointment a WHERE a.doctor = :doctor AND " +
           "a.appointmentDateTime BETWEEN :startDate AND :endDate AND " +
           "a.status NOT IN ('CANCELLED', 'NO_SHOW')")
    List<Appointment> findDoctorAppointmentsBetween(@Param("doctor") Doctor doctor,
                                                   @Param("startDate") LocalDateTime startDate,
                                                   @Param("endDate") LocalDateTime endDate);

    @Query("SELECT a FROM Appointment a WHERE a.patient = :patient AND " +
           "a.appointmentDateTime BETWEEN :startDate AND :endDate")
    List<Appointment> findPatientAppointmentsBetween(@Param("patient") Patient patient,
                                                    @Param("startDate") LocalDateTime startDate,
                                                    @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.status = :status")
    Long countByStatus(@Param("status") Appointment.AppointmentStatus status);

    @Query("SELECT a FROM Appointment a WHERE DATE(a.appointmentDateTime) = CURRENT_DATE")
    List<Appointment> findTodaysAppointments();

    @Query("SELECT a FROM Appointment a WHERE a.doctor = :doctor AND DATE(a.appointmentDateTime) = CURRENT_DATE")
    List<Appointment> findTodaysAppointmentsByDoctor(@Param("doctor") Doctor doctor);

    @Query("SELECT a FROM Appointment a WHERE " +
           "a.appointmentDateTime >= :now AND " +
           "a.appointmentDateTime <= :reminderTime AND " +
           "a.status = 'CONFIRMED'")
    List<Appointment> findUpcomingAppointmentsForReminder(@Param("now") LocalDateTime now,
                                                         @Param("reminderTime") LocalDateTime reminderTime);

    Page<Appointment> findByPatientOrderByAppointmentDateTimeDesc(Patient patient, Pageable pageable);

    Page<Appointment> findByDoctorOrderByAppointmentDateTimeDesc(Doctor doctor, Pageable pageable);
}