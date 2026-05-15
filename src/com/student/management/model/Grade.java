package com.student.management.model;

import com.student.management.annotations.Metadata;
import java.io.Serializable;

/**
 * Клас, що представляє оцінку студента за конкретну дисципліну.
 */
@Metadata(description = "Оцінка")
public class Grade implements Serializable {
    private static final long serialVersionUID = 1L;

    public final Subject subject; // Дисципліна
    public final int score; // Бал (0-100)

    public Grade(Subject subject, int score) {
        this.subject = subject;
        this.score = score;
    }

    /**
     * Перевірка, чи є оцінка заборгованістю (нижче 60 балів).
     */
    public boolean isDebt() {
        return score < 60;
    }

    @Override
    public String toString() {
        return String.format("%s: %d", subject.name, score);
    }
}
