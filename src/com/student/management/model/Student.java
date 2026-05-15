package com.student.management.model;

import com.student.management.annotations.Metadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Модель студента.
 * Містить список оцінок та логіку перевірки заборгованостей.
 */
@Metadata(description = "Студент університету")
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    public final String id; // Номер заліковки
    public final String fullName; // ПІБ
    public final List<Grade> grades = new ArrayList<>(); // Список оцінок

    public Student(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    /**
     * Перевіряє, чи має студент хоча б одну незадовільну оцінку.
     */
    public boolean hasDebts() {
        return grades.stream().anyMatch(Grade::isDebt);
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", fullName, id);
    }
}
