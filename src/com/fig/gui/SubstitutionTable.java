/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import com.fig.FigureMerger;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.AbstractButton;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.text.html.parser.DTDConstants;

/**
 *
 * @author evnek
 */
public class SubstitutionTable extends JTable implements MouseListener {

    private final FigureMergerWithGUI merger;
    private final SubstitutionHeaderRenderer headerRenderer;
    private final SubstitutionCellRenderer cellRenderer;
    private final SubstitutionTableModel tableModel;

    public SubstitutionTable(FigureMergerWithGUI merger) {
        super();
        this.merger = merger;
        tableModel = new SubstitutionTableModel(this.merger);
        cellRenderer = new SubstitutionCellRenderer(merger, tableModel);
        headerRenderer = new SubstitutionHeaderRenderer(merger, cellRenderer);
        this.setModel(tableModel);
        merger.setTableModel(tableModel);
        merger.setTable(this);
        this.setDefaultRenderer(Object.class, cellRenderer);

        this.getTableHeader().setDefaultRenderer(headerRenderer);
//        for (int i = 0; i < this.getColumnCount(); i++) {
//            this.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
//        }

        this.getTableHeader().addMouseListener(this);
        this.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
//        System.out.println(this.getPreferredSize());
    }

//    @Override
//    public Dimension getPreferredScrollableViewportSize(){
//    return new Dimension(300, 300);
//    }
//    @Override
//    public void actionPerformed(ActionEvent event){
//
//    }
//    @Override
//    public Dimension getPreferredSize(){
//    return new Dimension(300, 300);
//    }
//    @Override
//    public Dimension getMinimumSize(){
//    return new Dimension(100, 100);
//    }
    public void adjustColumns() {
//        Dimension dim1 = getColumnSize(0);
//        Dimension dim2 = getColumnSize(1);
//        this.getColumnModel().getColumn(0).setPreferredWidth(dim1.width);
//        this.getColumnModel().getColumn(1).setPreferredWidth(dim2.width);
//        this.getColumnModel().getColumn(0).setMaxWidth(dim1.width);
//        this.getColumnModel().getColumn(1).setMaxWidth(dim2.width);
    }

    public Dimension getColumnSize(int index) {
        if (index < 0 || index > 1) {
            return new Dimension(100, 16);
        }
        Dimension dim = new Dimension(0, 0);
        int maxWidth = 0;
        Component comp;
        Object obj = new Object();
        comp = headerRenderer.getTableCellRendererComponent(this, obj, false, false, 0, index);
        maxWidth = Math.max(comp.getPreferredSize().width, maxWidth);
        dim.height += comp.getPreferredSize().height;
        int rows = merger.getNumberOfFiles();
        for (int j = 1; j < rows; j++) {
            obj = (index == 0) ? merger.getFileAt(j) : merger.getHead(j);
            comp = cellRenderer.getTableCellRendererComponent(this, obj, false, false, j, index);
            maxWidth = Math.max(comp.getPreferredSize().width, maxWidth);
            dim.height += comp.getPreferredSize().height;
        }
        dim.width = maxWidth;
        return dim;
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension dim1, dim2;
        dim1 = getColumnSize(0);
        dim2 = getColumnSize(1);
        return new Dimension(dim1.width + dim2.width, Math.max(dim1.height, dim2.height));
    }

//    @Override
//    public Dimension getPreferredScrollableViewportSize() {
//        return this.getPreferredSize();
//    }
//    @Override
//    public Dimension getPreferredSize() {
//        Dimension dim = new Dimension(0, 0);
//        int maxWidth = 0;
//        System.out.println("getRowCount()" + this.getRowCount());
//        System.out.println("getColumnCount()" + this.getColumnCount());
//        System.out.println("number of Files : " + merger.getNumberOfFiles());
//        Component comp;
//        Object obj;
//        int columns = 2;
//        for (int i = 0; i < columns; i++) {
//            // get a header component
//////            obj = this.getTableHeader().getDefaultRenderer();
////            System.out.println("lost object: " + obj);
//// do not get HeaderRenderer for each column! they can get erased!!!
//            obj = new Object();
//            comp = headerRenderer.getTableCellRendererComponent(this, obj, false, false, 0, i);
////            comp = this.getTableHeader().getDefaultRenderer().getTableCellRendererComponent(this, this.getColumnModel().getColumn(i).getHeaderValue(), false, false, 0, i);
////            comp = this.getColumnModel().getColumn(i).getHeaderRenderer().getTableCellRendererComponent(this, this.getColumnModel().getColumn(i).getHeaderValue(), false, false, 0, i);
////            System.out.println(comp.getPreferredSize());
//            maxWidth = Math.max(comp.getPreferredSize().width, maxWidth);
//            if (i == 0) {
//                dim.height += comp.getPreferredSize().height;
//            }
//            int rows = merger.getNumberOfFiles();
//            for (int j = 1; j < rows; j++) {
//                // get a cell component
//                obj = (i == 0) ? merger.getFileAt(j) : merger.getHead(j);
//                comp = cellRenderer.getTableCellRendererComponent(this, obj, false, false, j, i);
////                comp = cellRenderer.getTableCellRendererComponent(this, this.getValueAt(j, i), false, false, j, i);
////                comp = this.getCellRenderer(j, i).getTableCellRendererComponent(this, this.getValueAt(j, i), false, false, j, i);
////                System.out.println(comp.getPreferredSize());
//                maxWidth = Math.max(comp.getPreferredSize().width, maxWidth);
//                if (i == 0) {
//                    dim.height += comp.getPreferredSize().height;
//                }
//            }
//            dim.width += maxWidth;
//        }
////        this.validate();
//        return dim;
//    }

//    @Override
//    public Dimension getMinimumSize() {
//        return this.getPreferredSize();
//    }
    private void convertPoint(Point pt, int columnIndex) {
        for (int i = 0; i < columnIndex; i++) {
            pt.x += this.getColumnModel().getColumn(i).getWidth();
        }
    }

    @Override
    public void mouseClicked(MouseEvent event) {
//        System.out.println("SubstitutionTable: " + "mouseClicked " + "X: " + event.getX() + " Y: " + event.getY());
        AbstractButton[] buttons1 = headerRenderer.getButtons(0);
        AbstractButton[] buttons2 = headerRenderer.getButtons(1);
        Point point;
        for (int i = 0; i < buttons1.length; i++) {
            point = buttons1[i].getLocation();
            convertPoint(point, 0);
            if (buttons1[i].contains(event.getX() - point.x, event.getY() - point.y)) {
                buttons1[i].doClick();
            }

            point = buttons2[i].getLocation();
            convertPoint(point, 1);
            if (buttons2[i].contains(event.getX() - point.x, event.getY() - point.y)) {
                buttons2[i].doClick();
            }
        }

//        AbstractButton button1 = headerRenderer.getButton(0);
//        AbstractButton button2 = headerRenderer.getButton(1);
//        System.out.println("Click coordinates: X " + event.getX() + " Y " + event.getY());
//        System.out.println("Click source: " + event.getSource());
//        Point point1 = button1.getLocation();
//        Point point2 = button2.getLocation();
//        convertPoint(point1, 0);
//        convertPoint(point2, 1);
//        System.out.println("Button1 coordinates: X " + button1.getX() + " Y " + button1.getY());
//        SwingUtilities.convertPointToScreen(point1, button1);
//        SwingUtilities.convertPointToScreen(point2, button2);
//Point point = event.getLocationOnScreen();
//        SwingUtilities.convertMouseEvent((Component) event.getSource(), event, button1.getParent());
//        System.out.println("Click source: " + event.getSource());
//        System.out.println("Click coordinates: X " + event.getX() + " Y " + event.getY());
//        System.out.println("Button1 coordinates: X " + button1.getX() + " Y " + button1.getY());
//        System.out.println("Button2 coordinates: X " + button2.getX() + " Y " + button2.getY());
//        if (button1.contains(event.getX() - point1.x, event.getY() - point1.y)) {
//            button1.doClick();
//        }
////        SwingUtilities.convertMouseEvent((Component) event.getSource(), event, button2.getParent());
//        if (button2.contains(event.getX() - point2.x, event.getY() - point2.y)) {
//            button2.doClick();
//        }
    }

    @Override
    public void mouseEntered(MouseEvent event) {
        System.out.println("mouseEntered() tableView.preferredSize() : " + this.getPreferredSize());
    }

    @Override
    public void mouseExited(MouseEvent event) {
    }

    @Override
    public void mousePressed(MouseEvent event) {
    }

    @Override
    public void mouseReleased(MouseEvent event) {
    }
}
