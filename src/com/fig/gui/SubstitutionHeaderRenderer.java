/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import com.fig.FigureMerger;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author evnek
 */
public class SubstitutionHeaderRenderer implements TableCellRenderer, ActionListener {
    
    private final JPanel panelDefault, panel1, panel2;
    private final JLabel labelDefault, label1, label2;
    private final SortButton button1, button2;
    private final JCheckBox check1, check2;
    private final String checkLabel = "Show full names";    
    private final FigureMerger merger;
    private final SubstitutionCellRenderer cellRenderer;

    public SubstitutionHeaderRenderer(FigureMerger merger, SubstitutionCellRenderer renderer) {
        this.merger = merger;
        this.cellRenderer = renderer;
        panel1 = new JPanel();
        panel2 = new JPanel();
        panelDefault = new JPanel();
        label1 = new JLabel();
        label2 = new JLabel();
        labelDefault = new JLabel();
        button1 = new SortButton();
        button2 = new SortButton();
        check1 = new JCheckBox();
        check2 = new JCheckBox();        
        check1.setText(checkLabel);
        check2.setText(checkLabel);
        check1.setSelected(false);
        check2.setSelected(false);
        button1.addActionListener(this);
        button2.addActionListener(this);
        check1.addActionListener(this);
        check2.addActionListener(this);
        
        ButtonGroup group = new ButtonGroup();
        group.add(button1);
        group.add(button2);
        button1.setSelected(true);
        this.refreshState();
        
        Border border = new EmptyBorder(1, 10, 1, 10);
        panel1.setBorder(border);
        panel1.setLayout(new BorderLayout());
        panel2.setLayout(new BorderLayout());
        panel2.setBorder(border);
        panelDefault.setLayout(new BorderLayout());
        
        panel1.add(label1, BorderLayout.WEST);
        panel1.add(check1);
        panel1.add(button1, BorderLayout.EAST);
        panel2.add(label2, BorderLayout.WEST);
        panel2.add(check2);
        panel2.add(button2, BorderLayout.EAST);
        panelDefault.add(labelDefault);
    }
    
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
//        System.out.println("getTableCellRendererComponent()");
        switch (column) {
            case 0:
                label1.setText(value.toString());
                return panel1;
            case 1:
                label2.setText(value.toString());
                return panel2;
            default:
                return null;
//                System.out.println("getTableCellRendererComponent()" + "default");
//                labelDefault.setText(value.toString());
//                return panelDefault;
        }
        
    }
    
    
    public AbstractButton[] getButtons(int index) {
        AbstractButton[] array = new AbstractButton[2];
        switch (index) {
            case 0:
                array[0] = button1;
                array[1] = check1;
                return array;
            case 1:
                array[0] = button2;
                array[1] = check2;
                return array;
            default:
                return null;
        }
    }
//    public AbstractButton getButton(int index) {
//        switch (index) {
//            case 0:
//                return button1;
//            case 1:
//                return button2;
//            default:
//                return null;
//        }
//    }

    private void refreshState() {
        if (button1.isSelected()) {
            merger.setCurrentComparator(FigureMerger.SORT_NAMES);
            merger.setInverseForCurrentComparator(button1.getState() == SortButton.State.UP);
        }
        if (button2.isSelected()) {
            merger.setCurrentComparator(FigureMerger.SORT_GROUPS);
            merger.setInverseForCurrentComparator(button2.getState() == SortButton.State.UP);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == button1 || event.getSource() == button2) {
            this.refreshState();
        }
        if (event.getSource() == check1 && null != this.cellRenderer) {
            this.cellRenderer.setLeftShowPolicy((check1.isSelected()) ? SubstitutionCellRenderer.ABSOLUTE_PATH_LEFT : SubstitutionCellRenderer.NAME_ONLY_LEFT);
        }
        
        if (event.getSource() == check2 && null != this.cellRenderer) {
            this.cellRenderer.setRightShowPolicy((check2.isSelected()) ? SubstitutionCellRenderer.ABSOLUTE_PATH_RIGHT : SubstitutionCellRenderer.NAME_ONLY_RIGHT);
        }
//        if (event.getSource() == button1) {
//            merger.setCurrentComparator(FigureMerger.SORT_NAMES);
//            merger.setInverseForCurrentComparator(button1.getState() == SortButton.State.UP);
//        }
//        if (event.getSource() == button2) {
//            merger.setCurrentComparator(FigureMerger.SORT_GROUPS);
//            merger.setInverseForCurrentComparator(button2.getState() == SortButton.State.UP);
//
//        }
    }
}
