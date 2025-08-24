package com.hospitalAppointment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.enums.Booking_Status;
import com.hospitalAppointment.model.Appointment;

import jakarta.transaction.Transactional;


@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

 	
	@Query(value = "select * from appointment where  appointment_id=? and appointment_status=true", nativeQuery = true)
 	public Optional<Appointment> findByNewId(Long appointment_id);
	
	@Query(value = "select * from appointment where appointment_status=true", nativeQuery = true)
 	public List<Appointment> findAll(Long appointment_id);
	
	@Query(value = "select * from appointment where appointment_status = true", nativeQuery = true)
	public Page<Appointment> getAllAppointment(Pageable pageable);

	@Query(value = "select * from appointment where appointment_date=? and doctor_id=? ", nativeQuery = true)
	public List<Appointment> findByDate(String appointment_date, Long doctor_id);

	@Query(value = "select * from appointment where appointment_status=?", nativeQuery = true)
	public List<Appointment> findByBookingStatus(Booking_Status booking_Status);

	@Query(value = "select * from appointment where patient_id=?", nativeQuery = true)
	public List<Appointment> findByPatientId(Long patient_id);
	
	@Query(value = "select * from appointment where appointment_status=true", nativeQuery = true)
	public List<Appointment> findAll();
	
	   @Modifying
	    @Transactional
	    @Query(value = "DELETE FROM appointment WHERE appointment_id = :id", nativeQuery = true)
	    void deleteByIdNative(Long id);
	

	@Query(value = "select * from appointment where appointment_date=?", nativeQuery = true)
	public List<Appointment> findByNewDate(String appointment_date);

	
	@Query(value = "select * from appointment where appointment_status=true and booking_Type=1 order by appointment_date desc", nativeQuery = true)
	public List<Appointment> findAllCounterAppointment();
	

	
}
