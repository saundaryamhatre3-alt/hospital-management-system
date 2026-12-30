
package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.dto.request.AppointmentRequest;
import com.example.hospitalmanagement.dto.response.AppointmentResponse;
import com.example.hospitalmanagement.service.AppointmentService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(
            AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Book an appointment
    @PostMapping
    public AppointmentResponse bookAppointment(
            @Valid @RequestBody AppointmentRequest request) {
        return appointmentService.bookAppointment(request);
    }

    // View patient's appointments
    @GetMapping("/my")
    public List<AppointmentResponse> getMyAppointments() {
        return appointmentService.getMyAppointments();
    }

    // View doctor's appointments
    @GetMapping("/doctor/my")
    public List<AppointmentResponse> getDoctorAppointments() {
        return appointmentService.getDoctorAppointments();
    }

    // Cancel an appointment
    @PatchMapping("/{id}/cancel")
    public AppointmentResponse cancelAppointment(
            @PathVariable Long id) {
        return appointmentService.cancelAppointment(id);
    }

    // Complete an appointment
    @PatchMapping("/{id}/complete")
    public AppointmentResponse completeAppointment(
            @PathVariable Long id) {
        return appointmentService.completeAppointment(id);
    }
}
