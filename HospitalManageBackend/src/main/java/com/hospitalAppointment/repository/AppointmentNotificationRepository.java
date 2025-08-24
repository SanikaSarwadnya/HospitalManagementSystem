package com.hospitalAppointment.repository;


import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.dto.AppointmentNotificationDTO;
import com.hospitalAppointment.enums.Booking_Type;
import com.hospitalAppointment.model.AppointmentNotification;
@Repository
public interface AppointmentNotificationRepository extends JpaRepository<AppointmentNotification, Long>{

	@Query(value = "select * from appointment_notification where appointment_notification_id=? and patient_id=? and is_view=false", nativeQuery = true)
	Optional<AppointmentNotification> findAppointmentNotificationId(Long appointment_notification_id , Long patient_id);

	@Query(value = "select * from appointment_notification where seen_time < :time and is_view = true", nativeQuery = true)
	List<AppointmentNotification> getExpiredNotifications(LocalDateTime time);

    @Query(value = "SELECT * FROM appointment_notification WHERE creation_time < :cutoffDate", nativeQuery = true)
    List<AppointmentNotification> findAllByCreationTimeBefore(@Param("cutoffDate") LocalDateTime cutoffDate);

    @Query(value = "SELECT * FROM appointment_notification WHERE doctor_id =? and is_view=false", nativeQuery = true)
	List<AppointmentNotification> findByDoctorId(Long doctor_id);
    
    @Query("SELECT an " +
 	       "FROM AppointmentNotification an " +
 	       "JOIN Appointment a ON an.appointment_id = a.appointment_id " +
 	       "WHERE a.booking_Type = 1")
    	List<AppointmentNotification> findAllOfflineAppointmentNotifications();
    
    @Query("SELECT an " +
    	       "FROM AppointmentNotification an " +
    	       "JOIN Appointment a ON an.appointment_id = a.appointment_id " +
    	       "WHERE a.booking_Type = 0")
    	List<AppointmentNotification> findAllOnlineAppointmentNotifications();


    @Query( "SELECT an " +
    	       "FROM AppointmentNotification an " +
    	       "JOIN Appointment a ON an.appointment_id = a.appointment_id " +
    	       "WHERE a.booking_Type = 0 " +  
    	       "AND an.doctor_id = :doctorId")
    	List<AppointmentNotification> findOnlineAppointmentNotifications(@Param("doctorId") Long doctorId);

}
