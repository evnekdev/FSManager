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
public class RGBColorMap implements ColorMap {

    private static final int DEFAULT_MAX_COLORS = 10;
    private static final float HUE = 0.2f;
    private static final float SATURATION = 0.3f;
    private static final float BRIGHTNESS = 0.98f;
//    private final Color[] background, foreground;
    private int maxColors;

    public RGBColorMap() {
        this(RGBColorMap.DEFAULT_MAX_COLORS);
    }

    public RGBColorMap(int maxColors) {
        this.setMaxColors(maxColors);
//        background = new Color[maxColors];
//        foreground = new Color[maxColors];
//        generateBackground();
//        generateForeground();
    }

//    private void generateBackground() {
//        float hue;
//        for (int i = 0; i < this.background.length; i++){
//            hue = ((float)i)/this.getColorNumber();
//        this.background[i] = Color.getHSBColor(hue, RGBColorMap.SATURATION, RGBColorMap.BRIGHTNESS);
//        }
//    }
//    private void generateForeground(){
//    for (int i = 0; i < this.foreground.length; i++){
//    this.foreground[i] = ((i % 2) == 0) ? Color.BLACK : Color.BLUE;
//    }
//    }
    @Override
    public void setMaxColors(int maxColors) {
        if (maxColors > 0) {
            this.maxColors = maxColors;
        } else {
            this.maxColors = RGBColorMap.DEFAULT_MAX_COLORS;
        }
    }

    @Override
    public Color getBackgroundColor(int index) {
//        return this.background[index % (this.getColorNumber())];
        float hue, sat, bri;
//        hue = RGBColorMap.HUE;
        hue = ((float) index) / this.getMaxColors();
        sat = RGBColorMap.SATURATION;
//        sat = ((float) index) / this.getMaxColors();
        bri = RGBColorMap.BRIGHTNESS;
//        bri = ((float) index) / this.getMaxColors();
        return Color.getHSBColor(hue, sat, bri);
    }

    @Override
    public Color getForegroundColor(int index) {
//        return this.foreground[index % (this.getColorNumber())];
//        return ((index % 2) == 0) ? Color.BLACK : Color.BLUE;
        return Color.BLACK;
    }

    @Override
    public int getMaxColors() {
//        return this.background.length;
        return this.maxColors;
    }
}
