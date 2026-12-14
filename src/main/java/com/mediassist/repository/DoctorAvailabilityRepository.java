
package com.mediassist.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mediassist.entity.DoctorAvailability;


public interface DoctorAvailabilityRepository
        extends JpaRepository<DoctorAvailability, Long> {

    // Find availability by doctor
    List<DoctorAvailability> findByDoctor_DoctorId(Long doctorId);

    // Find availability by doctor and date
    List<DoctorAvailability> findByDoctor_DoctorIdAndAvailableDate(
            Long doctorId, LocalDate availableDate);
}
