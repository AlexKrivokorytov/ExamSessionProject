package com.student.management.repository;

import com.student.management.model.AcademicGroup;
import java.util.List;

/**
 * Інтерфейс репозиторію для доступу до даних університету.
 * Модуль 5: Інтерфейси.
 */
public interface UniversityRepository {
    /**
     * Зберігає список груп у постійне сховище.
     */
    void save(List<AcademicGroup> groups);

    /**
     * Завантажує список груп зі сховища.
     */
    List<AcademicGroup> load();
}
