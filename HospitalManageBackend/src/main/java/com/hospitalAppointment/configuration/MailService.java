package com.hospitalAppointment.configuration;

import org.springframework.stereotype.Service;

import com.hospitalAppointment.model.Mail;



@Service
public interface MailService {
	
	public void sendEmail(Mail mail);


}
