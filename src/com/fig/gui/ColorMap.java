/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import java.awt.Color;

/**
 *
 * @author evnek
 */
public interface ColorMap {
    
    public void setMaxColors(int maxColors);
    
    public int getMaxColors();
    
    public Color getForegroundColor(int index);
    
    public Color getBackgroundColor(int index);
    
}
