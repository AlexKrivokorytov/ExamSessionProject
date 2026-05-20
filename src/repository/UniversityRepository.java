package repository;

import model.AcademicGroup;
import java.util.List;

/**
 * Інтерфейс репозиторію.
 */
public interface UniversityRepository {
    /**
     * Зберегти дані.
     */
    void save(List<AcademicGroup> groups);

    /**
     * Завантажити дані.
     */
    List<AcademicGroup> load();
}
