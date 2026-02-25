package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.TeacherEntity;
import com.example.demo.service.TeacherService;

import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/teacher")
//@CrossOrigin(origins = "http://localhost:5173")
public class TeacherController {
	@Autowired
	private TeacherService service;
 
	@PostMapping()
	public TeacherEntity addTeacher(@Valid @RequestBody TeacherEntity t1) {
		return service.addTeacher(t1);
	}
	@GetMapping
	public List<TeacherEntity> viewTeacher() {
		return service.viewTeacher();
	}
	@GetMapping("/{id}")
	public TeacherEntity viewTeacherById(@PathVariable Long id) {
		return service.viewTeacherById(id);
	}
	@DeleteMapping("/{id}")
	public String deleteTeacher(@PathVariable Long id) {
		return service.deleteTeacher(id);
	}
//	@PutMapping("/{id}")
//    public Teacher updateTeacher(@RequestBody Teacher details) {
//		return service.updateTeacher(details); 
//   }
	@PutMapping("/{id}")
	public TeacherEntity updateTeacher(@PathVariable Long id, @RequestBody TeacherEntity details) {
	    return service.updateTeacher(id, details);
	}

}