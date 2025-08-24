package com.hospitalAppointment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
public class TestController {

	
	
	//gauresh8080@
	
	@GetMapping("test")
	public String getMessage()
	{
		return "Welcome to Hospital Appointment...";
	}
	
}
