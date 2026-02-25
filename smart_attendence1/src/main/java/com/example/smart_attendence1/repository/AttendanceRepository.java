package com.example.smart_attendence1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_attendence1.entity.Attendance;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findBySessionId(Long sessionId);
    long countByStudentName(String studentName);
    List<Attendance> findBySessionSubject(String subject);
}