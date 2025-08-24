package com.hospitalAppointment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.model.Appointment;
import com.hospitalAppointment.model.Doctor;
import com.hospitalAppointment.model.Patient;
import com.hospitalAppointment.model.Slot;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {


 
 	
	@Query(value = "select * from slot where  slot_id=? ", nativeQuery = true)
 	public Optional<Slot> findByNewId(Long slot_id);
	

	

	
}
