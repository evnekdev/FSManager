/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;

/**
 *
 * @author evnek
 */
public class GraphicsScaler {

    public static final GraphicsScaler INSTANCE = new GraphicsScaler();
    public static final int REFERENCE_WIDTH = 1366;
    public static final int REFERENCE_HEIGHT = 768;
    private final int currentWidth, currentHeight;

    private GraphicsScaler() {
        this.currentWidth = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDisplayMode().getWidth();
        this.currentHeight = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDisplayMode().getHeight();
    }

    public int getCurrentWidth() {
        return this.currentWidth;
    }

    public int getCurrentHeight() {
        return this.currentHeight;
    }

    public int getReferenceWidth() {
        return GraphicsScaler.REFERENCE_WIDTH;
    }

    public int getReferenceHeight() {
        return GraphicsScaler.REFERENCE_HEIGHT;
    }

    public void scaleComponent(Component comp) {
//        System.out.println("Scaling " + comp.toString());        
        Dimension minSize, prefSize, maxSize, size;
        minSize = comp.getMinimumSize();
        prefSize = comp.getPreferredSize();
        maxSize = comp.getMaximumSize();
        size = comp.getSize();
        scaleDimension(minSize);
        scaleDimension(prefSize);
        scaleDimension(maxSize);
        scaleDimension(size);
        comp.setMinimumSize(minSize);
        comp.setPreferredSize(prefSize);
        comp.setMaximumSize(maxSize);
        comp.setSize(size);
    }

    private void scaleDimension(Dimension dim) {
        dim.width *= this.getCurrentWidth();
        dim.width /= this.getReferenceWidth();
        dim.height *= this.getCurrentHeight();
        dim.height /= this.getReferenceHeight();
    }

    public void scaleContainer(Container container) {
//        System.out.println("current width: " + this.getCurrentWidth() + "px current height: " + this.getCurrentHeight() + "px");
        scaleComponent(container);
        int compCount = container.getComponentCount();
        for (int i = 0; i < compCount; i++) {
            if (container.getComponent(i) instanceof Container){
            scaleContainer((Container) container.getComponent(i));
            }
            else{
            scaleComponent(container.getComponent(i));
            }
        }
    }
}
