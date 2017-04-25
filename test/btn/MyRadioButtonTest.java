/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package btn;

import com.fig.gui.SortButton;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author evnek
 */
public class MyRadioButtonTest {

    static class Frame extends JFrame {

        AbstractButton button1, button2;
        JPanel panel;

      
        public Frame() {
            super();
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setPreferredSize(new Dimension(400, 300));
            this.setMinimumSize(new Dimension(400, 300));

//            button1 = new MyRadioButton("btn1");
//            button2 = new MyRadioButton("btn2");
            button1 = new SortButton();
            button2 = new SortButton();
            ButtonGroup group = new ButtonGroup();
            group.add(button1);
            group.add(button2);
            button1.setText("button text");
            
            panel = new JPanel();
            panel.setLayout(new FlowLayout());
            panel.add(button1);
            panel.add(button2);

            this.getContentPane().add(panel);
            this.setVisible(true);
        }

    }

    public static void main(String[] args) {
        new Frame().setVisible(true);
    }
}
