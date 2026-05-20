package service;

import model.*;
import repository.UniversityRepository;
import exception.UniException;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * Сервісний шар для управління даними університету.
 */
public class UniversityService {
    private final UniversityRepository repo;
    public final List<AcademicGroup> groups;
    private final List<Runnable> listeners = new ArrayList<>();
    
    // Планувальник для автозбереження
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public UniversityService(UniversityRepository repo) {
        this.repo = repo;
        this.groups = repo.load(); // Завантаження даних при старті
    }

    /**
     * Запуск автозбереження (щохвилини).
     */
    public void startAutosave() {
        scheduler.scheduleAtFixedRate(this::save, 1, 1, TimeUnit.MINUTES);
    }

    /**
     * Реєстрація слухача оновлень.
     */
    public void addListener(Runnable listener) {
        listeners.add(listener);
    }

    /**
     * Оповіщення слухачів про зміни.
     */
    private void notifyListeners() {
        listeners.forEach(Runnable::run);
    }

    /**
     * Додавання групи.
     */
    public void addGroup(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new UniException("Group name cannot be empty!");
        }
        groups.add(new AcademicGroup(name));
        save();
    }

    /**
     * Додавання студента.
     */
    public void addStudent(AcademicGroup group, String id, String fullName) {
        if (id == null || id.trim().isEmpty()) {
            throw new UniException("Student ID cannot be empty!");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new UniException("Student name cannot be empty!");
        }
        String cleanId = id.trim();
        boolean idExists = groups.stream()
                .flatMap(g -> g.students.stream())
                .anyMatch(s -> s.id.equalsIgnoreCase(cleanId));
        if (idExists) {
            throw new UniException("Student with ID '" + cleanId + "' already exists!");
        }
        group.students.add(new Student(cleanId, fullName.trim()));
        save();
    }

    /**
     * Додавання предмету.
     */
    public void addSubject(AcademicGroup group, String name, SubjectType type) {
        if (name == null || name.trim().isEmpty()) {
            throw new UniException("Subject name cannot be empty!");
        }
        if (type == null) {
            throw new UniException("Control type must be selected!");
        }
        group.subjects.add(new Subject(name.trim(), java.time.LocalDate.now(), type));
        save();
    }

    /**
     * Додавання оцінки.
     */
    public void addGrade(Student student, Subject subject, String scoreStr) {
        if (scoreStr == null || scoreStr.trim().isEmpty()) {
            throw new UniException("Grade score cannot be empty!");
        }
        int score;
        try {
            score = Integer.parseInt(scoreStr.trim());
        } catch (NumberFormatException e) {
            throw new UniException("Grade score must be an integer!");
        }
        if (score < 0 || score > 100) {
            throw new UniException("Grade score must be in range 0 to 100!");
        }
        student.grades.add(new Grade(subject, score));
        save();
    }

    /**
     * Збереження стану та оновлення UI.
     */
    public void save() {
        repo.save(groups);
        notifyListeners();
    }

    /**
     * Отримання списку боржників групи.
     */
    public List<Student> getDebtors(AcademicGroup group) {
        return group.students.stream()
                .filter(Student::hasDebts)
                .collect(Collectors.toList());
    }
}
