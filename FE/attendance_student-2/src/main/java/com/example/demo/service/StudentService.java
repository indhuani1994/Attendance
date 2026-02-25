package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.StudentEntity;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {
	//Table
	@Autowired
	private StudentRepository _repo;
	//Column data
	public String addStudent(StudentEntity data) {
		_repo.save(data);
		return "Stored Successfully";
	}
}
