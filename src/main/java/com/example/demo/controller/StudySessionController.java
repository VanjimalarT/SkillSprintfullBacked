package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.StudySession;
import com.example.demo.service.StudySessionService;

import jakarta.validation.Valid;
@RequestMapping("/auth")
@RestController
public class StudySessionController {

    private final StudySessionService studySessionService;

    public StudySessionController(StudySessionService studySessionService) {
        this.studySessionService = studySessionService;
    }

    @PostMapping("/getter")
    public StudySession createSession(@Valid@RequestBody StudySession session) {
        return studySessionService.createSession(session);
    }

    @GetMapping("/getter")
    public List<StudySession> getAllSessions() {
        return studySessionService.getAllSessions();
    }

    @GetMapping("/getter/{id}")
    public StudySession getSessionById(@PathVariable Long id) {
        return studySessionService.getSessionById(id);
    }

    @PutMapping("/getter/{id}")
    public StudySession updateSession(@PathVariable Long id, @RequestBody StudySession session) {
        return studySessionService.updateSession(id, session);
    }

    @DeleteMapping("/getter/{id}")
    public String deleteSession(@PathVariable StudySession id) {
        studySessionService.createSession(id);
        return "Study session deleted successfully with id: " + id;
    }
}
