package com.example.smart_attendence1.service;

import org.springframework.stereotype.Service;
import com.example.smart_attendence1.repository.AttendanceRepository;
import com.example.smart_attendence1.repository.SessionRepository;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final SessionRepository sessionRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             SessionRepository sessionRepository) {
        this.attendanceRepository = attendanceRepository;
        this.sessionRepository = sessionRepository;
    }

    public double calculateAttendancePercentage(String studentName) {

        long totalSessions = sessionRepository.count();

        if (totalSessions == 0) {
            return 0.0;
        }

        long attendedSessions = attendanceRepository.countByStudentName(studentName);

        return ((double) attendedSessions / totalSessions) * 100;
    }
}