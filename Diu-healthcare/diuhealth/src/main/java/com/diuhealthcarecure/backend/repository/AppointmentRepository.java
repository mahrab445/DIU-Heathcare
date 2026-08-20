package com.diuhealthcarecure.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.diuhealthcarecure.backend.model.Appointment;
import java.time.LocalDate;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    long countByAppointmentDate(LocalDate date);
}
