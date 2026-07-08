package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.StudySession;
import com.example.demo.exception.StudySessionNotFoundException;
import com.example.demo.repository.StudySessionRepository;

@Service
public class StudySessionService {

    private final StudySessionRepository studySessionRepository;

    public StudySessionService(StudySessionRepository studySessionRepository) {
        this.studySessionRepository = studySessionRepository;
    }

    public List<StudySession> getAllSessions() {
        return studySessionRepository.findAll();
    }

    public StudySession getSessionById(Long id) {
        return studySessionRepository.findById(id)
                .orElseThrow(() -> new StudySessionNotFoundException("StudySessionNotFoundException"));
    }

    public StudySession createSession(StudySession session) {
        return studySessionRepository.save(session);
    }

    public StudySession updateSession(Long id, StudySession updatedSession) {
        StudySession existing = studySessionRepository.findById(id)
                .orElseThrow(() -> new StudySessionNotFoundException("StudySessionNotFoundException"));

        existing.setUserId(updatedSession.getUserId());
        existing.setDeckId(updatedSession.getDeckId());
        existing.setStartTime(updatedSession.getStartTime());
        existing.setEndTime(updatedSession.getEndTime());
        existing.setScore(updatedSession.getScore());
        return studySessionRepository.save(existing);
    }

    public StudySession getDelete(Long id) {
        StudySession existing = studySessionRepository.findById(id)
                .orElseThrow(() -> new StudySessionNotFoundException("StudySessionNotFoundException"));
        studySessionRepository.delete(existing);
        return existing;
    }
}