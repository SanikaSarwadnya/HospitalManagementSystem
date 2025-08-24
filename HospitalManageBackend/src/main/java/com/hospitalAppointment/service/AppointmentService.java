package com.hospitalAppointment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.dto.AppointmentDTO;
import com.hospitalAppointment.enums.Booking_Status;
import com.hospitalAppointment.response.SuccessResponse;

@Service
public interface AppointmentService {

	public SuccessResponse saveOrUpdateAppointment(AppointmentDTO appointmentDTO);

	public SuccessResponse getAllAppointment();

	public SuccessResponse getAppointmentById(Long id);

	public SuccessResponse deleteAppointment(Long id);

	public SuccessResponse completeAppointmentById(Long id);

	SuccessResponse getAllAppointments(int pageNo, int pageSize, String sortBy, String order);

//	SuccessResponse getByDate(String appointment_date);

	SuccessResponse getByBookingStatus(Booking_Status booking_Status);

	SuccessResponse getAppointmentByPatientId(Long id);

	SuccessResponse getByDate(String appointment_date, Long doctor_id);

	SuccessResponse getAllCounterAppointment();

//	SuccessResponse checkAppointmentStatus(Long id);


}
