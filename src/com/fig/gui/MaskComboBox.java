/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import java.util.Vector;
import javax.swing.ComboBoxModel;
import javax.swing.JComboBox;

/**
 *
 * @author evnek
 */
public class MaskComboBox extends JComboBox {

    public MaskComboBox() {
        super();
        prepare();
    }

    public MaskComboBox(ComboBoxModel aModel) {
        super(aModel);
        prepare();
    }

    public MaskComboBox(final Object items[]) {
        super(items);
        prepare();
    }

    public MaskComboBox(Vector<?> items) {
        super(items);
        prepare();
    }

    private void prepare() {
        this.setEditor(new CustomListCellEditor());
        this.setRenderer(new CustomListCellRenderer());
        checkEditable();
    }

    private void checkEditable() {
        this.setEditable(this.getItemCount() > 0);
    }

    @Override
    public void addItem(Object item) {
        super.addItem(item);
        this.checkEditable();
    }

    @Override
    public void insertItemAt(Object item, int index) {
        super.insertItemAt(item, index);
        this.checkEditable();
        this.setSelectedItem(item);
    }

    @Override
    public void removeItem(Object item) {
        super.removeItem(item);
        this.checkEditable();
    }

    @Override
    public void removeAllItems() {
        super.removeAllItems();
        this.checkEditable();
    }

    @Override
    public void removeItemAt(int index) {
        super.removeItemAt(index);
        this.checkEditable();
    }

}
