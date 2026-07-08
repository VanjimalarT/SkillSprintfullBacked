package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity

public class StudySession {

   @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
    @NotNull(message = "userid must not be null")

    private Long userid;
    @NotNull(message = "deckid must not be null")

    private Long deckid;
@NotNull(message = "starttime must not be null")
    private LocalDateTime starttime;
@NotNull(message = "endtime must not be null")
    private LocalDateTime endtime;
@NotNull(message = "score must not be null")
    private Integer score;

    public StudySession() {
    }

    public StudySession(Long id, Long userid, Long deckid, LocalDateTime starttime, LocalDateTime endtime, Integer score) {
        this.id = id;
        this.userid = userid;
        this.deckid = deckid;
        this.starttime = starttime;
        this.endtime = endtime;
        this.score = score;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userid;
    }

    public void setUserId(Long userid) {
        this.userid = userid;
    }

    public Long getDeckId() {
        return deckid;
    }

    public void setDeckId(Long deckid) {
        this.deckid = deckid;
    }

    public LocalDateTime getStartTime() {
        return starttime;
    }

    public void setStartTime(LocalDateTime starttime) {
        this.starttime = starttime;
    }

    public LocalDateTime getEndTime() {
        return endtime;
    }

    public void setEndTime(LocalDateTime endtime) {
        this.endtime = endtime;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
