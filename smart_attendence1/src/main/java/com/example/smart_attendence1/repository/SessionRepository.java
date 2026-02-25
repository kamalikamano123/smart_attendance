package com.example.smart_attendence1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_attendence1.entity.Session;


public interface SessionRepository extends JpaRepository<Session, Long> {
}