import javax.swing.SwingUtilities;
import repository.FileUniversityRepository;
import service.UniversityService;
import ui.MainFrame;

/**
 * Точка входу в програму.
 */
public class Main {
    public static void main(String[] args) {
        FileUniversityRepository repository = new FileUniversityRepository();
        UniversityService service = new UniversityService(repository);
        
        // Фонове автозбереження
        service.startAutosave();

        // Запуск Swing UI
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame(service);
            mainFrame.setVisible(true);
        });

        System.out.println("[System] Application successfully started.");
    }
}
