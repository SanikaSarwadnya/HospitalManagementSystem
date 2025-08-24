package com.hospitalAppointment.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import com.hospitalAppointment.model.Messages;


public class SuccessResponse {
	private Object response;
	private Boolean status;
	private String message;
	private HttpStatusCode statusCode;

	public Object getResponse() {
		return response;
	}

	public void setResponse(Object response) {
		this.response = response;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public HttpStatusCode getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(HttpStatusCode statusCode) {
		this.statusCode = statusCode;
	}

	public SuccessResponse(Object response, Boolean status, String message, HttpStatusCode statusCode) {
		super();
		this.response = response;
		this.status = status;
		this.message = message;
		this.statusCode = statusCode;
	}

	public SuccessResponse() {
		super();
	}
	
	public void saveResponse(Object object) {
		this.response =object ;
		this.status = true;
		this.message = Messages.register_successfully;
		this.statusCode = HttpStatus.ACCEPTED;
	}

	public void updateResponse(Object map) {
		this.response = map;
		this.status = true;
		this.message = Messages.update_response;
		this.statusCode = HttpStatus.FOUND;
	}
	public void getResponse(Object map) {
		this.response = map;
		this.status = true;
		this.message = Messages.date_get_response;
		this.statusCode = HttpStatus.FOUND;
	}
	public void deleteResponse(Object map) {
		this.response = map;
		this.status = true;
		this.message = Messages.date_delete_response;
		this.statusCode = HttpStatus.OK;
	}
	public void studentUpdated(Object map) {
		this.response = map;
		this.status = true;
		this.message = Messages.register_successfully;
		this.statusCode = HttpStatus.FOUND;
	}
	
	public void patientFound(Object data) {
		this.response = data;
		this.status = true;
        this.message = Messages.PATIENT_FOUND;
		this.statusCode = HttpStatus.FOUND;
    }

    public void patientNotFound() {
		this.response = null;
		this.status = false;
        this.message = Messages.PATIENT_NOT_FOUND;
		this.statusCode = HttpStatus.FOUND;
    }

    public void patientDeleted(Object map) {
		this.response = map;
		this.status = true;
        this.message = Messages.PATIENT_DELETED;
		this.statusCode = HttpStatus.FOUND;
    }
    
    public void loginSuccessfully(Object login) {
		this.response = login;
		this.status = true;
		this.statusCode = HttpStatus.ACCEPTED;
		this.message = Messages.LOGIN_SUCCESSFULLY;
	}

	public void loginFailed() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.LOGIN_FAILED;
	}

	public void invalidEmail() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.INVALID_EMAIL;
	}

	public void invalidMobile() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.INVALID_MOBILE_NUMBER;
	}

	public void mobileAlreadyExists() {
		this.response = null;
		this.status = true;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.MOBILE_NUMBER_ALREADY_EXIST;
	}

	public void PasswordVerifySuccessfully() {
		this.response = null;
		this.status = true;
		this.statusCode = HttpStatus.ACCEPTED;
		this.message = Messages.VERIFY_PASSWORD;
	}

	public void PasswordVerifyFailed() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_FOUND;
		this.message = Messages.PASSWORD_VERIFY_FAILED;
	}

	public void passwordUpdateSuccessfully(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.ACCEPTED;
		this.message = Messages.UPDATE_PASSWORD_SUCCESSFULLY;

	}

	public void sendEmailSuccessfully(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.CREATED;
		this.message = Messages.EMAIL_SEND_SUCCESSFULLY;

	}

	public void sendContactEmailSuccessfully(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.CREATED;
		this.message = Messages.contact_email_send_successfullyt;

	}
	
	public void otpSendSuccessfully(Integer otp) {
		this.response =otp ;
		this.status = true;
		this.message = Messages.SEND_OTP_SUCCESSFULLY;
		this.statusCode = HttpStatus.OK;
	}
	
	
	public void emailNotSend() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_FOUND;
		this.message = Messages.EMAIL_NOT_SEND;
	}

	public void invalidCrediatials() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.invalid_crediantials;
	}

	public void incorrectEmail() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.INCORRECT_EMAIL;
	}
	public void incorrectPassword() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.INCORRECT_PASSWORD;
	}

	public void incorrectMobile() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.INCORRECT_MOBILE_NUMBER;
	}

	public void lenghtOfPassword() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_FOUND;
		this.message = Messages.length_of_Password;

	}

	public void mobileAlreadyExist() {
		this.response = null;
		this.status = true;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.mobile_number_already_exist;
	}

	public void emailAlreadyExist() {
		this.response = null;
		this.status = true;
		this.statusCode = HttpStatus.NOT_ACCEPTABLE;
		this.message = Messages.email_already_exist;
	}

	public void idNotFound() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_FOUND;
		this.message = Messages.id_not_found;
	}
	public void data_not_found() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_FOUND;
		this.message = Messages.data_not_found;
	}
	
	
	public void doctorInActive() {
		this.response = null;
		this.status = true;
		this.statusCode = HttpStatus.NOT_FOUND;
		this.message = Messages.doctor_inactive;
	}
	public void doctorUpdate(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.CREATED;
		this.message = Messages.doctor_update;

	}
	
	public void doctorFound(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.doctor_found;

	}
	public void doctorNotFound() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.NOT_FOUND;
		this.message = Messages.doctor_not_found;
	}
	
	public void appointmentBooking(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.appointment_save;

	}
	
	public void appointmentCancel(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.appointment_delete;

	}
	public void appointmentFound(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.appointment_found;

	}
	public void appointmentNotFound() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.appointment_not_found;

	}
	public void appointmentCompleted(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.appointment_completed;

	}
	public void getAppointmentNotification(Object obj) {
		this.response = obj;
		this.status = true;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.get_appointment_notification;

	}
	public void appointmentNotificationNotFound() {
		this.response = null;
		this.status = false;
		this.statusCode = HttpStatus.FOUND;
		this.message = Messages.appointment_notification_not_found;

	}
	

	
	

}
