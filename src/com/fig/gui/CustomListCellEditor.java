/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import com.fig.Substitution;
import com.fig.gui.JTextFieldWithCheck;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JPanel;
import javax.swing.ComboBoxEditor;

import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.EtchedBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author evnek
 */
public class CustomListCellEditor extends JPanel implements ComboBoxEditor, ActionListener, DocumentListener {
    
    private Color backgroundColor = Color.LIGHT_GRAY;
    private Color fieldColor = Color.WHITE;
    private Color validColorRegexp = Color.BLACK;
    private Color invalidColorRegexp = Color.RED;
    private Color validColorOutput = Color.BLACK;
    private Color invalidColorOutput = Color.BLACK;
    
    private boolean firingActionEvent = false;
    private boolean freezeFiring = false; // use to temporarily turn off firing of action events when the text fields are updating
    
    private Substitution current;
    private JTextField fieldExpression, fieldOutput;
    
    public CustomListCellEditor() {
        super();
        Border border = new EtchedBorder(EtchedBorder.RAISED);
        this.setBorder(border);
        this.setLayout(new GridLayout(1, 2));
        fieldExpression = new JTextFieldWithCheck();
        fieldOutput = new JTextField();
        ((JTextFieldWithCheck) fieldExpression).addDependant(fieldOutput);
        this.add(fieldExpression);
        this.add(fieldOutput);
        fieldExpression.addActionListener(this);
        fieldOutput.addActionListener(this);
        fieldExpression.getDocument().addDocumentListener(this);
        fieldOutput.getDocument().addDocumentListener(this);
    }
    
    @Override
    public void removeActionListener(ActionListener listener) {
//        System.out.println("removeActionListener");
//        this.fieldExpression.removeActionListener(listener);
//        this.fieldOutput.removeActionListener(listener);
        this.listenerList.remove(ActionListener.class, listener);
    }
    
    @Override
    public void addActionListener(ActionListener listener) {
//        System.out.println("addActionListener");
//        this.fieldExpression.addActionListener(listener);
//        this.fieldOutput.addActionListener(listener);
        this.listenerList.add(ActionListener.class, listener);
    }
    
    @Override
    public void selectAll() {
//        System.out.println("selectAll");
//        super.selectAll();
    }
    
    @Override
    public Object getItem() {
//        System.out.println("getItem");
        current.getExpression().setExpression(this.fieldExpression.getText());
        current.setOutput(this.fieldOutput.getText());
        return current;
    }
    
    @Override
    public Component getEditorComponent() {
//        System.out.println("getEditorComponent");
        return this;
    }
    
    @Override
    public void setItem(Object item) {
        
        Substitution comp;
        if (null != item) {
            comp = (Substitution) item;
        } else {
//            System.out.println("empty Substitution");
//            comp = new Substitution();
return;
        }
        this.current = comp;
//        System.out.println("setItem; current is : " + comp);
        this.freezeFiring = true;
        this.fieldOutput.setText(comp.getOutput());
//        System.out.println("I am here");
        this.fieldExpression.setText(comp.getExpression().getExpression());
        this.freezeFiring = false;
    }
    
    protected void fireActionEvent() {
        if (this.freezeFiring){
        return;
        }
        if (!firingActionEvent) {
            firingActionEvent = true;
            Object[] listeners = this.listenerList.getListenerList();
            ActionEvent event = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "action_performed");
            for (int i = listeners.length - 2; i >= 0; i -= 2) {
                if (listeners[i] == ActionListener.class) {
                    ((ActionListener) listeners[i + 1]).actionPerformed(event);
                }
                
            }
        }
        firingActionEvent = false;
    }
    
    @Override
    public void actionPerformed(ActionEvent event) {
        fireActionEvent();
    }
    
    @Override
    public void changedUpdate(DocumentEvent event) {
        fireActionEvent();
    }
    
    @Override
    public void insertUpdate(DocumentEvent event) {
        fireActionEvent();
    }
    
    @Override
    public void removeUpdate(DocumentEvent event) {
        fireActionEvent();
    }
}
