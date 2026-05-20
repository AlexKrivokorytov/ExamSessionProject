package model;

import annotations.Metadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Модель студента.
 */
@Metadata(description = "Student")
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    public final String id; // Номер заліковки
    public final String fullName; // ПІБ
    public final List<Grade> grades = new ArrayList<>(); // Оцінки

    public Student(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    /**
     * Перевірка наявності заборгованостей.
     */
    public boolean hasDebts() {
        return grades.stream().anyMatch(Grade::isDebt);
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", fullName, id);
    }
}
