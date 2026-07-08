package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity

public class RetentionMetric {

    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@NotNull(message = "userid must not be null")
    private Long userid;
@NotNull(message = "cardid must not be null")

    private Long cardid;
    @NotNull(message = "easefactor must not be null")

    private Double easefactor;
@NotNull(message = "intervaldays must not be null")
    private Integer intervaldays;
@NotNull(message = "nextreviewdate must not be null")
    private LocalDateTime nextreviewdate;

    public RetentionMetric() {
    }

    public RetentionMetric(Long id, Long userid, Long cardid, Double easefactor, Integer intervaldays, LocalDateTime nextreviewdate) {
        this.id = id;
        this.userid = userid;
        this.cardid = cardid;
        this.easefactor = easefactor;
        this.intervaldays = intervaldays;
        this.nextreviewdate = nextreviewdate;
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

    public Long getCardId() {
        return cardid;
    }

    public void setCardId(Long cardid) {
        this.cardid = cardid;
    }

    public Double getEaseFactor() {
        return easefactor;
    }

    public void setEaseFactor(Double easefactor) {
        this.easefactor = easefactor;
    }

    public Integer getIntervalDays() {
        return intervaldays;
    }

    public void setIntervalDays(Integer intervaldays) {
        this.intervaldays = intervaldays;
    }

    public LocalDateTime getNextReviewDate() {
        return nextreviewdate;
    }

    public void setNextReviewDate(LocalDateTime nextreviewdate) {
        this.nextreviewdate = nextreviewdate;
    }
}
