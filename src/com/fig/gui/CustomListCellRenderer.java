/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig.gui;

import com.fig.Substitution;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.font.TextAttribute;
import java.util.Map;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListCellRenderer;
import javax.swing.border.Border;
import javax.swing.border.EtchedBorder;

/**
 *
 * @author evnek
 */
public class CustomListCellRenderer extends JPanel implements ListCellRenderer {

    private int hgap = 10;
    private int vgap = 10;
    private JLabel labelLeft, labelRight;
    private Color backgroundEmpty = Color.GRAY;
    private Color backgroundRegexp = Color.WHITE;
    private Color backgroundOutput = Color.LIGHT_GRAY;
    private Color labelColor = Color.WHITE;
    private Color validColorRegexp = new Color(0, 153, 0);
    private Color invalidColorRegexp = Color.RED;
    private Color validColorOutput = Color.BLACK;
    private Color invalidColorOutput = Color.GRAY;
    private Font validFont = prepareValidFont();
    private Font invalidFont = prepareInvalidFont();

    public CustomListCellRenderer() {
        super();
        Border border = new EtchedBorder(EtchedBorder.LOWERED);
        this.setBorder(border);
        border.getBorderInsets(this).bottom = this.vgap;
        border.getBorderInsets(this).left = this.hgap;
        border.getBorderInsets(this).right = this.hgap;
        border.getBorderInsets(this).top = this.vgap;
        this.setLayout(new GridLayout(1, 2));
//        this.setBackground(this.);
        labelLeft = new JLabel("", JLabel.CENTER);
        labelRight = new JLabel("", JLabel.CENTER);
        labelLeft.setOpaque(true);
        labelRight.setOpaque(true);
//        labelLeft.setBackground(labelColor);
//        labelRight.setBackground(Color.CYAN);
//        labelRight.setForeground(labelColor);
        labelLeft.setAlignmentX(1.5f);
        labelRight.setAlignmentX(1.5f);
        this.add(labelLeft);
        this.add(labelRight);
    }

    @Override
    public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
//        if (!(value instanceof Substitution)) {
//            return null;
//        }
        String textRegexp, textOutput;
        Color colorRegexp, colorOutput;
        Color backRegexp, backOutput;
        if (null == value) {
//            System.out.println("Empty combo cell");
            textRegexp = "";
            textOutput = "";
            colorRegexp = this.validColorRegexp;
            colorOutput = this.validColorOutput;
            backRegexp = this.backgroundEmpty;
            backOutput = this.backgroundEmpty;

        } else {
            Substitution comp = (Substitution) value;
            textRegexp = (comp.getExpression().isValid()) ? this.generateHTMLValid(comp.getExpression().getExpression())
                    : this.generateHTMLInvalid(comp.getExpression().getExpression());
            textOutput = this.generateHTMLText(comp.getOutput());
            colorRegexp = (comp.getExpression().isValid()) ? this.validColorRegexp : this.invalidColorRegexp;
            colorOutput = (comp.getExpression().isValid()) ? this.validColorOutput : this.invalidColorOutput;
            backRegexp = this.backgroundRegexp;
            backOutput = this.backgroundOutput;
        }

        this.labelLeft.setText(textRegexp);
        this.labelRight.setText(textOutput);
        this.labelLeft.setForeground(colorRegexp);
        this.labelRight.setForeground(colorOutput);
        this.labelLeft.setBackground(backRegexp);
        this.labelRight.setBackground(backOutput);
        return this;
    }

    private static Font prepareValidFont() {
        Font font = new Font("Arial", Font.PLAIN, 14);
        return font;
    }

    private static Font prepareInvalidFont() {
        Font font = new Font("Arial", Font.PLAIN, 14);
        Map attributes = font.getAttributes();
        attributes.put(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH);
        return new Font(attributes);
    }

    private String generateHTMLInvalid(String input) {
        StringBuilder string = new StringBuilder();
        string.append("<html>");
        string.append("<strike>");
//        string.append("<center>");
//    string.append("<font color=\"#");
//    string.append(this.invalidColor.getRed());
//    string.append(this.invalidColor.getGreen());
//    string.append(this.invalidColor.getBlue());
//    string.append("\">");
        string.append(input);
//    string.append("</font>");
//        string.append("</center>");
        string.append("</strike>");
        string.append("</html>");
//        System.out.println("Invalid: " + string.toString());
        return string.toString();
    }

    private String generateHTMLValid(String input) {
        return this.generateHTMLText(input);
    }

    private String generateHTMLText(String input) {
        StringBuilder string = new StringBuilder();
        string.append("<html>");
//        string.append("<center>");
        string.append(input);
//        string.append("</center>");
        string.append("</html>");
        return string.toString();
    }
}
