package com.example.smart_attendence1.controller;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.smart_attendence1.entity.Attendance;
import com.example.smart_attendence1.entity.Session;
import com.example.smart_attendence1.repository.AttendanceRepository;
import com.example.smart_attendence1.repository.SessionRepository;
import com.example.smart_attendence1.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
@CrossOrigin
public class AttendanceController {

    private final AttendanceRepository attendanceRepository;
    private final SessionRepository sessionRepository;
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceRepository attendanceRepository,
                                SessionRepository sessionRepository,
                                AttendanceService attendanceService) {
        this.attendanceRepository = attendanceRepository;
        this.sessionRepository = sessionRepository;
        this.attendanceService = attendanceService;
    }

    @PostMapping("/mark")
    public String markAttendance(@RequestParam Long sessionId,
                                 @RequestParam String studentName) {

        Session session = sessionRepository.findById(sessionId).orElse(null);

        if (session == null) {
            return "Session not found!";
        }

        Attendance attendance = new Attendance();
        attendance.setStudentName(studentName);
        attendance.setTimestamp(LocalDateTime.now());
        attendance.setSession(session);

        attendanceRepository.save(attendance);

        return "Attendance Marked!";
    }

    @GetMapping("/percentage")
    public double getAttendancePercentage(@RequestParam String studentName) {
        return attendanceService.calculateAttendancePercentage(studentName);
    }
    
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportCSV() {

        List<Attendance> records = attendanceRepository.findAll();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);

        writer.println("Student Name,Subject,Date,Timestamp");

        for (Attendance a : records) {
            writer.println(a.getStudentName() + "," +
                    a.getSession().getSubject() + "," +
                    a.getSession().getDate() + "," +
                    a.getTimestamp());
        }

        writer.flush();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=attendance_report.csv")
                .header(HttpHeaders.CONTENT_TYPE, "text/csv")
                .body(out.toByteArray());
    }
    @GetMapping("/export/{subject}")
    public ResponseEntity<byte[]> exportBySubject(@PathVariable String subject) {

        List<Attendance> records = attendanceRepository.findBySessionSubject(subject);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);

        writer.println("Student Name,Subject,Date,Timestamp");

        for (Attendance a : records) {
            writer.println(a.getStudentName() + "," +
                    a.getSession().getSubject() + "," +
                    a.getSession().getDate() + "," +
                    a.getTimestamp());
        }

        writer.flush();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, 
                        "attachment; filename=" + subject + "_report.csv")
                .body(out.toByteArray());
    }
}