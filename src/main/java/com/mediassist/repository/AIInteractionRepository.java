package com.mediassist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mediassist.entity.AIInteraction;
import com.mediassist.entity.Patient;

public interface AIInteractionRepository
        extends JpaRepository<AIInteraction, Long> {

    List<AIInteraction> findByPatient(Patient patient);
}