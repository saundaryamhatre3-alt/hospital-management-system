
package com.example.hospitalmanagement.dto.response;

import com.example.hospitalmanagement.enums.AppointmentStatus;
import java.time.LocalDateTime;

public class AppointmentResponse {

    private Long id;
    private Long doctorId;
    private String doctorName;
    private String patientName;
    private LocalDateTime appointmentDateTime;
    private String reason;
    private AppointmentStatus status;

    public AppointmentResponse(Long id, Long doctorId,
            String doctorName, String patientName,
            LocalDateTime appointmentDateTime,
            String reason, AppointmentStatus status) {

        this.id = id;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.patientName = patientName;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getPatientName() {
        return patientName;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public String getReason() {
        return reason;
    }

    public AppointmentStatus getStatus() {
        return status;
    }
}
