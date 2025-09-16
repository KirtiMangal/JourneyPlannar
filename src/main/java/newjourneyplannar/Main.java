package newjourneyplannar;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.journeyplanner.config.AppConfig;
import newjourneyplannar.ui.MainMenu;

public class Main {
    public static void main(String[] args) {
        // Start Spring context
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // 🔹 Launch MainMenu frame
        new MainMenu().setVisible(true);
    }
}