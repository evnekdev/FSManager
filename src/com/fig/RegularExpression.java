/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.fig;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 *
 * @author evnek
 */
public class RegularExpression {

    private String expression;
    private Substitution parent;

    public RegularExpression() {
        this("");
    }

    public RegularExpression(String expression) {
        this.setExpression(expression);
    }

    public void setParent(Substitution parent) {
        this.parent = parent;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = (null == expression) ? "" : expression;
        if (null != this.parent) {
            parent._fireSubstitutionChange();
        }
    }

    public boolean isValid() {
        return RegularExpression.isPattern(this.expression);
    }

    public static boolean isPattern(String text) {
        try {
            Pattern.compile(text);
            return true;
        } catch (PatternSyntaxException exc) {
            return false;
        }
    }

    public Pattern getPattern() {
        try {
            Pattern pattern = Pattern.compile(this.expression);
            return pattern;
        } catch (PatternSyntaxException exc) {
            return null;
        }
    }

    @Override
    public String toString() {
        return ("".equals(this.expression)) ? "<empty>" : this.getExpression();
    }
}
