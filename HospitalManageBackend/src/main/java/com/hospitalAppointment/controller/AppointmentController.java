package com.hospitalAppointment.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalAppointment.dto.AppointmentDTO;
import com.hospitalAppointment.enums.Booking_Status;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("HospitalAppointment/v1/appointment")
@Validated
@CrossOrigin("*")
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;

	@PostMapping("/saveOrUpdateAppointment")
	    public SuccessResponse saveOrUpdateAppointment(@Valid @RequestBody AppointmentDTO appointmentDTO) {
	    	return appointmentService.saveOrUpdateAppointment(appointmentDTO);
	    }

	@GetMapping("/getAllAppointments")
	public SuccessResponse getAllAppointment() {
		return appointmentService.getAllAppointment();
	}

	@GetMapping("/getAppointmentById/{id}")
	public SuccessResponse getAppointmentById(@PathVariable Long id) {
		return appointmentService.getAppointmentById(id);
	}

	@DeleteMapping("/deleteAppointment/{id}")
	public SuccessResponse deleteAppointment(@PathVariable Long id) {
		return appointmentService.deleteAppointment(id);
	}
	@GetMapping("/getAllAppointment")
	public SuccessResponse getAll(@RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
			@RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(value = "sortBy", defaultValue = "appointment_id", required = false) String sortBy,
			@RequestParam(value = "order", defaultValue = "ASC", required = false) String order) {
		return appointmentService.getAllAppointments(pageNo, pageSize, sortBy, order);
	}
	
	@GetMapping("{date}/getAppointmentByDate/{doctor_id}")
	public SuccessResponse getAppointmentByDate(@PathVariable String date, @PathVariable Long doctor_id)
	{
		return appointmentService.getByDate(date, doctor_id);

	}
	
	@GetMapping("/getAppointmentByStatus/{booking_Status}")
	public SuccessResponse getAppointmentByStatus(@PathVariable Booking_Status booking_Status)
	{
		return appointmentService.getByBookingStatus(booking_Status);

	}

	@GetMapping("/getAppointmentByPatientId/{patient_id}")
	public SuccessResponse getAppointmentByPatientId(@PathVariable Long patient_id) {
		return appointmentService.getAppointmentByPatientId(patient_id);
	}
	
	@GetMapping("/completeAppointment/{booking_id}")
	public SuccessResponse completeAppointment(@PathVariable Long booking_id)
	{
		return appointmentService.completeAppointmentById(booking_id);

	}
	
	@GetMapping("/getAllCounterAppointments")
	public SuccessResponse getAllCounterAppointments() {
		return appointmentService.getAllCounterAppointment();
	}

	
	
}
