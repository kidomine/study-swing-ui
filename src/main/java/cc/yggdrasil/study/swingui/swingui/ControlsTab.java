package cc.yggdrasil.study.swingui.swingui;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JToggleButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class ControlsTab extends JPanel
{
    public ControlsTab()
    {
        setLayout(new BorderLayout(8, 8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));

        JButton btn = new JButton("Button");
        JLabel label = new JLabel("Label:");
        JCheckBox check = new JCheckBox("Check me");
        JRadioButton radio1 = new JRadioButton("Option A");
        JRadioButton radio2 = new JRadioButton("Option B");
        ButtonGroup grp = new ButtonGroup();
        grp.add(radio1);
        grp.add(radio2);

        top.add(btn);
        top.add(label);
        top.add(check);
        top.add(radio1);
        top.add(radio2);

        add(top, BorderLayout.NORTH);

        // South: progress and slider demo
        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JProgressBar pb = new JProgressBar(0, 100);
        pb.setValue(42);
        JSlider slider = new JSlider(0, 100, 42);
        south.add(new JLabel("Progress:"));
        south.add(pb);
        south.add(new JLabel("Slider:"));
        south.add(slider);

        add(south, BorderLayout.SOUTH);

        // Center: a panel with toggle demo
        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JToggleButton toggle = new JToggleButton("Toggle");
        toggle.setToolTipText("A toggle button");
        center.add(toggle);

        add(center, BorderLayout.CENTER);
    }
}
