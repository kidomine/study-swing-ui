package cc.yggdrasil.study.swingui;

import cc.yggdrasil.study.swingui.swingui.AdvancedTab;
import cc.yggdrasil.study.swingui.swingui.ControlsTab;
import cc.yggdrasil.study.swingui.swingui.InputsTab;
import cc.yggdrasil.study.swingui.swingui.LayoutsTab;
import org.springframework.stereotype.Component;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;

@Component
public class MainFrame extends JFrame
{
    public MainFrame()
    {
        super("Swing Controls Demo");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 480);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Controls", new ControlsTab());
        tabs.addTab("Inputs", new InputsTab());
        tabs.addTab("Layouts", new LayoutsTab());
        tabs.addTab("Advanced", new AdvancedTab());

        add(tabs, BorderLayout.CENTER);
    }

    public void run()
    {
        setVisible(true);
    }
}
