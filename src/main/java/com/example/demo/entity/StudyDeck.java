package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity

public class StudyDeck {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@NotNull(message = "title must not be null")
    private String title;
@NotNull(message = "description must not be null")

    private String description;
@NotNull(message = "capacity must not be null")
    private Integer capacity;
@NotNull(message = "mentorname must not be null")
    private String mentorname;

    public StudyDeck() {
    }

    public StudyDeck(Long id, String title, String description, Integer capacity, String mentorname) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.mentorname = mentorname;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getMentorName() {
        return mentorname;
    }

    public void setMentorName(String mentorname) {
        this.mentorname = mentorname;
    }
}
