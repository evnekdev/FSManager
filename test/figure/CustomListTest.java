/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package figure;

import com.fig.gui.CustomListCellRenderer;
import com.fig.RegularExpression;
import com.fig.Substitution;
import com.fig.gui.CustomListCellEditor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JFrame;

/**
 *
 * @author evnek
 */
public class CustomListTest extends JFrame {

    public CustomListTest() {
        super();
        this.setSize(new Dimension(500, 300));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        JComboBox combo = new JComboBox();
        combo.setEditable(true);
        combo.setRenderer(new CustomListCellRenderer());
        combo.setEditor(new CustomListCellEditor());
        List<Substitution> list = generateList();
        
        for (int i = 0; i < list.size(); i++) {
            combo.addItem(list.get(i));
        }
        
        this.getContentPane().add(combo);
    }
    
    public static void main(String[] args) {
        new CustomListTest().setVisible(true);
    }
    
    public static List<Substitution> generateList() {
        List<Substitution> list = new ArrayList<Substitution>();
        list.add(new Substitution(new RegularExpression("(EXP|DOX63)"), "OUT"));
        list.add(new Substitution(new RegularExpression("[1-/9]"), "OUT"));
        return list;
    }
}
