package com.student.management.repository;

import com.student.management.model.AcademicGroup;
import java.io.*;
import java.util.*;

/**
 * Реалізація репозиторію для зберігання даних у бінарному файлі.
 * Модуль 6: Робота з бібліотеками Java та властивостями (Properties).
 */
public class FileUniversityRepository implements UniversityRepository {
    private final String dbFile;

    public FileUniversityRepository() {
        Properties props = new Properties();
        String defaultPath = "university_data.ser";
        String path;
        
        // Читання налаштувань із зовнішнього файлу конфігурації
        try (InputStream in = new FileInputStream("config.properties")) {
            props.load(in);
            path = props.getProperty("db.file", defaultPath);
        } catch (IOException e) {
            path = defaultPath; // Резервний шлях, якщо конфіг не знайдено
        }
        this.dbFile = path;
    }

    @Override
    public void save(List<AcademicGroup> groups) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dbFile))) {
            oos.writeObject(groups);
        } catch (IOException e) {
            System.err.println("Помилка при збереженні: " + e.getMessage());
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<AcademicGroup> load() {
        File file = new File(dbFile);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream is = new ObjectInputStream(new FileInputStream(dbFile))) {
            return (List<AcademicGroup>) is.readObject();
        } catch (Exception e) {
            System.err.println("Помилка при завантаженні: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
