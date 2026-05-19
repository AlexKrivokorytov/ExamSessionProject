import javax.swing.SwingUtilities;
import repository.FileUniversityRepository;
import service.UniversityService;
import ui.MainFrame;

/**
 * Головний клас програми "Облік успішності студентів".
 * Ініціалізує шари репозиторію, сервісу та графічного інтерфейсу.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Ініціалізація репозиторію
        FileUniversityRepository repository = new FileUniversityRepository();
        
        // 2. Ініціалізація сервісного шару 
        UniversityService service = new UniversityService(repository);
        
        // 3. Запуск фонового автозбереження
        service.startAutosave();

        // 4. Запуск GUI в потоці обробки подій Swing
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame(service);
            mainFrame.setVisible(true);
        });

        System.out.println("[System] Application successfully started.");
    }
}
