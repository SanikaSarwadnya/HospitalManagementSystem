
package com.hospitalAppointment.serviceImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.RandomAccess;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.dto.LoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.dto.PatientLoginResponse;
import com.hospitalAppointment.model.Patient;
import com.hospitalAppointment.model.StoredImages;
import com.hospitalAppointment.repository.PatientRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.PatientService;
import com.hospitalAppointment.service.S3StorageService;

@Service
public class PatientServiceImple implements PatientService {

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private S3StorageService s3Storage;

	@Autowired
	private ModelMapper modelMapper;

	private SuccessResponse response = new SuccessResponse();

	@Override
	public SuccessResponse saveOrUpdatePatient(PatientDTO patientDTO, MultipartFile profileImage) {

		try {
			Optional<Patient> byEmail = patientRepository.findByEmail(patientDTO.getPatient_email());
			if (byEmail.isPresent() && !byEmail.get().getPatient_id().equals(patientDTO.getPatient_id())) {
				response.emailAlreadyExist();
				return response;
			}

			Optional<Patient> byMobile = patientRepository.findByMobile(patientDTO.getPatient_mobile());
			if (byMobile.isPresent() && !byMobile.get().getPatient_id().equals(patientDTO.getPatient_id())) {
				response.mobileAlreadyExist();
				return response;
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();

			if (patientDTO.getPatient_id() != null) {
				Patient patient = modelMapper.map(patientDTO, Patient.class);

				Optional<Patient> byId = patientRepository.findById(patientDTO.getPatient_id());
				if (byId.isEmpty()) {
					response.idNotFound();
					return response;
				}
				Patient existingPatient = byId.get();
				if (profileImage != null && !profileImage.isEmpty()) {
					if (patient.getProfile_image_link() != null) {
						s3Storage.deleteFile(patient.getProfile_image_link());
					}

					StoredImages storedImages = s3Storage.storeFile(profileImage.getOriginalFilename(),
							profileImage.getInputStream(), profileImage.getSize(), 1);
					patient.setProfile_image_link(storedImages.getImg_link());
					patient.setProfile_image_name(storedImages.getImage_name());
				}

				else {
					patient.setProfile_image_link(existingPatient.getProfile_image_link());
					patient.setProfile_image_name(existingPatient.getProfile_image_name());
				}
				patient.setPatient_password(existingPatient.getPatient_password());
				patient.setCreation_time(existingPatient.getCreation_time());
				patient.setStatus(true);

				String dateOfBirth = patient.getDate_of_birth();
				DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");

				LocalDate birthDate = LocalDate.parse(dateOfBirth, formatter2);
				LocalDate currentDate = LocalDate.now();

				int age = Period.between(birthDate, currentDate).getYears();

				Long newAge = Long.valueOf(age);
				patient.setPatient_age(newAge);

				patientRepository.save(patient);
				PatientDTO map = modelMapper.map(patient, PatientDTO.class);
				;

				response.updateResponse(map);
				return response;
			}

			else {
				Patient patient = modelMapper.map(patientDTO, Patient.class);

				patient.setCreation_time(formatter.format(now));
				patient.setStatus(true);

				if (profileImage != null && !profileImage.isEmpty()) {
					if (patient.getProfile_image_link() != null) {
						s3Storage.deleteFile(patient.getProfile_image_link());
					}

					StoredImages storedImages = s3Storage.storeFile(profileImage.getOriginalFilename(),
							profileImage.getInputStream(), profileImage.getSize(), 1);
					patient.setProfile_image_link(storedImages.getImg_link());
					patient.setProfile_image_name(storedImages.getImage_name());
				}

				String dateOfBirth = patient.getDate_of_birth();
				DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");

				LocalDate birthDate = LocalDate.parse(dateOfBirth, formatter2);
				LocalDate currentDate = LocalDate.now();

				int age = Period.between(birthDate, currentDate).getYears();

				Long newAge = Long.valueOf(age);
				patient.setPatient_age(newAge);
				patientRepository.save(patient);

				PatientDTO map = modelMapper.map(patient, PatientDTO.class);
				;

				response.saveResponse(map);

			}

		} catch (Exception e) {
			response.setMessage("exception for image");
			System.out.println(" Exception :" + e);
		}

		return response;
	}

	@Override
	public SuccessResponse getByName(String patient_name) {
		List<Patient> patient = patientRepository.findByName(patient_name);
		if (patient.isEmpty()) {
			response.patientNotFound();
			return response;
		}

		int recordCount = patient.size();
		List<PatientDTO> patientDTOs = patient.stream().map(patients -> modelMapper.map(patients, PatientDTO.class))
				.collect(Collectors.toList());

		Map<String, Object> body = new HashMap<>();
		body.put("data", patientDTOs);
		body.put("totalRecords", recordCount);

		response.patientFound(body);
		return response;
	}

	@Override
	public SuccessResponse getAllPatients() {
		List<Patient> all = patientRepository.findAll();
		if (all.isEmpty()) {
			response.patientNotFound();
			return response;
		}

		int recordCount = all.size();
		List<PatientDTO> patientsDTOList = all.stream().map(patient -> modelMapper.map(patient, PatientDTO.class))
				.collect(Collectors.toList());

		Map<String, Object> body = new HashMap<>();
		body.put("data", patientsDTOList);
		body.put("totalRecords", recordCount);

		response.patientFound(body);
		return response;
	}

	@Override
	public SuccessResponse getPatientById(Long id) {
		Optional<Patient> patient = patientRepository.findByNewId(id);
		if (patient.isPresent()) {

			PatientDTO map = modelMapper.map(patient.get(), PatientDTO.class);
			;
			response.patientFound(map);
			return response;
		}
		response.patientNotFound();
		return response;
	}

	@Override
	public SuccessResponse deletePatient(Long id) {
		Optional<Patient> patient = patientRepository.findByNewId(id);
		if (patient.isPresent()) {
			patient.get().setStatus(false);
			patientRepository.save(patient.get());
			PatientDTO map = modelMapper.map(patient.get(), PatientDTO.class);
			;

			response.patientDeleted(map);
			return response;
		}
		response.patientNotFound();
		return response;
	}

	@Override
	public SuccessResponse patientLogin(LoginRequest loginRequest) {
		SuccessResponse response = new SuccessResponse();
		if (loginRequest == null) {
			response.invalidCrediatials();
			return response;
		}
		Optional<Patient> studentOptional = patientRepository.findByMobile(loginRequest.getPatient_mobile());
		if (!studentOptional.isPresent()) {
			response.incorrectMobile();
			return response;
		}
		Patient patient = studentOptional.get();
		if (patient.getPatient_password().equals(loginRequest.getPatient_password())) {
			PatientLoginResponse login = modelMapper.map(patient, PatientLoginResponse.class);
			response.loginSuccessfully(login);

		} else {
			response.incorrectPassword();
		}
		return response;
	}

	@Override
	public SuccessResponse changePassword(LoginRequest loginRequest) {
		SuccessResponse response = new SuccessResponse();
		if (loginRequest == null) {
			response.invalidCrediatials();
			return response;
		}
		Optional<Patient> studentOptional = patientRepository.findByEmail(loginRequest.getPatient_email());
		if (!studentOptional.isPresent()) {
			response.incorrectEmail();
			return response;
		}
		Patient patient = studentOptional.get();
		patient.setPatient_password(loginRequest.getPatient_password());
		patientRepository.save(patient);
		PatientLoginResponse changePassword = modelMapper.map(patient, PatientLoginResponse.class);
		response.passwordUpdateSuccessfully(changePassword);
		return response;
	}

	@Override
	public SuccessResponse sendOtpOnMobile(String patient_mobile) {
		if (patient_mobile == null) {
			response.patientNotFound();
			return response;
		}
		Optional<Patient> byMobile = patientRepository.findByMobile(patient_mobile);
		if(byMobile.isEmpty())
		{
			response.patientNotFound();
			return response;	
		}
		Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
             
		response.otpSendSuccessfully(otp);
		return response;
	}
	@Override
	public SuccessResponse getPatientByMobile(String patient_mobile) {
		if (patient_mobile == null) {
			response.patientNotFound();
			return response;
		}
		Optional<Patient> byMobile = patientRepository.findByMobile(patient_mobile);
		if(byMobile.isEmpty())
		{
			response.patientNotFound();
			return response;	
		}
	
		response.patientFound(byMobile.get());
		return response;
	}
	
	
}
