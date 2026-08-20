package com.diuhealthcarecure.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.diuhealthcarecure.backend.model.Doctor;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
