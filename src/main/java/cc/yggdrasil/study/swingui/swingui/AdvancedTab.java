package cc.yggdrasil.study.swingui.swingui;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout;

public class AdvancedTab extends JPanel
{
    public AdvancedTab()
    {
        setLayout(new GridLayout(1, 2, 8, 8));

        // Left: JTable example
        String[] cols = {"ID", "Name", "Value"};
        Object[][] data = {
                {1, "Alpha", 12.3},
                {2, "Beta", 45.6},
                {3, "Gamma", 78.9}
        };
        JTable table = new JTable(new DefaultTableModel(data, cols));
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("JTable"));

        // Right: JTree example
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Root");
        DefaultMutableTreeNode childA = new DefaultMutableTreeNode("Child A");
        childA.add(new DefaultMutableTreeNode("Leaf A1"));
        childA.add(new DefaultMutableTreeNode("Leaf A2"));
        DefaultMutableTreeNode childB = new DefaultMutableTreeNode("Child B");
        childB.add(new DefaultMutableTreeNode("Leaf B1"));
        root.add(childA);
        root.add(childB);
        JTree tree = new JTree(root);
        JScrollPane treeScroll = new JScrollPane(tree);
        treeScroll.setBorder(BorderFactory.createTitledBorder("JTree"));

        add(tableScroll);
        add(treeScroll);
    }
}

