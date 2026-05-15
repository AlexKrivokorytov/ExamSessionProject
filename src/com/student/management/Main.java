package com.student.management;

import com.student.management.repository.FileUniversityRepository;
import com.student.management.service.UniversityService;
import com.student.management.ui.MainFrame;
import javax.swing.SwingUtilities;

/**
 * Головний клас програми "Облік успішності студентів".
 * Ініціалізує шари репозиторію, сервісу та графічного інтерфейсу.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Ініціалізація репозиторію (Module 6)
        FileUniversityRepository repository = new FileUniversityRepository();
        
        // 2. Ініціалізація сервісного шару (Module 5)
        UniversityService service = new UniversityService(repository);
        
        // 3. Запуск фонового автозбереження (Module 8)
        service.startAutosave();

        // 4. Запуск GUI в потоці обробки подій Swing (Module 10)
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame(service);
            mainFrame.setVisible(true);
        });

        System.out.println("[System] Application successfully started.");
    }
}
