package cc.yggdrasil.study.swingui;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

@SpringBootApplication
public class StudySwingUIApplication
{

    static void main(String[] args)
    {
        final ConfigurableApplicationContext ctx = new SpringApplicationBuilder(StudySwingUIApplication.class)
                .headless(false)
                .run(args);

        try
        {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (final Exception ignored)
        {
            // do nothing
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = ctx.getBean(MainFrame.class);
            mainFrame.run();
        });
    }
}
