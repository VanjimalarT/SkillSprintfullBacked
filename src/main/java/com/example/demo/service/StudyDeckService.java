package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.StudyDeck;
import com.example.demo.exception.StudyDeckNotFoundException;
import com.example.demo.repository.StudyDeckRepository;

@Service
public class StudyDeckService {

    private final StudyDeckRepository studyDeckRepository;

    public StudyDeckService(StudyDeckRepository studyDeckRepository) {
        this.studyDeckRepository = studyDeckRepository;
    }

    public List<StudyDeck> getAllDecks() {
        return studyDeckRepository.findAll();
    }

    public StudyDeck getDeckById(Long id) {
        return studyDeckRepository.findById(id)
                .orElseThrow(() -> new StudyDeckNotFoundException("StudyDeckNotFoundException"));
    }

    public StudyDeck createDeck(StudyDeck deck) {
        return studyDeckRepository.save(deck);
    }

    public StudyDeck updateDeck(Long id, StudyDeck updatedDeck) {
        StudyDeck existing = studyDeckRepository.findById(id)
                .orElseThrow(() -> new StudyDeckNotFoundException("StudyDeckNotFoundException"));

        existing.setTitle(updatedDeck.getTitle());
        existing.setDescription(updatedDeck.getDescription());
        existing.setCapacity(updatedDeck.getCapacity());
        existing.setMentorName(updatedDeck.getMentorName());
        return studyDeckRepository.save(existing);
    }

    public StudyDeck getDelete(Long id) {
        StudyDeck existing = studyDeckRepository.findById(id)
                .orElseThrow(() -> new StudyDeckNotFoundException("StudyDeckNotFoundException"));
        studyDeckRepository.delete(existing);
        return existing;
    }

    public void deleteDeck(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteDeck'");
    }
}