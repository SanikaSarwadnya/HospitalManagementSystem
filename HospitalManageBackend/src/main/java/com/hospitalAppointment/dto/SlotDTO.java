package com.hospitalAppointment.dto;

import com.hospitalAppointment.enums.Slot_Type;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class SlotDTO {

	private Long   slot_id;
	private String slot_name;
	private String slot_date;

	private String slot_time;
	private Slot_Type slot_Type=Slot_Type.isAvailable;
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
	public Boolean getSlot_status() {
		return slot_status;
	}
	public void setSlot_status(Boolean slot_status) {
		this.slot_status = slot_status;
	}
	
	
	

}
