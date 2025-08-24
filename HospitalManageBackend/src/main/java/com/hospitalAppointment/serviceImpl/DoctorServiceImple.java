
package com.hospitalAppointment.serviceImpl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.dto.DoctorDTO;
import com.hospitalAppointment.dto.DoctorLoginRequest;
import com.hospitalAppointment.dto.DoctorLoginResponse;
import com.hospitalAppointment.dto.LoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.dto.PatientLoginResponse;
import com.hospitalAppointment.model.Doctor;
import com.hospitalAppointment.model.Patient;
import com.hospitalAppointment.model.StoredImages;
import com.hospitalAppointment.repository.DoctorRepository;
import com.hospitalAppointment.repository.PatientRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.DoctorService;
import com.hospitalAppointment.service.PatientService;
import com.hospitalAppointment.service.S3StorageService;

@Service
public class DoctorServiceImple implements DoctorService {

	@Autowired
	private DoctorRepository doctorRepository ;

	@Autowired
	private S3StorageService s3Storage;

	@Autowired
	private ModelMapper modelMapper;

	private SuccessResponse response = new SuccessResponse();

	@Override
	public SuccessResponse UpdateDoctor(DoctorDTO doctorDTO, MultipartFile profileImage) {

		try {			
			
			Optional<Doctor> byEmail = doctorRepository.findByEmail(doctorDTO.getDoctor_email());
			if (byEmail.isPresent() && !byEmail.get().getDoctor_id().equals(doctorDTO.getDoctor_id())) {
				response.emailAlreadyExist();
				return response;
			}

			Optional<Doctor> byMobile = doctorRepository.findByMobile(doctorDTO.getDoctor_mobile());
			if (byMobile.isPresent() && !byMobile.get().getDoctor_id().equals(doctorDTO.getDoctor_id())) {
				response.mobileAlreadyExist();
				return response;
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();

			if (doctorDTO.getDoctor_id() != null) {
				Doctor doctor = modelMapper.map(doctorDTO, Doctor.class);

				Optional<Doctor> byId = doctorRepository.findById(doctorDTO.getDoctor_id());
				if (byId.isEmpty()) {
					response.idNotFound();
					return response;
				}
				Doctor existingDoctor = byId.get();
				if (profileImage != null && !profileImage.isEmpty()) {
					if (doctor.getProfile_image_link() != null) {
						s3Storage.deleteFile(doctor.getProfile_image_link());
					}

					StoredImages storedImages = s3Storage.storeFile(profileImage.getOriginalFilename(),
							profileImage.getInputStream(), profileImage.getSize(), 1);
					doctor.setProfile_image_link(storedImages.getImg_link());
					doctor.setProfile_image_name(storedImages.getImage_name());
				}

				else {
					doctor.setProfile_image_link(existingDoctor.getProfile_image_link());
					doctor.setProfile_image_name(existingDoctor.getProfile_image_name());
				}
				
				doctor.setDoctor_password(existingDoctor.getDoctor_password());


				doctorRepository.save(doctor);
				DoctorDTO map = modelMapper.map(doctor, DoctorDTO.class);;

				response.doctorUpdate(map);
				return response;
			}

			

		} catch (Exception e) {
			response.setMessage("exception for image");
			System.out.println(" Exception :"+ e);
		}

		return response;
	}


	@Override
	public SuccessResponse changesByStatus(Doctor doctor) {
		Optional<Doctor> optional = doctorRepository.findById(doctor.getDoctor_id());
		if (optional.isPresent()) {
			Doctor doctor1=optional.get();
			doctor1.setActive_status(doctor.getActive_status());
		doctorRepository.save(doctor1);
			DoctorDTO map = modelMapper.map(doctor1, DoctorDTO.class);;
			response.patientFound(map);
			return response;
		}
		response.doctorNotFound();
		return response;
	}


	@Override
	public SuccessResponse getAllDoctor() {
		List<Doctor> all = doctorRepository.findAll();
		if (all.isEmpty()) {
			response.patientNotFound();
			return response;
		}

		List<DoctorDTO> DTOList = all.stream().map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
				.collect(Collectors.toList());

		response.doctorFound(DTOList);
		return response;
	}

	@Override
	public SuccessResponse getDoctorById(Long id) {
		Optional<Doctor> doctor = doctorRepository.findById(id);
		if (doctor.isPresent()) {

			DoctorDTO map = modelMapper.map(doctor.get(), DoctorDTO.class);;
			response.patientFound(map);
			return response;
		}
		response.doctorNotFound();
		return response;
	}

	@Override
	public SuccessResponse deleteDoctor(Long id) {
		Optional<Doctor> doctor = doctorRepository.findByNewId(id);
		if (doctor.isPresent()) {
			doctorRepository.save(doctor.get());
			DoctorDTO map = modelMapper.map(doctor.get(), DoctorDTO.class);;

			
			response.deleteResponse(map);
			return response;
		}
		response.doctorNotFound();
		return response;
	}
	
	@Override
	public SuccessResponse doctorLogin(DoctorLoginRequest loginRequest) {
		SuccessResponse response = new SuccessResponse();
		if (loginRequest == null) {
			response.invalidCrediatials();
			return response;
		}
			Optional<Doctor> Optional = doctorRepository.findByMobile(loginRequest.getDoctor_mobile());
			if (!Optional.isPresent()) {
				response.incorrectMobile();
				return response;
			}
			Doctor doctor = Optional.get();
				if (doctor.getDoctor_password().equals(loginRequest.getDoctor_password())) {
					DoctorLoginResponse login = modelMapper.map(doctor, DoctorLoginResponse.class);
					response.loginSuccessfully(login);
		
				} else {
					response.incorrectPassword();
				}
				return response;	
	}
	
	
	@Override
	public SuccessResponse changePassword(DoctorLoginRequest loginRequest) {
		SuccessResponse response = new SuccessResponse();
		if (loginRequest == null) {
			response.invalidCrediatials();
			return response;
		}
			Optional<Doctor> studentOptional = doctorRepository.findByEmail(loginRequest.getDoctor_email());
			if (!studentOptional.isPresent()) {
				response.incorrectEmail();
				return response;
			}
			Doctor doctor = studentOptional.get();
			doctor.setDoctor_password(loginRequest.getDoctor_password());
			doctorRepository.save(doctor);
			DoctorLoginResponse changePassword = modelMapper.map(doctor, DoctorLoginResponse.class);
			response.passwordUpdateSuccessfully(changePassword);;
				return response;	
	}
	
	@Override
	public SuccessResponse sendEmailOnDoctorMobile(String doctor_mobile) {
		if (doctor_mobile == null) {
			response.doctorNotFound();
			return response;
		}
		Optional<Doctor> byMobile = doctorRepository.findByMobile(doctor_mobile);
		if(byMobile.isEmpty())
		{
			response.doctorNotFound();
			return response;	
		}
		Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
             
		response.otpSendSuccessfully(otp);
		return response;
	}
	
	@Override
	public SuccessResponse getByDoctorMobile(String doctor_mobile) {
		if (doctor_mobile == null) {
			response.doctorNotFound();
			return response;
		}
		Optional<Doctor> byMobile = doctorRepository.findByMobile(doctor_mobile);
		if(byMobile.isEmpty())
		{
			response.doctorNotFound();
			return response;	
		}
	   
		response.doctorFound(byMobile.get());
		return response;
	}
	
	
}




