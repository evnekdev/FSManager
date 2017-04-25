/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import com.fig.RegularExpression;
import com.fig.RegularExpression;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.Document;
import javax.swing.text.JTextComponent;

/**
 *
 * @author evnek
 */
public class JTextFieldWithCheck extends JTextField implements ActionListener, FocusListener, DocumentListener {

    private Color invalidColorThis = Color.RED;
    private Color validColorThis = Color.BLACK;
    private Color invalidColorDependent = Color.GRAY;
    private Color validColorDependent = Color.BLACK;
    private final List<JTextComponent> dependants = new ArrayList<JTextComponent>();

    public JTextFieldWithCheck() {
        super();
        prepare();
    }

    public JTextFieldWithCheck(Document doc, String text, int columns) {
        super(doc, text, columns);
        prepare();
    }

    public JTextFieldWithCheck(String text) {
        super(text);
        prepare();
    }

    JTextFieldWithCheck(String text, int columns) {
        super(text, columns);
        prepare();
    }

    public Color getInvalidColorThis() {
        return invalidColorThis;
    }

    public void setInvalidColorThis(Color invalidColor) {
        if (null != invalidColor) {
            this.invalidColorThis = invalidColor;
        }
    }

    public Color getValidColorThis() {
        return validColorThis;
    }

    public void setValidColorThis(Color validColor) {
        if (null != validColor) {
            this.validColorThis = validColor;
        }
    }

    public Color getInvalidColorDependent() {
        return invalidColorDependent;
    }

    public void setInvalidColorDependent(Color invalidColor) {
        if (null != invalidColor) {
            this.invalidColorDependent = invalidColor;
        }
    }

    public Color getValidColorDependent() {
        return validColorDependent;
    }

    public void setValidColorDependent(Color validColor) {
        if (null != validColor) {
            this.validColorDependent = validColor;
        }
    }

    public void addDependant(JTextComponent comp) {
        if (null == comp) {
            return;
        }
        Color color = (RegularExpression.isPattern(this.getText())) ? this.validColorDependent : this.invalidColorDependent;
        comp.setForeground(color);
        this.dependants.add(comp);
    }

    public void removeDependant(JTextComponent comp) {
        this.dependants.remove(comp);
    }

    @Override
    public void setText(String text) {
        if (null == text) {
            return;
        }
        super.setText(text);
        this.update();
    }

    private void prepare() {
        this.addActionListener(this);
        this.addFocusListener(this);
        this.getDocument().addDocumentListener(this);
    }

    private void update() {
        boolean isValid = RegularExpression.isPattern(this.getText());
        Color colorThis, colorDependent;
        if (isValid) {
            colorThis = this.validColorThis;
            colorDependent = this.validColorDependent;
        } else {
            colorThis = this.invalidColorThis;
            colorDependent = this.invalidColorDependent;
        }
        this.setForeground(colorThis);
        Iterator<JTextComponent> iterator = this.dependants.iterator();
        while (iterator.hasNext()) {
            iterator.next().setForeground(colorDependent);
        }
    }

    @Override
    public void actionPerformed(ActionEvent event) {
//        System.out.println("ActionPerformed");
        update();
    }

    @Override
    public void focusLost(FocusEvent event) {
        update();
    }

    @Override
    public void focusGained(FocusEvent event) {
        update();
    }

    @Override
    public void changedUpdate(DocumentEvent event) {
        update();
    }

    @Override
    public void removeUpdate(DocumentEvent event) {
        update();
    }

    @Override
    public void insertUpdate(DocumentEvent event) {
        update();
    }

}
