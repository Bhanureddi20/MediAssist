package com.mediassist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mediassist.entity.Patient;
import com.mediassist.entity.User;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    boolean existsByUser(User user);

}