
package com.hospitalAppointment.serviceImpl;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.hospitalAppointment.dto.AppointmentNotificationDTO;
import com.hospitalAppointment.enums.Booking_Type;
import com.hospitalAppointment.model.Appointment;
import com.hospitalAppointment.model.AppointmentNotification;
import com.hospitalAppointment.model.Patient;

import com.hospitalAppointment.repository.AppointmentNotificationRepository;
import com.hospitalAppointment.repository.AppointmentRepository;
import com.hospitalAppointment.repository.PatientRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.AppointmentNotificationService;

@Service
public class AppointmentNotificationServiceImple implements AppointmentNotificationService {

	@Autowired
	private AppointmentNotificationRepository appointmentNotificationRepository;
	
	@Autowired
	private AppointmentRepository appointmentRepository;

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private ModelMapper modelMapper;

	private SuccessResponse response = new SuccessResponse();

	@Override
	public SuccessResponse getAllAppointmentNotifications() {
		List<AppointmentNotification> all = appointmentNotificationRepository.findAllOnlineAppointmentNotifications();
		if (all.isEmpty()) {
			response.appointmentNotificationNotFound();
			return response;
		}
		int count = all.size();
		List<AppointmentNotificationDTO> appointmentNotificationDTOs = new ArrayList<>();

		for (AppointmentNotification appointmentNotification : all) {

			AppointmentNotificationDTO notificationDTO = modelMapper.map(appointmentNotification,
					AppointmentNotificationDTO.class);
			Optional<Appointment> byId2 = appointmentRepository.findById(appointmentNotification.getAppointment_id());
			if (byId2.isPresent()) {
				Appointment patient = byId2.get();
				notificationDTO.setPatient_name(patient.getPatient_name());
				notificationDTO.setPatient_contact(patient.getPatient_contact());
			}

			appointmentNotificationDTOs.add(notificationDTO);
		}
		Map<String, Object> map = new HashMap<>();
		System.out.println(" appointmentNotificationDTOs  :"+appointmentNotificationDTOs);

		System.out.println(" count"+ count);
		map.put("recordCount", count);
		map.put("response", appointmentNotificationDTOs);
		response.getAppointmentNotification(map);
		return response;
	
	}

	@Override
	public SuccessResponse getAppointmentNotificationsById(Long id) {
		Optional<AppointmentNotification> optional = appointmentNotificationRepository.findById(id);
		if (optional.isEmpty()) {
			response.appointmentNotificationNotFound();
			return response;
		}
		AppointmentNotification appointmentNotification = optional.get();
		response.getResponse(appointmentNotification);
		return response;
	}

	public SuccessResponse markAsView(Long appointment_notification_id, Long patient_id) {
		Optional<AppointmentNotification> byPostDriverId = appointmentNotificationRepository
				.findAppointmentNotificationId(appointment_notification_id, patient_id);
		if (!byPostDriverId.isPresent()) {

			response.appointmentNotificationNotFound();
			return response;
		}
		AppointmentNotification notificationToDriver = byPostDriverId.get();
		notificationToDriver.setIs_view(true);
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		notificationToDriver.setSeen_time(sdf.format(date));
		appointmentNotificationRepository.save(notificationToDriver);

		AppointmentNotificationDTO classNotificationDTO = modelMapper.map(notificationToDriver,
				AppointmentNotificationDTO.class);

		Optional<Patient> byId2 = patientRepository.findById(notificationToDriver.getPatient_id());
		classNotificationDTO.setPatient_name(byId2.get().getPatient_name());
		classNotificationDTO.setPatient_contact(byId2.get().getPatient_mobile());

//			response.viewNotification(classNotificationDTO);
		response.getAppointmentNotification(classNotificationDTO);
		return response;
	}

	@Scheduled(cron = "59 59 23 */7 * ?") // Every 7 days at 23:59:59
	public void removeEveryViewNotifications() {
		LocalDateTime minusDays = LocalDateTime.now().minusDays(7);
		List<AppointmentNotification> expiredNotifications = appointmentNotificationRepository
				.getExpiredNotifications(minusDays);
		appointmentNotificationRepository.deleteAll(expiredNotifications);
	}

	@Scheduled(cron = "59 59 23 */15 * ?") // Every 15 days at 23:59:59
	public void removeEveryFiftheenDaysNotifications() {
		LocalDateTime minusDays = LocalDateTime.now().minusDays(15);
		List<AppointmentNotification> expiredNotifications = appointmentNotificationRepository
				.findAllByCreationTimeBefore(minusDays);
		appointmentNotificationRepository.deleteAll(expiredNotifications);
	}

//	@Scheduled(cron = "0 * * * * ?")
//	public void removeEveryViewNotifications111() {
//	    LocalDateTime minusDays = LocalDateTime.now().minusMinutes(1);
//	    List<AppointmentNotification> expiredNotifications = appointmentNotificationRepository
//	            .getExpiredNotifications(minusDays);
//	    System.out.println(" api hit true");
//	    appointmentNotificationRepository.deleteAll(expiredNotifications);
//	}



	@Override
	public SuccessResponse getAppointmentNotificationsDoctorById(Long doctor_id) {
	    List<AppointmentNotification> listAppointment = appointmentNotificationRepository.findOnlineAppointmentNotifications(doctor_id);
	    if (listAppointment.isEmpty()) {
	        response.appointmentNotificationNotFound();
	        return response;
	    }

	    List<AppointmentNotificationDTO> AppointmentNotificationDTOs = new ArrayList<>();
	    int recordCount = listAppointment.size();
	    
	    for (AppointmentNotification appointmentNotification : listAppointment) {
	        AppointmentNotificationDTO appointmentDTO = modelMapper.map(appointmentNotification, AppointmentNotificationDTO.class);

	        Optional<Appointment> byId2 = appointmentRepository.findById(appointmentNotification.getAppointment_id());
	        if (byId2.isEmpty()) {
	            response.patientNotFound();
	            return response;
	        }
	        
	        appointmentDTO.setPatient_name(byId2.get().getPatient_name());
	        appointmentDTO.setPatient_contact(byId2.get().getPatient_contact());

	        AppointmentNotificationDTOs.add(appointmentDTO);
	    }

	    Map<String, Object> body = new HashMap<>();
	    body.put("data", AppointmentNotificationDTOs);
	    body.put("totalRecords", recordCount);

	    response.appointmentFound(body);
	    return response;
	}

	@Override
	public SuccessResponse deleteAppointmentNotificationsById(Long id) {
		Optional<AppointmentNotification> optional = appointmentNotificationRepository.findById(id);
		if (optional.isEmpty()) {
			response.appointmentNotificationNotFound();
			return response;
		}
		
		AppointmentNotification appointmentNotification = optional.get();
		appointmentNotificationRepository.deleteById(id);
		response.deleteResponse(appointmentNotification);
		return response;
	}
	

}
