package com.hospitalAppointment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
	
	@Query(value = "select * from patient where status=true", nativeQuery = true)
 	public List<Patient> findAll();

 	@Query(value = "select * from patient where patient_mobile=? ", nativeQuery = true)
 	public Optional<Patient> findByMobile(String mobile);

 	@Query(value = "select * from patient where patient_email=? ", nativeQuery = true)
 	public Optional<Patient> findByEmail(String email);
 	
	@Query(value = "select * from patient where  patient_id=? and status=true", nativeQuery = true)
 	public Optional<Patient> findByNewId(Long patient_id);
	

//	@Query(value = "select patient_name from student where patient_id=? AND status=true", nativeQuery = true)
// 	public String getpatientNameById(Long patient_id);

	@Query(value = "select * from patient where patient_name like :patient_name% AND status=true", nativeQuery = true)
	public List<Patient> findByName(String patient_name);
	

	
}
