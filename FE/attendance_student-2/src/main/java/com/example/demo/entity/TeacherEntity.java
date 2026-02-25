package com.example.demo.entity;



import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
 
 
@Entity
 
@Table(name="teacher")
public class TeacherEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Email(message="Email Required")
	private String email;
	@Min(value =10,message="Valid Mobile Numbers Only")
	private Long mobile;
	private String dept;
	@JsonIgnore
	@OneToMany(mappedBy = "teacher")
    private List<AttendanceEntity> attendance;
	
	public TeacherEntity() {}
	
	public List<AttendanceEntity> getAttendance() {
		return attendance;
	}

	public void setAttendance(List<AttendanceEntity> attendance) {
		this.attendance = attendance;
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getMobile() {
		return mobile;
	}
	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
}