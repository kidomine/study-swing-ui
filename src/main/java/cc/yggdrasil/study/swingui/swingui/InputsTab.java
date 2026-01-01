package cc.yggdrasil.study.swingui.swingui;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class InputsTab extends JPanel
{
    public InputsTab()
    {
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        form.add(new JLabel("Text Field:"), c);
        c.gridx = 1;
        JTextField tf = new JTextField(20);
        tf.setText("Sample text");
        form.add(tf, c);

        c.gridx = 0;
        c.gridy = 1;
        form.add(new JLabel("Password:"), c);
        c.gridx = 1;
        JPasswordField pw = new JPasswordField(20);
        pw.setText("secret");
        form.add(pw, c);

        c.gridx = 0;
        c.gridy = 2;
        form.add(new JLabel("Combo Box:"), c);
        c.gridx = 1;
        JComboBox<String> combo = new JComboBox<>(new String[]{"Red", "Green", "Blue", "Yellow"});
        combo.setSelectedIndex(1);
        form.add(combo, c);

        c.gridx = 0;
        c.gridy = 3;
        form.add(new JLabel("List:"), c);
        c.gridx = 1;
        JList<String> list = new JList<>(new String[]{"One", "Two", "Three", "Four"});
        list.setVisibleRowCount(4);
        form.add(new JScrollPane(list), c);

        add(form, BorderLayout.NORTH);

        JTextArea area = new JTextArea(8, 40);
        area.setText("This is a JTextArea.\nYou can type multiple lines here.");
        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}

