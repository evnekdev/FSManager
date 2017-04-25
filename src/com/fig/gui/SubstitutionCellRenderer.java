/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import com.fig.FigureMerger;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Insets;
import java.io.File;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author evnek
 */
public class SubstitutionCellRenderer extends JLabel implements TableCellRenderer {

    public static final int ABSOLUTE_PATH_LEFT = 0;
    public static final int RELATIVE_PATH_LEFT = 1;
    public static final int NAME_ONLY_LEFT = 2;
    public static final int ABSOLUTE_PATH_RIGHT = 3;
    public static final int RELATIVE_PATH_RIGHT = 4;
    public static final int NAME_ONLY_RIGHT = 5;
    private final Insets insets = new Insets(0, 10, 0, 10);
    private FigureMerger merger;
    private ColorMap map;
    private int leftShowPolicy;
    private int rightShowPolicy;
    private final AbstractTableModel model;
//    private Color firstBackground = Color.WHITE;
//    private Color secondBackground = Color.LIGHT_GRAY;
//    private Color firstForeground = Color.BLACK;
//    private Color secondForeground = Color.BLUE;

    public SubstitutionCellRenderer(FigureMerger merger, AbstractTableModel model) {
        super();
        this.merger = merger;
        this.model = model;
        this.setBorder(new EmptyBorder(insets));
        this.setOpaque(true);
        this.map = new RGBColorMap();
        leftShowPolicy = NAME_ONLY_LEFT;
        rightShowPolicy = NAME_ONLY_RIGHT;
    }

    public void setLeftShowPolicy(int policy) {
        if (policy == ABSOLUTE_PATH_LEFT || policy == RELATIVE_PATH_LEFT || policy == NAME_ONLY_LEFT) {
            this.leftShowPolicy = policy;
            this.model.fireTableDataChanged();
        }
    }

    public void setRightShowPolicy(int policy) {
        if (policy == ABSOLUTE_PATH_RIGHT || policy == RELATIVE_PATH_RIGHT || policy == NAME_ONLY_RIGHT) {
            this.rightShowPolicy = policy;
            this.model.fireTableDataChanged();
        }
    }

    @Override
    public synchronized Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        int groupIndex = this.merger.getGroupIndex(row);
        this.map.setMaxColors(this.merger.getNumberOfGroups());
        Color colorBackground = this.map.getBackgroundColor(groupIndex);
        Color colorForeground = this.map.getForegroundColor(groupIndex);
        this.setBackground(colorBackground);
        this.setForeground(colorForeground);
        if (null != value) {
            String text = "";
            if (column == 0) {
                switch (this.leftShowPolicy) {
                    case ABSOLUTE_PATH_LEFT:
                        text = ((File) value).getAbsolutePath();
                        break;
                    case RELATIVE_PATH_LEFT:
                        text = ((File) value).getPath();
                        break;
                    case NAME_ONLY_LEFT:
                        text = ((File) value).getName();
                        break;
                    default:
                        break;
                }
            }
            if (column == 1) {
                switch (this.rightShowPolicy) {
                    case ABSOLUTE_PATH_RIGHT:
                        text = ((File) value).getAbsolutePath();
                        break;
                    case RELATIVE_PATH_RIGHT:
                        text = ((File) value).getPath();
                        break;
                    case NAME_ONLY_RIGHT:
                        text = ((File) value).getName();
                        break;
                    default:
                        break;
                }
            }
            this.setText(text);
            FontMetrics metrics = table.getGraphics().getFontMetrics(this.getFont());
            int height = metrics.getHeight();
            int width = metrics.stringWidth(text);
//            System.out.println("Metric width: " + metrics.stringWidth("gsgjietotpowutpowutirwuifougfsihglsflkdjkdljlkqjreteqtwitpoqeityupiuposugpohfupogdusfhksdjfkldjgklfsgjadkljgkflhjsklhjfklsjkrjpowiwopti"));
//            System.out.println("Metric width: " + width);
//            System.out.println("text: " + text);
            // by default, JLabel does not show strings completely if their length exceeds a certain value 
            Border border = this.getBorder();
            this.setPreferredSize(new Dimension(width + insets.left + insets.right+2, height + insets.bottom + insets.top));
//            this.setPreferredSize(new Dimension(600, 16));
//             System.out.println("getTableCellRendererComponent().getPreferredSize(): " + this.getPreferredSize());
//            this.setText(((File) value).getName());
        } else {
            this.setText("");
        }
//        this.setMinimumSize(this.getPreferredSize());
//        System.out.println("getTableCellRendererComponent().getPreferredSize(): " + this.getPreferredSize());
        return this;
    }
}
