package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.AttendanceEntity;
import com.example.demo.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    
    @PostMapping("/mark")
    public AttendanceEntity markAttendance(
            @RequestParam Long studentId,
            @RequestParam Long teacherId,
            @RequestParam String status) {

        return attendanceService.markAttendance(studentId, teacherId, status);
    }
   

   
    @GetMapping("/all")
    public List<AttendanceEntity> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }

    
    @DeleteMapping("/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return "Attendance deleted successfully";
    }
}