package com.hospitalAppointment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.model.Doctor;
import com.hospitalAppointment.model.Patient;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
	
//	@Query(value = "select * from patient where status=true", nativeQuery = true)
// 	public List<Doctor> findAll();

 	@Query(value = "select * from doctor where doctor_mobile=? ", nativeQuery = true)
 	public Optional<Doctor> findByMobile(String mobile);

 	@Query(value = "select * from doctor where doctor_email=? ", nativeQuery = true)
 	public Optional<Doctor> findByEmail(String email);
 	
	@Query(value = "select * from doctor where  doctor_id=? and status=true", nativeQuery = true)
 	public Optional<Doctor> findByNewId(Long doctor_id);
	

	

	
}
