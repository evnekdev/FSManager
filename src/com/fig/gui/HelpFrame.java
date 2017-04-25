/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import javax.swing.JFrame;

/**
 *
 * @author evnek
 */
public class HelpFrame extends JFrame {

    private JFrame parent;

    public HelpFrame(JFrame parent) {
        super();
        this.parent = parent;
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    
    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            this.setLocationRelativeTo(this.parent);
        }
        super.setVisible(visible);
    }
}
