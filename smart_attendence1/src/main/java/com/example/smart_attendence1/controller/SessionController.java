package com.example.smart_attendence1.controller;

import java.util.List;

import java.io.ByteArrayOutputStream;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.smart_attendence1.entity.Session;
import com.example.smart_attendence1.repository.SessionRepository;
import com.example.smart_attendence1.service.SessionService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

@RestController
@RequestMapping("/sessions")
@CrossOrigin
public class SessionController {

    private final SessionService service;
    private final SessionRepository sessionRepository;

    public SessionController(SessionRepository sessionRepository,
            SessionService service) {
this.sessionRepository = sessionRepository;
this.service = service;
}

    @PostMapping
    public Session create(@RequestBody Session session) {
        return service.createSession(session);
    }

    @GetMapping
    public List<Session> getAll() {
        return service.getAllSessions();
    }
    @GetMapping("/qr/{id}")
    public ResponseEntity<byte[]> generateQR(@PathVariable Long id) throws Exception {

        Session session = sessionRepository.findById(id).orElse(null);

        if (session == null) {
            return ResponseEntity.notFound().build();
        }

        String url = "http://localhost:8080/attendance/mark?sessionId=" + id;

        BitMatrix matrix = new MultiFormatWriter()
                .encode(url, BarcodeFormat.QR_CODE, 300, 300);

        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(matrix, "PNG", stream);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(stream.toByteArray());
    }
}