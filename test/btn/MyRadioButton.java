/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package btn;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JRadioButton;

/**
 *
 * @author evnek
 */
public class MyRadioButton extends JRadioButton {

    private Color colorActive = Color.GREEN;
    private Color colorInactive = Color.BLACK;
    String id;

    public MyRadioButton(String id) {
        super();
        this.id = id;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Dimension originalSize = super.getPreferredSize();
        Color color = (this.isSelected()) ? this.colorActive : this.colorInactive;
        g.setColor(color);
        g.fillRect(0, 0, originalSize.width, originalSize.height);
        System.out.println(this.id + " : isSelected() " + this.getModel().isSelected());
        System.out.println(this.id + " : isArmed() " + this.getModel().isArmed());
    }

    @Override
    public void setSelected(boolean selected) {
//        System.out.println(this.id + " : isSelected() " + selected);
//        System.out.println(this.id + " : isArmed() " + this.getModel().isArmed());
    }
}
