
package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.dto.request.AppointmentRequest;
import com.example.hospitalmanagement.dto.response.AppointmentResponse;
import com.example.hospitalmanagement.entity.Appointment;
import com.example.hospitalmanagement.entity.Doctor;
import com.example.hospitalmanagement.entity.User;
import com.example.hospitalmanagement.enums.AppointmentStatus;
import com.example.hospitalmanagement.repository.AppointmentRepository;
import com.example.hospitalmanagement.repository.DoctorRepository;
import com.example.hospitalmanagement.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            UserRepository userRepository) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    private User getLoggedInUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User not found"));
    }

    @Transactional
    public AppointmentResponse bookAppointment(AppointmentRequest request) {

        User patient = getLoggedInUser();

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor not found"));

        if (!doctor.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Doctor is inactive");
        }

        if (!request.getAppointmentDateTime().isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Appointment must be in the future");
        }

        boolean occupied = appointmentRepository
                .existsByDoctorIdAndAppointmentDateTimeAndStatus(
                        doctor.getId(),
                        request.getAppointmentDateTime(),
                        AppointmentStatus.BOOKED);

        if (occupied) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This appointment slot is already booked");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDateTime(
                request.getAppointmentDateTime());
        appointment.setReason(request.getReason());
        appointment.setStatus(AppointmentStatus.BOOKED);

        return convertToResponse(
                appointmentRepository.save(appointment));
    }

    public List<AppointmentResponse> getMyAppointments() {

        User patient = getLoggedInUser();

        return appointmentRepository.findByPatientId(patient.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<AppointmentResponse> getDoctorAppointments() {

        User user = getLoggedInUser();

        Doctor doctor = doctorRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor profile not found"));

        return appointmentRepository.findByDoctorId(doctor.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Transactional
    public AppointmentResponse cancelAppointment(Long id) {

        User patient = getLoggedInUser();

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Appointment not found"));

        if (!appointment.getPatient().getId().equals(patient.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot cancel another patient's appointment");
        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only booked appointments can be cancelled");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);

        return convertToResponse(appointmentRepository.save(appointment));
    }

    @Transactional
    public AppointmentResponse completeAppointment(Long id) {

        User user = getLoggedInUser();

        Doctor doctor = doctorRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor profile not found"));

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Appointment not found"));

        if (!appointment.getDoctor().getId().equals(doctor.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot complete another doctor's appointment");
        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only booked appointments can be completed");
        }

        appointment.setStatus(AppointmentStatus.COMPLETED);

        return convertToResponse(appointmentRepository.save(appointment));
    }

    private AppointmentResponse convertToResponse(Appointment appointment) {

        return new AppointmentResponse(
                appointment.getId(),
                appointment.getDoctor().getId(),
                appointment.getDoctor().getUser().getName(),
                appointment.getPatient().getName(),
                appointment.getAppointmentDateTime(),
                appointment.getReason(),
                appointment.getStatus()
        );
    }
}

