package com.hospitalAppointment.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hospitalAppointment.enums.Specialization;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

public class DoctorDTO {

	private Long doctor_id;

//  @NotNull(message = "Doctor name cannot be null")
	private String doctor_name;

	private String doctor_mobile;

	private String doctor_email;
	@JsonIgnore
	private String doctor_password;

	private String qualifications;

	private String specialization;
	
	public Boolean active_status=true;

	private String profile_image_link;
	private String profile_image_name;
	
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

	public String getQualifications() {
		return qualifications;
	}

	public void setQualifications(String qualifications) {
		this.qualifications = qualifications;
	}
	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	public String getDoctor_password() {
		return doctor_password;
	}

	public void setDoctor_password(String doctor_password) {
		this.doctor_password = doctor_password;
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

	public Boolean getActive_status() {
		return active_status;
	}

	public void setActive_status(Boolean active_status) {
		this.active_status = active_status;
	}
	
}
