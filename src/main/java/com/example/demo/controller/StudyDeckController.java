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

import com.example.demo.entity.StudyDeck;
import com.example.demo.service.StudyDeckService;

import jakarta.validation.Valid;
@RequestMapping("/auth")
@RestController
public class StudyDeckController {

    private final StudyDeckService studyDeckService;

    public StudyDeckController(StudyDeckService studyDeckService) {
        this.studyDeckService = studyDeckService;
    }

    @PostMapping("/gett")
    public StudyDeck createDeck(@Valid@RequestBody StudyDeck deck) {
        return studyDeckService.createDeck(deck);
    }

    @GetMapping("/gett")
    public List<StudyDeck> getAllDecks() {
        return studyDeckService.getAllDecks();
    }

    @GetMapping("/gett/{id}")
    public StudyDeck getDeckById(@PathVariable Long id) {
        return studyDeckService.getDeckById(id);
    }

    @PutMapping("/gett/{id}")
    public StudyDeck updateDeck(@PathVariable Long id, @RequestBody StudyDeck deck) {
        return studyDeckService.updateDeck(id, deck);
    }

    @DeleteMapping("/gett/{id}")
    public String deleteDeck(@PathVariable Long id) {
        studyDeckService.deleteDeck(id);
        return "Deck deleted successfully with id: " + id;
    }
}