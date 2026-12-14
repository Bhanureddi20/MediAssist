package com.mediassist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mediassist.entity.MedicalHistory;
import com.mediassist.entity.Patient;

public interface MedicalHistoryRepository
        extends JpaRepository<MedicalHistory, Long> {

    List<MedicalHistory> findByPatient(Patient patient);
}