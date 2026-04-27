/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fig;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * An envelope class for Java regular expressions.
 * @see java.util.regex.Pattern
 * @see java.util.regex.Matcher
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

    /**
     * @param parent a {@link fig.Substitution} object to which the {@link fig.RegularExpression} object belongs.
     */
    public void setParent(Substitution parent) {
        if (parent == null)
            return;
        this.parent = parent;
    }

    /**
     * @return the {@link fig.Substitution} parent.
     */
    public Substitution getParent(){
    return this.parent;
    }
    
    /**
     * @return the regexp string.
     */
    public String getExpression() {
        return expression;
    }

    /**
     * @param expression a new regexp string.
     */
    public void setExpression(String expression) {
        this.expression = (null == expression) ? "" : expression;
        if (null != this.parent) {
            parent._fireSubstitutionChange();
        }
    }

    /**
     * @return true if the regexp string conforms to regexp rules.
     */
    public boolean isValid() {
        return RegularExpression.isPattern(this.expression);
    }

    /**
     * @param text a possible regexp string.
     * @return true if the regexp string conforms to regexp rules.
     */
    public static boolean isPattern(String text) {
        try {
            Pattern.compile(text);
            return true;
        } catch (PatternSyntaxException exc) {
            return false;
        }
    }

    /**
     * @return a compiled {@link java.util.regex.Pattern} object.
     */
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
