package model;

import annotations.Metadata;
import java.io.Serializable;

/**
 * Модель оцінки.
 */
@Metadata(description = "Grade")
public class Grade implements Serializable {
    private static final long serialVersionUID = 1L;

    public final Subject subject; // Дисципліна
    public final int score; // Бал

    public Grade(Subject subject, int score) {
        this.subject = subject;
        this.score = score;
    }

    /**
     * Перевірка на заборгованість (менше 60 балів).
     */
    public boolean isDebt() {
        return score < 60;
    }

    @Override
    public String toString() {
        return String.format("%s: %d", subject.name, score);
    }
}
