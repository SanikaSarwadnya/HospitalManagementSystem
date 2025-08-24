package com.hospitalAppointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.model.SliderImage;

@Repository
public interface SliderRepository extends JpaRepository<SliderImage, Long>{

	
}
