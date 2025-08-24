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
public interface SlotService {

	public SuccessResponse saveOrUpdateSlot(SlotDTO slotDTO );

	public SuccessResponse getAllSlot();

	public SuccessResponse getSlotById(Long id);

	public SuccessResponse deleteSlot(Long id);

//	public SuccessResponse getByName(String student_name);


}
