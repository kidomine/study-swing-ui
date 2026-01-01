package cc.yggdrasil.study.swingui;

import cc.yggdrasil.study.swingui.swingui.AdvancedTab;
import cc.yggdrasil.study.swingui.swingui.ControlsTab;
import cc.yggdrasil.study.swingui.swingui.InputsTab;
import cc.yggdrasil.study.swingui.swingui.LayoutsTab;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.BorderLayout;

public class DemoFrame extends JFrame
{
    public DemoFrame()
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

    public static void main(String[] args)
    {
        // Use the system look and feel for a more native appearance when possible
        try
        {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (final Exception ignored)
        {
            // do nothing
        }

        SwingUtilities.invokeLater(() -> {
            DemoFrame f = new DemoFrame();
            f.setVisible(true);
        });
    }
}

