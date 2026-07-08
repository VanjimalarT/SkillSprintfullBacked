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

import com.example.demo.entity.Flashcard;
import com.example.demo.service.FlashcardService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class FlashcardController {

    private final FlashcardService flashcardService;

    public FlashcardController(FlashcardService flashcardService) {
        this.flashcardService = flashcardService;
    }

    @PostMapping("/save")
    public Flashcard createFlashcard(@Valid @RequestBody Flashcard flashcard) {
        return flashcardService.createFlashcard(flashcard);
    }

    @GetMapping("/get")
    public List<Flashcard> getAllFlashcards() {
        return flashcardService.getAllFlashcards();
    }

    @GetMapping("/get/{id}")
    public Flashcard getFlashcardById(@PathVariable int id) {
        return flashcardService.getFlashcardById(id);
    }

    @PutMapping("/get/{id}")
    public Flashcard updateFlashcard(@PathVariable int id, @RequestBody Flashcard flashcard) {
        return flashcardService.updateFlashcard(id, flashcard);
    }

    @DeleteMapping("/get/{id}")
    public String deleteFlashcard(@PathVariable int id) {
        flashcardService.getDelete(id);
        return "Flashcard deleted successfully with id: " + id;
    }
}