package com.mediassist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mediassist.entity.MedicalReport;
import com.mediassist.entity.Patient;

public interface MedicalReportRepository
        extends JpaRepository<MedicalReport, Long> {

    List<MedicalReport> findByPatient(Patient patient);
}