package com.hospitalAppointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospitalAppointment.model.Counts;

@Repository
public interface CountsRepository extends JpaRepository<Counts, Long> {

}
