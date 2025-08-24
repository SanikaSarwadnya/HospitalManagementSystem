package com.hospitalAppointment.model;

import com.hospitalAppointment.enums.Booking_Status;
import com.hospitalAppointment.enums.Booking_Type;
import com.hospitalAppointment.enums.Gender;
import com.hospitalAppointment.enums.Slot_Type;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Date {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long date_id;
	private String appointment_date;
	private Long date_appointment_count=0L;

	private String creation_time;
	private String modification_time;
	
	
	public Long getDate_id() {
		return date_id;
	}
	public void setDate_id(Long date_id) {
		this.date_id = date_id;
	}
	public String getAppointment_date() {
		return appointment_date;
	}
	public void setAppointment_date(String appointment_date) {
		this.appointment_date = appointment_date;
	}
	public Long getDate_appointment_count() {
		return date_appointment_count;
	}
	public void setDate_appointment_count(Long date_appointment_count) {
		this.date_appointment_count = date_appointment_count;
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
	   public void incrementDateAppointmentCount() {
	        if (this.date_appointment_count == null) {
	            this.date_appointment_count = 0L;
	        }
	        this.date_appointment_count++;
	    }
	@Override
	public String toString() {
		return "Date [date_id=" + date_id + ", appointment_date=" + appointment_date + ", date_appointment_count="
				+ date_appointment_count + ", creation_time=" + creation_time + ", modification_time="
				+ modification_time + "]";
	}

	   
	
}
