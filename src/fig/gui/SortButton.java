/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fig.gui;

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
 * A custom Button class which shows the selection direction (up/down) and also can be activated/desactivated.
 * @author evnek
 */
public class SortButton extends JToggleButton {

    private Color colorUnselected, colorSelected;
    private Direction direction = Direction.DOWN;
    private Dimension dim;
    private boolean wasSelected = false;
    /**
     * 
     */
    public enum Direction {
        UP, DOWN;
    }

    public SortButton() {
        this.colorUnselected = Color.LIGHT_GRAY;
        this.colorSelected = Color.GREEN;
//        this.addActionListener(this);
        dim = new Dimension(24, 24);
    }

    /**
     * @return color in the unselected mode.
     */
    public Color getColorUnselected() {
        return colorUnselected;
    }

    /**
     * @param colorUnselected color in the unselected mode.
     */
    public void setColorUnselected(Color colorUnselected) {
        if (null == colorUnselected) {
            return;
        }
        this.colorUnselected = colorUnselected;
        this.repaint();
    }

    /**
     * @return color in the selected mode.
     */
    public Color getColorSelected() {
        return colorSelected;
    }

    /**
     * @param colorSelected color in the selected mode.
     */
    public void setColorSelected(Color colorSelected) {
        if (null == colorSelected) {
            return;
        }
        this.colorSelected = colorSelected;
        this.repaint();
    }

    /**
     * @return the button direction.
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * @param direction button direction.
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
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

        Color colorBody = (this.isSelected()) ? this.colorSelected : this.colorUnselected;
        Color colorBorder;
        if (this.isSelected()) {
            colorBorder = colorBody.darker();
        } else {
            colorBorder = colorBody;
        }

        if (this.direction == Direction.UP) {
            paintUpperTriangle(g, colorBody, colorBorder);
        }
        if (this.direction == Direction.DOWN) {
            paintLowerTriangle(g, colorBody, colorBorder);
        }

        g.dispose();
    }

    private void paintUpperTriangle(Graphics g, Color colorBody, Color colorBorder) {
//        if (this.isSelected() && this.direction == Direction.DOWN) {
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
//        if (this.isSelected() && this.direction == Direction.UP) {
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
        // a deselected button won't change its direction
        if (this.wasSelected) {
            this.wasSelected = false;
            return;
        }
        switch (this.getDirection()) {
            case UP:
                this.setDirection(Direction.DOWN);
                break;
            case DOWN:
                this.setDirection(Direction.UP);
                break;
            default: ;
        }
//        System.out.println("actionPerformed->getDirection(): " + this.getDirection());
    }
//    @Override
//    public void actionPerformed(ActionEvent event) {
//        switch (this.getDirection()) {
//            case UP:
//                this.setDirection(Direction.DOWN);
//                break;
//            case DOWN:
//                this.setDirection(Direction.UP);
//                break;
//            default: ;
//        }
//        System.out.println("actionPerformed->getDirection(): " + this.getDirection());
//
//    }
}
