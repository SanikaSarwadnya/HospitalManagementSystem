package com.hospitalAppointment.serviceImpl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.hospitalAppointment.response.SuccessResponse;

@Service
public class WhatsAppService {

    private final String apiUrl = "https://waapi.happysms.in/wapp/v2/api/send";
    private final String apiKey = "3f514072a57b4f929ec8f68bffd7092c";

    private final RestTemplate restTemplate;
    
    public WhatsAppService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String sendWhatsAppMessage(String mobile, String message) {
        // Construct the full URL
        String url = apiUrl + "?apikey=" + apiKey + "&mobile=" + mobile + "&msg=" + message;

        try {
            String response = restTemplate.getForObject(url, String.class);
            return response;  // Return the response from the API
        } catch (Exception e) {
            e.printStackTrace();
            return "Error occurred while sending message: " + e.getMessage();
        }
    }
    
    
    public SuccessResponse sendWhatsAppMessages(String mobile, String message) {
        SuccessResponse successResponse = new SuccessResponse();
        String url = apiUrl + "?apikey=" + apiKey + "&mobile=" + mobile + "&msg=" + message;

        try {
            // Make the API call
            String response = restTemplate.getForObject(url, String.class);
            
            if (response.contains("error")) {
                successResponse.setStatus(false);
                successResponse.setMessage("Failed to send WhatsApp message");
                successResponse.setStatusCode(HttpStatus.BAD_REQUEST);
            } else {
                successResponse.setResponse(message);
                successResponse.setStatus(true);
                successResponse.setMessage("Message sent successfully");
                successResponse.setStatusCode(HttpStatus.ACCEPTED);
            }

        } catch (Exception e) {
            successResponse.setMessage("Error occurred while sending message: " + e.getMessage());
           
        }

        return successResponse;
    }

}

