package com.diuhealthcarecure.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.diuhealthcarecure.backend.model.DashboardStats;
import com.diuhealthcarecure.backend.repository.UserRepository;
import com.diuhealthcarecure.backend.repository.DoctorRepository;
import com.diuhealthcarecure.backend.repository.AppointmentRepository;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AdminDashboardService {
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public DashboardStats getDashboardStats() {
        DashboardStats stats = new DashboardStats();
        
        // Get total patients (users with ROLE_PATIENT)
        long patientCount = userRepository.countByRole("ROLE_PATIENT");
        stats.setTotalPatients(patientCount);

        // Get active doctors count
        long doctorCount = doctorRepository.count();
        stats.setActiveDoctors(doctorCount);

        // Get today's appointments
        LocalDate today = LocalDate.now();
        long todayAppointments = appointmentRepository.countByAppointmentDate(today);
        stats.setAppointmentsToday(todayAppointments);

        // Calculate bed occupancy (if you have bed management)
        // For now, we'll set it to 0 since bed management isn't implemented yet
        stats.setBedOccupancy(0.0);

        return stats;
    }
}
