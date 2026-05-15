package com.student.management.model;

import com.student.management.annotations.Metadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Модель академічної групи.
 * Об'єднує студентів та список дисциплін.
 */
@Metadata(description = "Академічна група")
public class AcademicGroup implements Serializable {
    private static final long serialVersionUID = 1L;

    public final String name; // Назва групи (наприклад, 6.1214)
    public final List<Student> students = new ArrayList<>(); // Студенти групи
    public final List<Subject> subjects = new ArrayList<>(); // Дисципліни сесії

    public AcademicGroup(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
