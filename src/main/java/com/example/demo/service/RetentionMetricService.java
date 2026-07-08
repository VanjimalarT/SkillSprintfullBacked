package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.RetentionMetric;
import com.example.demo.exception.RetentionMetricNotFoundException;
import com.example.demo.repository.RetentionMetricRepository;

@Service
public class RetentionMetricService {

    private final RetentionMetricRepository retentionMetricRepository;

    public RetentionMetricService(RetentionMetricRepository retentionMetricRepository) {
        this.retentionMetricRepository = retentionMetricRepository;
    }

    public List<RetentionMetric> getAllMetrics() {
        return retentionMetricRepository.findAll();
    }

    public RetentionMetric getMetricById(Long id) {
        return retentionMetricRepository.findById(id)
                .orElseThrow(() -> new RetentionMetricNotFoundException("RetentionMetricNotFoundException"));
    }

    public RetentionMetric createMetric(RetentionMetric metric) {
        return retentionMetricRepository.save(metric);
    }

    public RetentionMetric updateMetric(Long id, RetentionMetric updatedMetric) {
        RetentionMetric existing = retentionMetricRepository.findById(id)
                .orElseThrow(() -> new RetentionMetricNotFoundException("RetentionMetricNotFoundException"));

        existing.setUserId(updatedMetric.getUserId());
        existing.setCardId(updatedMetric.getCardId());
        existing.setEaseFactor(updatedMetric.getEaseFactor());
        existing.setIntervalDays(updatedMetric.getIntervalDays());
        existing.setNextReviewDate(updatedMetric.getNextReviewDate());
        return retentionMetricRepository.save(existing);
    }

    public RetentionMetric getDelete(Long id) {
        RetentionMetric existing = retentionMetricRepository.findById(id)
                .orElseThrow(() -> new RetentionMetricNotFoundException("RetentionMetricNotFoundException"));
        retentionMetricRepository.delete(existing);
        return existing;
    }
}
