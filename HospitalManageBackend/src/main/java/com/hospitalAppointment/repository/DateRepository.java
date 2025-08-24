package com.hospitalAppointment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.model.Appointment;
import com.hospitalAppointment.model.Date;
import com.hospitalAppointment.model.Doctor;
import com.hospitalAppointment.model.Patient;
import com.hospitalAppointment.model.Slot;

@Repository
public interface DateRepository extends JpaRepository<Date, Long> {


 
 	
	@Query(value = "select * from date where  date_id=? ", nativeQuery = true)
 	public Optional<Date> findByNewId(Long date_id);
	
	@Query(value = "select * from date where  appointment_date=? ", nativeQuery = true)
	public Optional<Date> findByAppointmentDate(String appointment_date);
	

	

	
}
