package model;

import annotations.Metadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Модель академічної групи.
 */
@Metadata(description = "Academic Group")
public class AcademicGroup implements Serializable {
    private static final long serialVersionUID = 1L;

    public final String name; // Назва
    public final List<Student> students = new ArrayList<>(); // Студенти
    public final List<Subject> subjects = new ArrayList<>(); // Дисципліни

    public AcademicGroup(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
