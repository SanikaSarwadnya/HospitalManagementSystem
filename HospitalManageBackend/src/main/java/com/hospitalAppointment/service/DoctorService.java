package com.hospitalAppointment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.dto.DoctorDTO;
import com.hospitalAppointment.dto.DoctorLoginRequest;
import com.hospitalAppointment.dto.LoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.model.Doctor;
import com.hospitalAppointment.response.SuccessResponse;

@Service
public interface DoctorService {


	public SuccessResponse getAllDoctor();

	public SuccessResponse getDoctorById(Long id);

	public SuccessResponse deleteDoctor(Long id);

	SuccessResponse UpdateDoctor(DoctorDTO doctorDTO, MultipartFile profileImage);

	SuccessResponse changePassword(DoctorLoginRequest loginRequest);

	SuccessResponse doctorLogin(DoctorLoginRequest loginRequest);

	SuccessResponse changesByStatus(Doctor doctor);

	SuccessResponse sendEmailOnDoctorMobile(String doctor_mobile);

	SuccessResponse getByDoctorMobile(String doctor_mobile);

}
