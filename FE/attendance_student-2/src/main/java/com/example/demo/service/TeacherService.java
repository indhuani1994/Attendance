package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.TeacherEntity;
import com.example.demo.repository.TeacherRepository;


 
 @Service
public class TeacherService {
	
	@Autowired
	private TeacherRepository repo;
	public TeacherEntity addTeacher(TeacherEntity teacher) {
		return repo.save(teacher);
	}
	public List<TeacherEntity> viewTeacher() {
		return repo.findAll();
	}
	public TeacherEntity viewTeacherById(Long id) {
	    // return repo.findById(id)
	              // .orElseThrow(() -> new RuntimeException("Teacher Not Found with ID: " + id));
		return repo.findById(id).orElse(null);
	}
	public String deleteTeacher(Long id) {
		repo.deleteById(id);
		return "Deleted Successfully";
	}
	public TeacherEntity updateTeacher(Long id, TeacherEntity details) {
	    // Find existing teacher
		TeacherEntity existing = repo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Teacher Not Found with ID: " + id));
 
	    // Update only provided fields
	    if(details.getName() != null) existing.setName(details.getName());
	    if(details.getEmail() != null) existing.setEmail(details.getEmail());
	    if(details.getMobile() != null) existing.setMobile(details.getMobile());
	    if(details.getDept() != null) existing.setDept(details.getDept());
 
	    return repo.save(existing); // save updated teacher
	}
	
	
}