package com.hospitalAppointment.dto;

public class AppointmentNotificationDTO {

		private Long   appointment_notification_id;
		private Long appointment_id;
		private String appointment_name;
		 
		private Long doctor_id;
		private Long patient_id;
		private String patient_name;
		private String patient_contact;

		
		private String creation_time;
		private String seen_time;
		private Boolean is_view=false;
		
		public Long getAppointment_notification_id() {
			return appointment_notification_id;
		}
		public void setAppointment_notification_id(Long appointment_notification_id) {
			this.appointment_notification_id = appointment_notification_id;
		}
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
		public Long getDoctor_id() {
			return doctor_id;
		}
		public void setDoctor_id(Long doctor_id) {
			this.doctor_id = doctor_id;
		}
		public Long getPatient_id() {
			return patient_id;
		}
		public void setPatient_id(Long patient_id) {
			this.patient_id = patient_id;
		}
		public String getCreation_time() {
			return creation_time;
		}
		public void setCreation_time(String creation_time) {
			this.creation_time = creation_time;
		}
		public String getSeen_time() {
			return seen_time;
		}
		public void setSeen_time(String seen_time) {
			this.seen_time = seen_time;
		}
		public Boolean getIs_view() {
			return is_view;
		}
		public void setIs_view(Boolean is_view) {
			this.is_view = is_view;
		}
		public String getPatient_name() {
			return patient_name;
		}
		public void setPatient_name(String patient_name) {
			this.patient_name = patient_name;
		}
		public String getPatient_contact() {
			return patient_contact;
		}
		public void setPatient_contact(String patient_contact) {
			this.patient_contact = patient_contact;
		}
		@Override
		public String toString() {
			return "AppointmentNotificationDTO [appointment_notification_id=" + appointment_notification_id
					+ ", appointment_id=" + appointment_id + ", appointment_name=" + appointment_name + ", doctor_id="
					+ doctor_id + ", patient_id=" + patient_id + ", patient_name=" + patient_name + ", patient_contact="
					+ patient_contact + ", creation_time=" + creation_time + ", seen_time=" + seen_time + ", is_view="
					+ is_view + "]";
		}
		
		
		
		}
