package com.hospitalAppointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.model.StoredImages;

@Repository
public interface StoredImagesRepository extends JpaRepository<StoredImages, Long> {

}
