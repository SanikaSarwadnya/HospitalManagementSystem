package com.hospitalAppointment.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalAppointment.model.Counts;
import com.hospitalAppointment.repository.CountsRepository;

@Service
public class CountsServiceImpl {

	@Autowired
	CountsRepository countsRepository;

	public Counts getImgCount(Integer recordId) {

		Long temp = (long) recordId;
		Optional<Counts> findById = countsRepository.findById(temp);
		Counts counts = findById.get();

		return counts;
	}

	public Counts saveImgCount(Counts counts) {

		Counts save = countsRepository.save(counts);
		return save;
	}

}
