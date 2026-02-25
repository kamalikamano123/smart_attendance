package com.example.smart_attendence1.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.smart_attendence1.entity.Session;
import com.example.smart_attendence1.repository.SessionRepository;

@Service
public class SessionService {

    private final SessionRepository repository;

    public SessionService(SessionRepository repository) {
        this.repository = repository;
    }

    public Session createSession(Session session) {
        return repository.save(session);
    }

    public List<Session> getAllSessions() {
        return repository.findAll();
    }
}
