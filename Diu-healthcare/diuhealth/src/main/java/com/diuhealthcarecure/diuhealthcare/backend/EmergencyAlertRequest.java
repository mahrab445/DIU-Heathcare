package com.diuhealthcarecure.diuhealthcare.backend;

import lombok.Data;

@Data
public class EmergencyAlertRequest {
    private Long patientId;
    private String patientName;
    private double latitude;
    private double longitude;
}
