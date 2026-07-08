package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;


@Entity
public class Flashcard {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

    @NotNull(message = "deckid must not be null")
    private Long deckid;
  @NotNull(message = "frontcontent must not be null")
    private String frontcontent;
@NotNull(message = "backcontent must not be null")
    private String backcontent;

    public Flashcard() {
    }

    public Flashcard(int id, Long deckid, String frontcontent, String backcontent) {
        this.id = id;
        this.deckid = deckid;
        this.frontcontent = frontcontent;
        this.backcontent = backcontent;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Long getDeckId() {
        return deckid;
    }

    public void setDeckId(Long deckid) {
        this.deckid = deckid;
    }

    public String getFrontContent() {
        return frontcontent;
    }

    public void setFrontContent(String frontcontent) {
        this.frontcontent = frontcontent;
    }

    public String getBackContent() {
        return backcontent;
    }

    public void setBackContent(String backcontent) {
        this.backcontent = backcontent;
    }
}