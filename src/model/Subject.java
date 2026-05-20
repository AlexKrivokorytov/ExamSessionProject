package model;

import annotations.Metadata;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * Модель навчальної дисципліни.
 */
@Metadata(description = "Subject")
public class Subject implements Serializable {
    private static final long serialVersionUID = 1L;

    public final String name; // Назва
    public final LocalDate date; // Дата
    public final SubjectType type; // Тип контролю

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
