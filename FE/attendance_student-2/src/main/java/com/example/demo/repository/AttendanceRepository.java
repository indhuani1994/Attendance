package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.AttendanceEntity;

public interface AttendanceRepository extends JpaRepository<AttendanceEntity,Long> {

}
