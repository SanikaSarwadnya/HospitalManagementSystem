package com.hospitalAppointment.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.configuration.MailService;
import com.hospitalAppointment.dto.DoctorDTO;
import com.hospitalAppointment.dto.DoctorLoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.model.Doctor;
import com.hospitalAppointment.model.Mail;
import com.hospitalAppointment.repository.DoctorRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("HospitalAppointment/v1/doctor")
@Validated
@CrossOrigin("*")
public class DoctorController {

	@Autowired
	private DoctorService doctorService;

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private MailService mailService;

	@PostMapping("/updateDoctor")
	public SuccessResponse saveOrUpdateDoctor(@Valid @ModelAttribute DoctorDTO doctorDTO,
			@RequestParam(value = "profileImage", required = false) MultipartFile profileImage) {
		return doctorService.UpdateDoctor(doctorDTO, profileImage);
	}

	@PostMapping("/changeStatus")
	public SuccessResponse changeStatus(@Valid @ModelAttribute Doctor doctor) {

		return doctorService.changesByStatus(doctor);
	}

	@GetMapping("/getAllDoctors")
	public SuccessResponse getAllDoctor() {
		return doctorService.getAllDoctor();
	}

	@GetMapping("/getByDoctorId/{id}")
	public SuccessResponse getDoctorById(@PathVariable Long id) {
		return doctorService.getDoctorById(id);
	}

	@DeleteMapping("/deleteDoctor/{id}")
	public SuccessResponse deletePatient(@PathVariable Long id) {
		return doctorService.deleteDoctor(id);
	}

	@PostMapping("/loginDoctor")
	public SuccessResponse login(@RequestBody DoctorLoginRequest loginRequest) {
		return doctorService.doctorLogin(loginRequest);
	}

	@PostMapping("/changeDoctorPassword")
	public SuccessResponse changePassword(@RequestBody DoctorLoginRequest loginRequest) {
		return doctorService.changePassword(loginRequest);
	}

	@PostMapping("/sendEmail")
	public SuccessResponse sendEmail(@RequestBody Mail info) {
		Mail mail = new Mail();
		SuccessResponse response = new SuccessResponse();
		Optional<Doctor> byEmail = doctorRepository.findByEmail(info.getMailTo());
		if (byEmail.isPresent()) {
			int randomNumber = (int) (Math.random() * 900000) + 100000;
			mail.setMailFrom("infotechgenius42@gmail.com");
			mail.setMailTo(info.getMailTo());
			mail.setMailSubject("OTP for forget Password");
			mail.setMailContent("Hello Mail send Successfully. Your OTP is : " + randomNumber);
			mailService.sendEmail(mail);
			response.sendEmailSuccessfully(randomNumber);
			return response;
		} else {
			response.emailNotSend();
			return response;
		}
	}

	@GetMapping("/sendOtpOnMobile/{doctor_mobile}")
	public SuccessResponse sendEmailOnDoctorMobile(@PathVariable String doctor_mobile) {
		return doctorService.sendEmailOnDoctorMobile(doctor_mobile);
	}
	
	@GetMapping("/getDoctorByMobile/{doctor_mobile}")
	public SuccessResponse getDoctorByMobile(@PathVariable String doctor_mobile) {
		return doctorService.getByDoctorMobile(doctor_mobile);
	}

}
