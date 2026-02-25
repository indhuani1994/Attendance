package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.AttendanceEntity;
import com.example.demo.entity.StudentEntity;
import com.example.demo.entity.TeacherEntity;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.TeacherRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private TeacherRepository teacherRepo;

   
    public AttendanceEntity markAttendance(Long studentId, Long teacherId, String status) {

        StudentEntity student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        TeacherEntity teacher = teacherRepo.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        AttendanceEntity attendance = new AttendanceEntity();
        attendance.setStudent(student);
        attendance.setTeacher(teacher);
        attendance.setStatus(status);
     

        return attendanceRepo.save(attendance);
    }
  
   
    public List<AttendanceEntity> getAllAttendance() {
        return attendanceRepo.findAll();
    }

   
    public void deleteAttendance(Long id) {
        attendanceRepo.deleteById(id);
    }
}