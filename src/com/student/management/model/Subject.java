package com.student.management.model;

import com.student.management.annotations.Metadata;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * Клас, що описує навчальну дисципліну.
 * Модуль 4: Реалізація ООП.
 */
@Metadata(description = "Навчальна дисципліна")
public class Subject implements Serializable {
    private static final long serialVersionUID = 1L;

    public final String name; // Назва дисципліни
    public final LocalDate date; // Дата контролю
    public final SubjectType type; // Тип (Іспит/Залік)

    public Subject(String name, LocalDate date, SubjectType type) {
        this.name = name;
        this.date = date;
        this.type = type;
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", name, type);
    }
}
