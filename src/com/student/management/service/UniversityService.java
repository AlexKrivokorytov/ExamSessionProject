package com.student.management.service;

import com.student.management.model.*;
import com.student.management.repository.UniversityRepository;
import com.student.management.exception.UniException;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * Сервісний шар для управління даними університету.
 * Реалізує логіку Modules 8 (Багатопотоковість, Виключення) та 10 (Події).
 */
public class UniversityService {
    private final UniversityRepository repo;
    public final List<AcademicGroup> groups;
    private final List<Runnable> listeners = new ArrayList<>();
    
    // Модуль 8: Планувальник для багатопотокового автозбереження
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public UniversityService(UniversityRepository repo) {
        this.repo = repo;
        this.groups = repo.load(); // Завантаження даних при ініціалізації
    }

    /**
     * Запуск фонового процесу автозбереження (щохвилини).
     */
    public void startAutosave() {
        scheduler.scheduleAtFixedRate(this::save, 1, 1, TimeUnit.MINUTES);
    }

    /**
     * Реєстрація слухача подій (Module 10: Observer Pattern).
     */
    public void addListener(Runnable listener) {
        listeners.add(listener);
    }

    /**
     * Повідомлення всіх підписників про зміну даних.
     */
    private void notifyListeners() {
        listeners.forEach(Runnable::run);
    }

    /**
     * Додавання нової групи.
     * Модуль 8: Демонстрація використання власних виключень.
     */
    public void addGroup(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new UniException("Назва групи не може бути порожньою!");
        }
        groups.add(new AcademicGroup(name));
        save();
    }

    /**
     * Збереження поточного стану в репозиторій.
     */
    public void save() {
        repo.save(groups);
        notifyListeners(); // Оповіщаємо UI про необхідність оновлення
    }

    /**
     * Повертає список студентів-боржників для конкретної групи.
     */
    public List<Student> getDebtors(AcademicGroup group) {
        return group.students.stream()
                .filter(Student::hasDebts)
                .collect(Collectors.toList());
    }
}
