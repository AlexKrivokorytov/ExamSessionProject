import model.*;
import repository.FileUniversityRepository;
import java.time.LocalDate;
import java.util.*;

/**
 * Утиліта для генерації тестових даних (75 студентів у групах від 6.1210 до 6.1214).
 * Записує згенеровані дані у файл, вказаний в конфігурації репозиторію.
 */
public class SeedGenerator {
    public static void main(String[] args) {
        System.out.println("[SeedGenerator] Starting generation of seed data...");

        List<String> firstNames = Arrays.asList(
            "Ivan", "Petro", "Mariya", "Olga", "Andriy", "Oleksandr", "Dmytro", 
            "Tetyana", "Nataliya", "Sergiy", "Anna", "Olena", "Maxim", "Yuriy", "Iryna"
        );
        List<String> lastNames = Arrays.asList(
            "Ivanov", "Petrov", "Sydorenko", "Kovalenko", "Shevchenko", "Melnyk", 
            "Bondarenko", "Boyko", "Tkachenko", "Kravchenko", "Koval", "Oliynyk", 
            "Shevchuk", "Moroz", "Lysenko"
        );

        String[] groupNames = {"6.1210", "6.1211", "6.1212", "6.1213", "6.1214"};
        
        List<AcademicGroup> groups = new ArrayList<>();
        Random rand = new Random();
        int studentCounter = 1;

        for (String groupName : groupNames) {
            AcademicGroup group = new AcademicGroup(groupName);
            
            // Створення предметів для групи
            Subject math = new Subject("Mathematics", LocalDate.now().minusDays(rand.nextInt(10)), SubjectType.EXAM);
            Subject prog = new Subject("OOP Java", LocalDate.now().minusDays(rand.nextInt(10)), SubjectType.EXAM);
            Subject db = new Subject("Databases", LocalDate.now().minusDays(rand.nextInt(10)), SubjectType.CREDIT);
            Subject network = new Subject("Networks", LocalDate.now().minusDays(rand.nextInt(10)), SubjectType.CREDIT);
            
            group.subjects.add(math);
            group.subjects.add(prog);
            group.subjects.add(db);
            group.subjects.add(network);

            // Генеруємо 15 студентів у кожній групі (разом 75)
            for (int i = 0; i < 15; i++) {
                String firstName = firstNames.get(rand.nextInt(firstNames.size()));
                String lastName = lastNames.get(rand.nextInt(lastNames.size()));
                String fullName = lastName + " " + firstName;
                String studentId = String.format("ST-%04d", studentCounter++);
                
                Student student = new Student(studentId, fullName);
                
                // Випадкові оцінки для предметів (40-100)
                student.grades.add(new Grade(math, 40 + rand.nextInt(61)));
                student.grades.add(new Grade(prog, 40 + rand.nextInt(61)));
                student.grades.add(new Grade(db, 40 + rand.nextInt(61)));
                student.grades.add(new Grade(network, 40 + rand.nextInt(61)));
                
                group.students.add(student);
            }
            
            groups.add(group);
            System.out.println("[SeedGenerator] Generated group: " + groupName + " with 15 students.");
        }

        FileUniversityRepository repository = new FileUniversityRepository();
        repository.save(groups);
        
        System.out.println("[SeedGenerator] Successfully generated 75 students and saved to repository.");
    }
}
