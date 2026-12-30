
package com.example.hospitalmanagement.dto.response;

import java.math.BigDecimal;

public class DoctorResponse {

    private Long id;
    private String name;
    private String email;
    private String specialization;
    private BigDecimal consultationFee;
    private boolean active;

    public DoctorResponse(Long id, String name, String email,
                          String specialization,
                          BigDecimal consultationFee,
                          boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getSpecialization() {
        return specialization;
    }

    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public boolean isActive() {
        return active;
    }
}
