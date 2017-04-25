/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import javax.swing.AbstractButton;
import javax.swing.DefaultButtonModel;
import javax.swing.JRadioButton;
import javax.swing.JToggleButton;

/**
 *
 * @author evnek
 */
public class SortButton extends JToggleButton {

    private Color colorInactive, colorActive;
    private State state = State.DOWN;
    private Dimension dim;
    private boolean wasSelected = false;
    enum State {
        UP, DOWN;
    }

    public SortButton() {
        this.colorInactive = Color.LIGHT_GRAY;
        this.colorActive = Color.GREEN;
//        this.addActionListener(this);
        dim = new Dimension(24, 24);
    }

    public Color getColorInactive() {
        return colorInactive;
    }

    public void setColorInactive(Color colorInactive) {
        if (null == colorInactive) {
            return;
        }
        this.colorInactive = colorInactive;
        this.repaint();
    }

    public Color getColorActive() {
        return colorActive;
    }

    public void setColorActive(Color colorActive) {
        if (null == colorActive) {
            return;
        }
        this.colorActive = colorActive;
        this.repaint();
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
        this.repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        return dim;
    }

    @Override
    public Dimension getMinimumSize() {
        return dim;
    }

    @Override
    public Dimension getMaximumSize() {
        return dim;
    }

    @Override
    public void paintComponent(Graphics g) {
        ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(this.getParent().getBackground());
        g.fillRect(0, 0, this.getPreferredSize().width, this.getPreferredSize().height);

        Color colorBody = (this.isSelected()) ? this.colorActive : this.colorInactive;
        Color colorBorder;
        if (this.isSelected()) {
            colorBorder = colorBody.darker();
        } else {
            colorBorder = colorBody;
        }

        if (this.state == State.UP) {
            paintUpperTriangle(g, colorBody, colorBorder);
        }
        if (this.state == State.DOWN) {
            paintLowerTriangle(g, colorBody, colorBorder);
        }

        g.dispose();
    }

    private void paintUpperTriangle(Graphics g, Color colorBody, Color colorBorder) {
//        if (this.isSelected() && this.state == State.DOWN) {
//            return;
//        }

        Dimension size = this.getPreferredSize();
        int width = size.width, height = size.height, gap = size.height / 10;
        int[] xpoints = {0, width / 2, width, 0};
        int[] ypoints = {(height - gap) / 2, 0, (height - gap) / 2, (height - gap) / 2};
        int npoints = 4;
        g.setColor(colorBody);
        g.fillPolygon(xpoints, ypoints, npoints);
        g.setColor(colorBorder);
        g.drawPolygon(xpoints, ypoints, npoints);
    }

    private void paintLowerTriangle(Graphics g, Color colorBody, Color colorBorder) {
//        if (this.isSelected() && this.state == State.UP) {
//            return;
//        }

        Dimension size = this.getPreferredSize();
        int width = size.width, height = size.height, gap = size.height / 10;
        int[] xpoints = {0, width / 2, width, 0};
        int[] ypoints = {(height + gap) / 2, height, (height + gap) / 2, (height + gap) / 2};
        int npoints = 4;
        g.setColor(colorBody);
        g.fillPolygon(xpoints, ypoints, npoints);
        g.setColor(colorBorder);
        g.drawPolygon(xpoints, ypoints, npoints);

    }

    @Override
    public void fireItemStateChanged(ItemEvent event){
        this.wasSelected = (event.getStateChange() == ItemEvent.SELECTED);
//    System.out.println("fireItemStateChanged: " + event);
    super.fireItemStateChanged(event);
    }
            
    @Override
    protected void fireActionPerformed(ActionEvent event) {
        // assure that the internal changes happen first
        this.switchState();
        super.fireActionPerformed(event);
    }

    private void switchState() {
//        System.out.println("switchState() enabled button: " + this.getModel().isEnabled());
        // a deselected button won't change its state
        if (this.wasSelected) {
            this.wasSelected = false;
            return;
        }
        switch (this.getState()) {
            case UP:
                this.setState(State.DOWN);
                break;
            case DOWN:
                this.setState(State.UP);
                break;
            default: ;
        }
//        System.out.println("actionPerformed->getState(): " + this.getState());
    }
//    @Override
//    public void actionPerformed(ActionEvent event) {
//        switch (this.getState()) {
//            case UP:
//                this.setState(State.DOWN);
//                break;
//            case DOWN:
//                this.setState(State.UP);
//                break;
//            default: ;
//        }
//        System.out.println("actionPerformed->getState(): " + this.getState());
//
//    }
}
