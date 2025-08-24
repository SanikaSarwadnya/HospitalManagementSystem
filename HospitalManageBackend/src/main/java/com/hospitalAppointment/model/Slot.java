package com.hospitalAppointment.model;

import com.hospitalAppointment.enums.Slot_Type;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Slot {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long   slot_id;
	private String slot_name;
	private String slot_date;
	private String slot_time;
	private Slot_Type slot_Type=Slot_Type.isAvailable;
	private Long appointment_slot_count;
	private String Creation_time;
	

	private Boolean slot_status=true;
	
	
	
	public Long getSlot_id() {
		return slot_id;
	}
	public void setSlot_id(Long slot_id) {
		this.slot_id = slot_id;
	}
	public String getSlot_name() {
		return slot_name;
	}
	public void setSlot_name(String slot_name) {
		this.slot_name = slot_name;
	}
//	public String getSlot_date() {
//		return slot_date;
//	}
//	public void setSlot_date(String slot_date) {
//		this.slot_date = slot_date;
//	}
	public String getSlot_time() {
		return slot_time;
	}
	public void setSlot_time(String slot_time) {
		this.slot_time = slot_time;
	}
	public Slot_Type getSlot_Type() {
		return slot_Type;
	}
	public void setSlot_Type(Slot_Type slot_Type) {
		this.slot_Type = slot_Type;
	}
	public String getCreation_time() {
		return Creation_time;
	}
	public void setCreation_time(String creation_time) {
		Creation_time = creation_time;
	}
	public Long getAppointment_slot_count() {
		return appointment_slot_count;
	}
	public void setAppointment_slot_count(Long appointment_slot_count) {
		this.appointment_slot_count = appointment_slot_count;
	}
	public Boolean getSlot_status() {
		return slot_status;
	}
	public void setSlot_status(Boolean slot_status) {
		this.slot_status = slot_status;
	}
	public Slot(Long slot_id, String slot_name, String slot_time, Slot_Type slot_Type, Long appointment_slot_count,
			String creation_time, Boolean slot_status) {
		super();
		this.slot_id = slot_id;
		this.slot_name = slot_name;
		this.slot_time = slot_time;
		this.slot_Type = slot_Type;
		this.appointment_slot_count = appointment_slot_count;
		Creation_time = creation_time;
		this.slot_status = slot_status;
	}
	public Slot() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
