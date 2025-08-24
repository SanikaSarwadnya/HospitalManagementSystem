package com.hospitalAppointment.controller;

import java.util.List;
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
import com.hospitalAppointment.model.AppointmentNotification;
import com.hospitalAppointment.repository.AppointmentNotificationRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.AppointmentNotificationService;
import com.hospitalAppointment.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("HospitalAppointment/v1/appointmentNotification")
@Validated
@CrossOrigin("*")
public class AppointmentNotificationController {

	@Autowired
	private AppointmentNotificationService notificationService;

	@Autowired
	private AppointmentNotificationRepository notificationRepository;


	@GetMapping("/getAllAppointmentNotification")
	public SuccessResponse getAllAppointmentNotification() {
		return notificationService.getAllAppointmentNotifications();
	}

	@GetMapping("/getAppointmentNotificationById/{id}")
	public SuccessResponse getAppointmentNotificationById(@PathVariable Long id) {
		return notificationService.getAppointmentNotificationsById(id);
	}


	
	@GetMapping("/{notification_id}/viewNotification/{patient_id}")
	public SuccessResponse viewNotification(@PathVariable Long notification_id,@PathVariable Long patient_id)
	{
		return notificationService.markAsView(notification_id, patient_id);

	}
	
	@DeleteMapping("/deleteAllNotification")
	public SuccessResponse deleteAllNotification()
	{
		SuccessResponse response=new SuccessResponse();
		notificationRepository.deleteAll();
		 response.setMessage("All Notification Was Deleted Successfully");
		return response;

	}

	@GetMapping("/getAppointmentNotificationByDoctorId/{doctor_id}")
	public SuccessResponse getAppointmentByDoctorId(@PathVariable Long doctor_id) {
		return notificationService.getAppointmentNotificationsDoctorById(doctor_id);
	}
	
	@DeleteMapping("/deleteAppointmentNotificationById/{id}")
	public SuccessResponse deleteAppointmentNotificationById(@PathVariable Long id) {
		return notificationService.deleteAppointmentNotificationsById(id);
	}

	
	
	
}
