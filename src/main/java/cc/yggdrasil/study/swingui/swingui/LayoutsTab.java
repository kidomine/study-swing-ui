package cc.yggdrasil.study.swingui.swingui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class LayoutsTab extends JPanel
{
    public LayoutsTab()
    {
        setLayout(new GridLayout(1, 3, 8, 8));

        // BorderLayout example
        JPanel borderPanel = new JPanel(new BorderLayout(4, 4));
        borderPanel.setBorder(BorderFactory.createTitledBorder("BorderLayout"));
        borderPanel.add(new JButton("North"), BorderLayout.NORTH);
        borderPanel.add(new JButton("South"), BorderLayout.SOUTH);
        borderPanel.add(new JButton("West"), BorderLayout.WEST);
        borderPanel.add(new JButton("East"), BorderLayout.EAST);
        borderPanel.add(new JLabel("Center"), BorderLayout.CENTER);

        // GridLayout example
        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 4, 4));
        gridPanel.setBorder(BorderFactory.createTitledBorder("GridLayout"));
        gridPanel.add(new JButton("1"));
        gridPanel.add(new JButton("2"));
        gridPanel.add(new JButton("3"));
        gridPanel.add(new JButton("4"));

        // FlowLayout example
        JPanel flowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        flowPanel.setBorder(BorderFactory.createTitledBorder("FlowLayout"));
        flowPanel.add(new JLabel("Label:"));
        flowPanel.add(new JTextField("Flow text", 10));
        flowPanel.add(new JButton("Action"));

        add(borderPanel);
        add(gridPanel);
        add(flowPanel);
    }
}

