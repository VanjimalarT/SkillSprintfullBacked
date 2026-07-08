package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Flashcard;
import com.example.demo.exception.FlashcardNotFoundException;
import com.example.demo.repository.FlashcardRepository;

@Service
public class FlashcardService {

    private final FlashcardRepository flashcardRepository ;
    public FlashcardService(FlashcardRepository flashcardRepository) {
    this.flashcardRepository = flashcardRepository;
}


    public List<Flashcard> getAllFlashcards() {
        return flashcardRepository.findAll();
    }

    public Flashcard getFlashcardById(int id) {
        return flashcardRepository.findById(id).orElseThrow(()->new FlashcardNotFoundException("FlashcardNotFoundException"));
    }

    public Flashcard createFlashcard(Flashcard flashcard) {
        return flashcardRepository.save(flashcard);
    }

    public Flashcard updateFlashcard(int id, Flashcard updatedFlashcard) {
        Flashcard viewData = flashcardRepository.findById(id).orElseThrow(()->new FlashcardNotFoundException("FlashcardNotFoundException"));
        
        
        viewData.setDeckId(updatedFlashcard.getDeckId());
        viewData.setFrontContent(updatedFlashcard.getFrontContent());
        viewData.setBackContent(updatedFlashcard.getBackContent());
        return flashcardRepository.save(viewData);
    }

    public Flashcard  getDelete(int id) {
        Flashcard  skp=flashcardRepository.findById(id).orElseThrow(()->new FlashcardNotFoundException("FlashcardNotFoundException"));
        flashcardRepository.delete(skp);
        return skp;
    }
}