package com.hospitalAppointment.dto;

import com.hospitalAppointment.enums.Booking_Status;
import com.hospitalAppointment.enums.Booking_Type;
import com.hospitalAppointment.enums.Gender;
import com.hospitalAppointment.model.Date;

import jakarta.validation.constraints.NotNull;

public class AppointmentDTO {


	private Long   appointment_id;
	@NotNull(message = "appointment name id must not be null")
	private String appointment_name;
	
	@NotNull(message = "doctor id must not be null")
	private Long doctor_id;
	private String doctor_name;
	
	private Long patient_id;
	
	private Booking_Type booking_Type=Booking_Type.ONLINE;

	private Gender gender;

	private String patient_name;

	private String patient_age;
	private String patient_contact;
	private String address;
	
	private String appointment_date;
	private Long appointment_daily_count;

	
	private Boolean appointment_status=true;

	private Long appointment_count;

	private Booking_Status booking_Status=Booking_Status.ACCEPT;
	
	private Date date;

	private String creation_time;
	private String modification_time;
	public Long getAppointment_id() {
		return appointment_id;
	}
	public void setAppointment_id(Long appointment_id) {
		this.appointment_id = appointment_id;
	}
	public String getAppointment_name() {
		return appointment_name;
	}
	public void setAppointment_name(String appointment_name) {
		this.appointment_name = appointment_name;
	}
	public Booking_Type getBooking_Type() {
		return booking_Type;
	}
	public void setBooking_Type(Booking_Type booking_Type) {
		this.booking_Type = booking_Type;
	}
	public Long getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(Long patient_id) {
		this.patient_id = patient_id;
	}
	public Gender getGender() {
		return gender;
	}
	public void setGender(Gender gender) {
		this.gender = gender;
	}
	public Long getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}
	public String getPatient_name() {
		return patient_name;
	}
	public void setPatient_name(String patient_name) {
		this.patient_name = patient_name;
	}

	public String getPatient_age() {
		return patient_age;
	}
	public void setPatient_age(String patient_age) {
		this.patient_age = patient_age;
	}
	public String getPatient_contact() {
		return patient_contact;
	}
	public void setPatient_contact(String patient_contact) {
		this.patient_contact = patient_contact;
	}
	public String getAppointment_date() {
		return appointment_date;
	}
	public void setAppointment_date(String appointment_date) {
		this.appointment_date = appointment_date;
	}
	public Boolean getAppointment_status() {
		return appointment_status;
	}
	public void setAppointment_status(Boolean appointment_status) {
		this.appointment_status = appointment_status;
	}
	public Long getAppointment_count() {
		return appointment_count;
	}
	public void setAppointment_count(Long appointment_count) {
		this.appointment_count = appointment_count;
	}
	public Booking_Status getBooking_Status() {
		return booking_Status;
	}
	public void setBooking_Status(Booking_Status booking_Status) {
		this.booking_Status = booking_Status;
	}
	public String getCreation_time() {
		return creation_time;
	}
	public void setCreation_time(String creation_time) {
		this.creation_time = creation_time;
	}
	public String getModification_time() {
		return modification_time;
	}
	public void setModification_time(String modification_time) {
		this.modification_time = modification_time;
	}

	public Date getDate() {
		return date;
	}
	public void setDate(Date  date) {
		this.date = date;
	}
	public Long getAppointment_daily_count() {
		return appointment_daily_count;
	}
	public void setAppointment_daily_count(Long appointment_daily_count) {
		this.appointment_daily_count = appointment_daily_count;
	}
	
	public String getDoctor_name() {
		return doctor_name;
	}
	public void setDoctor_name(String doctor_name) {
		this.doctor_name = doctor_name;
	}
	
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

}
