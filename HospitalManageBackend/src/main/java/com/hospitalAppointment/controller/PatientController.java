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
import com.hospitalAppointment.dto.LoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.model.Mail;
import com.hospitalAppointment.model.Patient;
import com.hospitalAppointment.repository.PatientRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.PatientService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("HospitalAppointment/v1/patient")
@Validated
@CrossOrigin("*")  
public class PatientController {
	
	 @Autowired
	    private PatientService patientService;
	 
		
	 @Autowired
	    private PatientRepository patientRepository;
	 
		@Autowired
		private MailService mailService;

	    @PostMapping("/saveOrUpdatePatient")
	    public SuccessResponse saveOrUpdatePatient(@Valid @ModelAttribute PatientDTO patientDTO, 
	                                               @RequestParam(value = "profileImage", required = false) MultipartFile profileImage) {
	        return patientService.saveOrUpdatePatient(patientDTO, profileImage);
	    }
	    
	    

	    @GetMapping("/getByName/{patient_name}")
	    public SuccessResponse getByName(@PathVariable String patient_name) {
	        return patientService.getByName(patient_name);
	    }

	    @GetMapping("/getAllPatients")
	    public SuccessResponse getAllPatients() {
	        return patientService.getAllPatients();
	    }

	    @GetMapping("/getByPatientId/{id}")
	    public SuccessResponse getPatientById(@PathVariable Long id) {
	        return patientService.getPatientById(id);
	    }

	    @DeleteMapping("/deletePatient/{id}")
	    public SuccessResponse deletePatient(@PathVariable Long id) {
	        return patientService.deletePatient(id);
	    }
	    @PostMapping("/login")
	    public SuccessResponse login(@RequestBody LoginRequest loginRequest) {
	        return patientService.patientLogin(loginRequest);
	    }
	    
	    @PostMapping("/changePassword")
	    public SuccessResponse changePassword(@RequestBody LoginRequest loginRequest) {
	        return patientService.changePassword(loginRequest);
	    }
	    
	    @PostMapping("/sendEmail")
		public SuccessResponse sendEmail(@RequestBody Mail info) {
			Mail mail = new Mail();
			SuccessResponse response = new SuccessResponse();
			Optional<Patient> byEmail = patientRepository.findByEmail(info.getMailTo());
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

	    @GetMapping("/sendOtpOnMobile/{patient_mobile}")
	    public SuccessResponse sendOtpONMobile(@PathVariable String patient_mobile) {
	        return patientService.sendOtpOnMobile(patient_mobile);
	    }
	    
	    @GetMapping("/getByPatientMobile/{patient_mobile}")
	    public SuccessResponse getByPatientMobile(@PathVariable String patient_mobile) {
	        return patientService.getPatientByMobile(patient_mobile);
	    }
   
}
	