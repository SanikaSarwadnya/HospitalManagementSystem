package com.hospitalAppointment.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class PatientDTO {

	private Long patient_id;
	private String patient_name;
	@Column(unique = true)
	private String patient_email;
	@Column(unique = true)
	private String patient_mobile;
	
	@JsonIgnore
//	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\W).(?=.*[0-9]).{8,}$", message = "Password must be at least 8 characters long, contain 1 uppercase letter, 1 lowercase letter, and 1 special character..!")
	private String patient_password;
	
	private String profile_image_link;
	private String profile_image_name;
	
	private boolean status=true;


	@NotNull(message = "Date of birth cannot be null..!")
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date of birth must be in the format YYYY-DD-MM..!")
	private String date_of_birth;

	private Long patient_age;

	private String address;
	
	private String Creation_time;
	

//  private List<Appointment> appointments;

	public Long getPatient_id() {
		return patient_id;
	}

	public void setPatient_id(Long patient_id) {
		this.patient_id = patient_id;
	}

	public String getPatient_name() {
		return patient_name;
	}

	public void setPatient_name(String patient_name) {
		this.patient_name = patient_name;
	}

	public String getPatient_email() {
		return patient_email;
	}

	public void setPatient_email(String patient_email) {
		this.patient_email = patient_email;
	}

	public String getPatient_mobile() {
		return patient_mobile;
	}

	public void setPatient_mobile(String patient_mobile) {
		this.patient_mobile = patient_mobile;
	}

	public String getPatient_password() {
		return patient_password;
	}

	public void setPatient_password(String patient_password) {
		this.patient_password = patient_password;
	}

	public String getDate_of_birth() {
		return date_of_birth;
	}

	public void setDate_of_birth(String date_of_birth) {
		this.date_of_birth = date_of_birth;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCreation_time() {
		return Creation_time;
	}

	public void setCreation_time(String creation_time) {
		Creation_time = creation_time;
	}

	public String getProfile_image_link() {
		return profile_image_link;
	}

	public void setProfile_image_link(String profile_image_link) {
		this.profile_image_link = profile_image_link;
	}

	public String getProfile_image_name() {
		return profile_image_name;
	}

	public void setProfile_image_name(String profile_image_name) {
		this.profile_image_name = profile_image_name;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}
	public Long getPatient_age() {
		return patient_age;
	}

	public void setPatient_age(Long patient_age) {
		this.patient_age = patient_age;
	}
	

}
