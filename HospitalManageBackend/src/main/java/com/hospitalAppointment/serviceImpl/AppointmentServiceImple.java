
package com.hospitalAppointment.serviceImpl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.hospitalAppointment.dto.AppointmentDTO;

import com.hospitalAppointment.enums.Booking_Status;
import com.hospitalAppointment.model.Appointment;
import com.hospitalAppointment.model.AppointmentNotification;
import com.hospitalAppointment.model.Date;
import com.hospitalAppointment.model.Doctor;

import com.hospitalAppointment.repository.AppointmentNotificationRepository;
import com.hospitalAppointment.repository.AppointmentRepository;
import com.hospitalAppointment.repository.DateRepository;
import com.hospitalAppointment.repository.DoctorRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.AppointmentService;

@Service
public class AppointmentServiceImple implements AppointmentService {

	@Autowired
	private AppointmentRepository appointmentRepository;

	@Autowired
	private AppointmentNotificationRepository notificationRepository;

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private DateRepository dateRepository;

	@Autowired
	private ModelMapper modelMapper;

	private SuccessResponse response = new SuccessResponse();

	@Override
	public SuccessResponse saveOrUpdateAppointment(AppointmentDTO appointmentDTO) {
		Appointment appointment = modelMapper.map(appointmentDTO, Appointment.class);

		String doctorName = null;
		// Check if doctor is active
		if (appointmentDTO.getDoctor_id() != null) {
			Optional<Doctor> byDoctor = doctorRepository.findById(appointmentDTO.getDoctor_id());
			if (byDoctor.isPresent()) {
				Doctor doctor = byDoctor.get();
				doctorName = doctor.getDoctor_name();
				if (!doctor.getActive_status()) {
					response.doctorInActive();
//					return response;
				}
			}
		}

		Long appointmentCount = appointmentRepository.count();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime now = LocalDateTime.now();

		// Case when updating an existing appointment
		if (appointmentDTO.getAppointment_id() != null) {
			Optional<Appointment> byId = appointmentRepository.findById(appointmentDTO.getAppointment_id());
			if (byId.isEmpty()) {
				response.idNotFound();
				return response;
			}
			appointment.setCreation_time(byId.get().getCreation_time());
			appointment.setModification_time(formatter.format(now));
			appointmentRepository.save(appointment);
			response.updateResponse(appointmentDTO);
		} else {
			appointment.setCreation_time(formatter.format(now));

			appointmentCount++;
			appointment.setAppointment_count(appointmentCount);

			String appointmentDateStr = appointmentDTO.getAppointment_date(); // e.g., "12-09-2024"

			Optional<Date> existingDate = dateRepository.findByAppointmentDate(appointmentDateStr);

			Long dailyAppointmentCount = 1L; // Default to 1 for new date
			Date dateEntity;

			if (existingDate.isPresent()) {
				dateEntity = existingDate.get();
				dailyAppointmentCount = dateEntity.getDate_appointment_count() + 1;
				dateEntity.setDate_appointment_count(dailyAppointmentCount);
			} else {
				dateEntity = new Date();
				dateEntity.setAppointment_date(appointmentDateStr);
				dateEntity.setDate_appointment_count(1L); // Start count at 1 for new date
				dateEntity.setCreation_time(formatter.format(now));
			}

			dateRepository.save(dateEntity);

			appointment.setAppointment_daily_count(dailyAppointmentCount);
			appointment.setDate(dateEntity);

			// Save the appointment
			appointmentRepository.save(appointment);

			// Map the saved appointment to DTO and send the response
			modelMapper.map(appointment, appointmentDTO);
			appointmentDTO.setDoctor_name(doctorName);
			response.appointmentBooking(appointmentDTO);
			createAppointmentNotification(appointment);

		}

		return response;
	}

	public void createAppointmentNotification(Appointment appointment) {
		AppointmentNotification appointmentNotification = new AppointmentNotification();

		appointmentNotification.setAppointment_id(appointment.getAppointment_id());
		appointmentNotification.setAppointment_name(appointment.getAppointment_name());
		appointmentNotification.setPatient_id(appointment.getPatient_id());
		appointmentNotification.setDoctor_id(appointment.getDoctor_id());
		appointmentNotification.setCreation_time(appointment.getCreation_time());

		notificationRepository.save(appointmentNotification);
	}

	@Override
	public SuccessResponse getAllAppointment() {
		List<Appointment> appointments = appointmentRepository.findAll();
		int count = appointments.size();
		List<AppointmentDTO> appointmentDTOs = appointments.stream()
				.map(appointment -> modelMapper.map(appointment, AppointmentDTO.class)).collect(Collectors.toList());

		Map<String, Object> body = new HashMap<>();
		body.put("data", appointmentDTOs);
		body.put("totalRecords", count);
		response.appointmentFound(body);
		return response;
	}

	@Override
	public SuccessResponse getAllCounterAppointment() {
		List<Appointment> appointments = appointmentRepository.findAllCounterAppointment();
		int count = appointments.size();

		List<AppointmentDTO> appointmentDTOs = new ArrayList<>();
		for (Appointment appointmentDto : appointments) {

			AppointmentDTO appointmentDTO = modelMapper.map(appointmentDto, AppointmentDTO.class);

			Optional<Doctor> byId = doctorRepository.findById(appointmentDTO.getDoctor_id());

			appointmentDTO.setDoctor_name(byId.get().getDoctor_name());
			appointmentDTOs.add(appointmentDTO);
		}

		Map<String, Object> body = new HashMap<>();
		body.put("data", appointmentDTOs);
		body.put("totalRecords", count);
		response.appointmentFound(body);
		return response;
	}

	@Override
	public SuccessResponse getAppointmentById(Long id) {
		Optional<Appointment> appointment = appointmentRepository.findByNewId(id);
		if (appointment.isEmpty()) {
			response.appointmentNotFound();
			return response;
		}
		AppointmentDTO appointmentDTO = modelMapper.map(appointment.get(), AppointmentDTO.class);
		response.appointmentFound(appointmentDTO);
		return response;
	}

	@Override
	public SuccessResponse deleteAppointment(Long id) {
		Optional<Appointment> appointment = appointmentRepository.findByNewId(id);
		if (appointment.isEmpty()) {
			response.appointmentNotFound();
			return response;
		}
		appointment.get().setAppointment_status(false);
		appointment.get().setBooking_Status(Booking_Status.CANCELLED);

		Long count = appointment.get().getAppointment_daily_count() - 1;
		appointment.get().setAppointment_daily_count(count);
		appointmentRepository.save(appointment.get());

		Date appointmentDate = appointment.get().getDate();

		if (appointmentDate != null && appointmentDate.getDate_appointment_count() > 0) {
			Long updatedCount = appointmentDate.getDate_appointment_count() - 1;
			appointmentDate.setDate_appointment_count(updatedCount);

			// Save the updated date object (if required by your system)
			dateRepository.save(appointmentDate);
		}

		response.appointmentCancel(appointment);
		return response;
	}

	@Override
	public SuccessResponse completeAppointmentById(Long id) {
		Optional<Appointment> appointment = appointmentRepository.findByNewId(id);
		if (appointment.isEmpty()) {
			response.appointmentNotFound();
			return response;
		}
		appointment.get().setBooking_Status(Booking_Status.COMPLETE);
		appointmentRepository.save(appointment.get());
		AppointmentDTO appointmentDTO = modelMapper.map(appointment.get(), AppointmentDTO.class);
		response.appointmentCompleted(appointmentDTO);
		return response;
	}

	@Override
	public SuccessResponse getAllAppointments(int pageNo, int pageSize, String sortBy, String order) {
		// Setting the sort order
		Sort newSort = null;
		if (order.equalsIgnoreCase("ASC")) {
			newSort = Sort.by(sortBy).ascending();
		} else {
			newSort = Sort.by(sortBy).descending();
		}
		PageRequest page = PageRequest.of(pageNo, pageSize, newSort);

		// Fetching paginated results from the repository
		Page<Appointment> appointmentsPage = appointmentRepository.getAllAppointment(page);

		// Getting the content of the page
		List<Appointment> appointments = appointmentsPage.getContent();

		List<AppointmentDTO> appointmentDTOs = new ArrayList<>();
		for (Appointment appointment : appointments) {

			AppointmentDTO appointmentDTO = modelMapper.map(appointment, AppointmentDTO.class);
			appointmentDTOs.add(appointmentDTO);
		}

		// Creating the response body with pagination details
		Map<String, Object> body = new HashMap<>();
		body.put("data", appointmentDTOs);
		body.put("totalPages", appointmentsPage.getTotalPages());
		body.put("totalRecords", appointmentsPage.getTotalElements());
		body.put("currentPage", pageNo);
		body.put("pageSize", pageSize);

		response.appointmentFound(body);

		return response;
	}

	@Override
	public SuccessResponse getByDate(String appointment_date, Long doctor_id) {
		List<Appointment> appointments = appointmentRepository.findByDate(appointment_date, doctor_id);
		if (appointments.isEmpty()) {
			response.doctorNotFound();
			return response;
		}

		int recordCount = appointments.size();
		List<AppointmentDTO> patientDTOs = appointments.stream()
				.map(demoAppointment -> modelMapper.map(demoAppointment, AppointmentDTO.class))
				.collect(Collectors.toList());

		Map<String, Object> body = new HashMap<>();
		body.put("data", patientDTOs);
		body.put("totalRecords", recordCount);

		response.appointmentFound(body);
		return response;
	}

	@Override
	public SuccessResponse getByBookingStatus(Booking_Status booking_Status) {
		List<Appointment> appointments = appointmentRepository.findByBookingStatus(booking_Status);
		if (appointments.isEmpty()) {
			response.appointmentNotFound();
			return response;
		}

		int recordCount = appointments.size();
		List<AppointmentDTO> patientDTOs = appointments.stream()
				.map(demoAppointment -> modelMapper.map(demoAppointment, AppointmentDTO.class))
				.collect(Collectors.toList());

		Map<String, Object> body = new HashMap<>();
		body.put("data", patientDTOs);
		body.put("totalRecords", recordCount);

		response.appointmentFound(body);
		return response;
	}

	@Override
	public SuccessResponse getAppointmentByPatientId(Long id) {
		List<Appointment> appointments = appointmentRepository.findByPatientId(id);
		if (appointments.isEmpty()) {
			response.patientNotFound();
			return response;
		}

		int recordCount = appointments.size();
		List<AppointmentDTO> appointmentDTOs = new ArrayList<>();

		for (Appointment appointment : appointments) {
			AppointmentDTO appointmentDTO = modelMapper.map(appointment, AppointmentDTO.class);

			Optional<Doctor> doctorOptional = doctorRepository.findById(appointment.getDoctor_id());
			if (doctorOptional.isPresent()) {
				Doctor doctor = doctorOptional.get();
				appointmentDTO.setDoctor_name(doctor.getDoctor_name()); // Assuming there's a method to get the doctor's
																		// name
			}

			appointmentDTOs.add(appointmentDTO);
		}

		Map<String, Object> body = new HashMap<>();
		body.put("data", appointmentDTOs);
		body.put("totalRecords", recordCount);

		response.appointmentFound(body);
		return response;
	}
	
}
