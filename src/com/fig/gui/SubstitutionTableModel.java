/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import com.fig.FigureMerger;
//import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableModel;
//import javax.swing.table.TableModel;

/**
 *
 * @author evnek
 */
public class SubstitutionTableModel extends AbstractTableModel {

    private final FigureMerger merger;
    private final String columnNameFirst = "Original *.FIG files";
    private final String columnNameSecond = "Will be merged into";

    public SubstitutionTableModel(FigureMerger merger) {
        super();
        this.merger = merger;
    }

//    @Override
//    public void addTableModelListener(TableModelListener event) {
//    }

//    @Override
//    public void removeTableModelListener(TableModelListener event) {
//    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return String.class;
    }

    @Override
    public void setValueAt(Object value, int row, int column) {
    }

    @Override
    public Object getValueAt(int row, int column) {
        switch (column) {
            case 0:
                return this.merger.getFileAt(row);
            case 1:
                return this.merger.getHead(row).getOutputFile();
            default:
                return null;
        }
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    @Override
    public String getColumnName(int columnindex) {
        switch (columnindex) {
            case 0:
                return this.columnNameFirst;
            case 1:
                return this.columnNameSecond;
            default:
                return null;
        }
    }

    @Override
    public int getRowCount() {

        return this.merger.getNumberOfFiles();

    }

    @Override
    public int getColumnCount() {
        return 2;
    }
}
