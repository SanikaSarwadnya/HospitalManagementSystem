package com.hospitalAppointment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.dto.AppointmentDTO;
import com.hospitalAppointment.dto.LoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.dto.SlotDTO;
import com.hospitalAppointment.response.SuccessResponse;

@Service
public interface AppointmentNotificationService {


	public SuccessResponse getAllAppointmentNotifications();

	public SuccessResponse getAppointmentNotificationsById(Long id);

	public SuccessResponse markAsView(Long appointment_notification_id, Long patient_id);

	SuccessResponse getAppointmentNotificationsDoctorById(Long doctor_id);

	SuccessResponse deleteAppointmentNotificationsById(Long id);



}
