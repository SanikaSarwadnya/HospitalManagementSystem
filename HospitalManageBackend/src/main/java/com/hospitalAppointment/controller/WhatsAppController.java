package com.hospitalAppointment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.AppointmentService;
import com.hospitalAppointment.serviceImpl.WhatsAppService;

@RestController
@CrossOrigin("*")
@RequestMapping("HospitalAppointment/v1/whatsapp")
public class WhatsAppController {

    @Autowired
    private WhatsAppService whatsAppService;
    
    @Autowired
    private AppointmentService appointmentService;

    
    @PostMapping("/sendOTP")
    public SuccessResponse sendWhatsAppMessages(@RequestParam String mobile, @RequestParam String message) {
        return whatsAppService.sendWhatsAppMessages(mobile, message);
    }
    
    
    
    
    
    
    
    
    
}
