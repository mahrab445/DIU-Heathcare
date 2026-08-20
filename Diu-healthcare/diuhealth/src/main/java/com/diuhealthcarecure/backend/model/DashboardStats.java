package com.diuhealthcarecure.backend.model;

public class DashboardStats {
    private long totalPatients;
    private long activeDoctors;
    private long appointmentsToday;
    private double bedOccupancy;
    
    // Getters and setters
    public long getTotalPatients() {
        return totalPatients;
    }

    public void setTotalPatients(long totalPatients) {
        this.totalPatients = totalPatients;
    }

    public long getActiveDoctors() {
        return activeDoctors;
    }

    public void setActiveDoctors(long activeDoctors) {
        this.activeDoctors = activeDoctors;
    }

    public long getAppointmentsToday() {
        return appointmentsToday;
    }

    public void setAppointmentsToday(long appointmentsToday) {
        this.appointmentsToday = appointmentsToday;
    }

    public double getBedOccupancy() {
        return bedOccupancy;
    }

    public void setBedOccupancy(double bedOccupancy) {
        this.bedOccupancy = bedOccupancy;
    }
}
