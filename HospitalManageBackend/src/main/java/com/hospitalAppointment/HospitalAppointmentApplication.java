package com.hospitalAppointment;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HospitalAppointmentApplication extends SpringBootServletInitializer{

	public static void main(String[] args) {
		SpringApplication.run(HospitalAppointmentApplication.class, args);
		System.out.println("Welcome to Hospital Appointment...");
	}
	
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

}
