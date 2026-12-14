package com.mediassist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mediassist.entity.Doctor;
import com.mediassist.entity.User;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    boolean existsByUser(User user);

}
