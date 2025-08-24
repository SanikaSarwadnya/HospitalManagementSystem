package com.hospitalAppointment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class StoredImages {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	private String image_name;
	private String img_link;
	
	private Long student_id;
	private Long faculty_id;
	private Long batch_id;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getImage_name() {
		return image_name;
	}

	public void setImage_name(String image_name) {
		this.image_name = image_name;
	}

	public String getImg_link() {
		return img_link;
	}

	public void setImg_link(String img_link) {
		this.img_link = img_link;
	}

	public Long getStudent_id() {
		return student_id;
	}

	public void setStudent_id(Long student_id) {
		this.student_id = student_id;
	}

	public Long getFaculty_id() {
		return faculty_id;
	}

	public void setFaculty_id(Long faculty_id) {
		this.faculty_id = faculty_id;
	}

	public Long getBatch_id() {
		return batch_id;
	}

	public void setBatch_id(Long batch_id) {
		this.batch_id = batch_id;
	}

	public StoredImages(Long id, String image_name, String img_link) {
		super();
		this.id = id;
		this.image_name = image_name;
		this.img_link = img_link;
	}

	
	@Override
	public String toString() {
		return "StoredImages [id=" + id + ", image_name=" + image_name + ", img_link=" + img_link + ", student_id="
				+ student_id + ", faculty_id=" + faculty_id + ", batch_id=" + batch_id + "]";
	}

	public StoredImages() {
		super();
		// TODO Auto-generated constructor stub
	}

}