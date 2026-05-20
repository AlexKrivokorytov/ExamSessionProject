package repository;

import model.AcademicGroup;
import java.io.*;
import java.util.*;

/**
 * Реалізація репозиторію з роботою через файл серіалізації.
 */
public class FileUniversityRepository implements UniversityRepository {
    private final String dbFile;

    public FileUniversityRepository() {
        Properties props = new Properties();
        String defaultPath = "university_data.ser";
        String path;
        
        // Зчитування файлу конфігурації
        try (InputStream in = new FileInputStream("config.properties")) {
            props.load(in);
            path = props.getProperty("db.file", defaultPath);
        } catch (IOException e) {
            path = defaultPath; // Дефолтний шлях
        }
        this.dbFile = path;
    }

    @Override
    public void save(List<AcademicGroup> groups) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dbFile))) {
            oos.writeObject(groups);
        } catch (IOException e) {
            System.err.println("Error saving database: " + e.getMessage());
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
            System.err.println("Error loading database: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
