/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fig.gui;

import java.awt.Color;

/**
 * An interface defining an abstract ColorMap.
 * @author evnek
 */
public interface ColorMap {
    
    /**
     * @param colorsNumber number of color gradations.
     */
    public void setColorsNumber(int colorsNumber);
    /**
    * @return number of color gradations.
    */
    public int geColorsNumber();
    /**
     * @param index color index.
     * @return corresponding foreground color.
     */
    public Color getForegroundColor(int index);
    /**
     * @param index color index.
     * @return corresponding background color.
     */
    public Color getBackgroundColor(int index);
    
}
