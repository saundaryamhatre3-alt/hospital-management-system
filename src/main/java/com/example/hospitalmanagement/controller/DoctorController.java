
package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.dto.request.DoctorRequest;
import com.example.hospitalmanagement.dto.response.DoctorResponse;
import com.example.hospitalmanagement.service.DoctorService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    public DoctorResponse addDoctor(
            @Valid @RequestBody DoctorRequest request) {
        return doctorService.addDoctor(request);
    }

    @GetMapping
    public List<DoctorResponse> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/active")
    public List<DoctorResponse> getActiveDoctors() {
        return doctorService.getActiveDoctors();
    }
}
