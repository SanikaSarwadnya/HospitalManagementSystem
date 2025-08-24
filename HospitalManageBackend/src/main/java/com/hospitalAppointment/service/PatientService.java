package com.hospitalAppointment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.dto.LoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.response.SuccessResponse;

@Service
public interface PatientService {

	public SuccessResponse saveOrUpdatePatient(PatientDTO studentDTO, MultipartFile profileImage);

	public SuccessResponse getAllPatients();

	public SuccessResponse getPatientById(Long id);

	public SuccessResponse deletePatient(Long id);

	public SuccessResponse getByName(String student_name);

	public SuccessResponse patientLogin(LoginRequest loginRequest);

	public SuccessResponse changePassword(LoginRequest loginRequest);

	SuccessResponse sendOtpOnMobile(String patient_mobile);

	SuccessResponse getPatientByMobile(String patient_mobile);

}
