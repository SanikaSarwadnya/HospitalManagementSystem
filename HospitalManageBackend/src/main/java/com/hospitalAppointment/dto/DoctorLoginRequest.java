package com.hospitalAppointment.dto;

public class DoctorLoginRequest {

	private Long doctor_id;
	private String doctor_name;
	private String doctor_mobile;
	private String doctor_email;

	private String doctor_password;

	public Long getDoctor_id() {
		return doctor_id;
	}


	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}


	public String getDoctor_name() {
		return doctor_name;
	}


	public void setDoctor_name(String doctor_name) {
		this.doctor_name = doctor_name;
	}


	public String getDoctor_mobile() {
		return doctor_mobile;
	}


	public void setDoctor_mobile(String doctor_mobile) {
		this.doctor_mobile = doctor_mobile;
	}


	public String getDoctor_email() {
		return doctor_email;
	}


	public void setDoctor_email(String doctor_email) {
		this.doctor_email = doctor_email;
	}


	public String getDoctor_password() {
		return doctor_password;
	}


	public void setDoctor_password(String doctor_password) {
		this.doctor_password = doctor_password;
	}


	
	public DoctorLoginRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

}
