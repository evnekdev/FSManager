/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fig;

import macro.FigureFile;
import fig.RegularExpression;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * The class represents a substitution rule (matched regexp -&gt; substitute string).
 * @author evnek
 */
public class Substitution {

//    private static Object Boolean(Boolean STRIKETHROUGH_ON) {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
//    }
    private RegularExpression expression;
    private String output;
    protected final List<SubstitutionListener> _listeners = new ArrayList<SubstitutionListener>();
    protected boolean isUpdating = false;
//           private Font invalidFont = prepareInvalidFont();

//    public static void main(String[] args) {
//        Font font = new Font("Arial", Font.PLAIN, 14);
//        System.out.println(font.getAttributes().get(TextAttribute.SIZE).getClass());
//    }
    public Substitution() {
        this(null, null);
    }

    public Substitution(RegularExpression expression, String output) {
        this.setExpression(expression);
        this.setOutput(output);
    }

    public RegularExpression getExpression() {
        return expression;
    }

    /**
     * register a listener in order to broadcast events to it afterwards.
     * @param listener an object implementing the {@link fig.SubstitutionListener} interface.
     */
    public void addSubstitutionListener(SubstitutionListener listener) {
        if (!this._listeners.contains(listener)) {
            this._listeners.add(listener);
        }
    }

    /**
     * unregister a listener. If the listener has not been registered before ({@link #addSubstitutionListener(fig.SubstitutionListener) }), just ignored.
     * @param listener an object implementing the {@link fig.SubstitutionListener} interface.
     */
    public void removeSubstitutionListener(SubstitutionListener listener) {
        this._listeners.remove(listener);
    }

    /**
     * broadcast a change in the object to all registered listeners.
     * 
     */
    public void _fireSubstitutionChange() {
        if (isUpdating) {
            return;
        }
        isUpdating = true;
        SubstitutionEvent event = new SubstitutionEvent(this);
        for (SubstitutionListener listener : this._listeners) {
            listener.substitutionChanged(event);
        }
        isUpdating = false;
    }

    /**
     * @param expression a regular expression to be used in the substitution.
     */
    public void setExpression(RegularExpression expression) {
        this.expression = (null != expression) ? expression : new RegularExpression();
        this._fireSubstitutionChange();
    }

    /**
     * @return a string for which the matched regular expressions will be substituted.
     */
    public String getOutput() {
        return output;
    }

    /**
     * @param output a string for which the matched regular expressions will be substituted.
     */
    public void setOutput(String output) {
        this.output = (null != output) ? output : "";
        this._fireSubstitutionChange();
    }

    /**
     * apply the substitution rule to a string. All substrings matching the regular expression will be replaced by an output string ({@link #getOutput() }).
     * @param input the string to be processed.
     */
    public String apply(String input) {
//        String input = file.getName();
        if (null == this.expression || null == this.output || !this.expression.isValid() || "".equals(this.expression)) {
            return input;
        }
        Matcher matcher = this.expression.getPattern().matcher(input);
//        return new File(file.getParent() + File.separator + matcher.replaceAll(this.output));
        return matcher.replaceAll(this.output);
    }

//    public FigureFile apply(FigureFile input) {
//        String path = input.getParent();
//        String name = input.getName();
//        String extension = input.getExtension();
//        return new FigureFile(path + '\\' + this.apply(name) + extension);
//    }

    /**
     * @param <T> a subclass of {@link java.io.File}
     * @param input a {@link java.io.File} object whose name will be processed.
     * @return a new {@link java.io.File} object with the substituted name.
     * @see #apply(java.lang.String) 
     */
    public <T extends File> T apply(T input) {
        String path = input.getParent();
        String nameWithExtension = input.getName();
        String extension = nameWithExtension.substring(nameWithExtension.lastIndexOf('.'), nameWithExtension.length());
        String name = nameWithExtension.substring(0, nameWithExtension.lastIndexOf('.'));
        try {
            return (T) input.getClass().getConstructor(String.class).newInstance(path + '\\' + this.apply(name) + extension);
        } catch (Exception exc) {
            exc.printStackTrace(System.err);
        }
        return null;
    }
    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append(this.expression);
        string.append(" -> ");
        string.append("".equals(this.output) ? "<empty>" : this.output);
        return string.toString();
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 97 * hash + Objects.hashCode(this.expression);
        hash = 97 * hash + Objects.hashCode(this.output);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Substitution other = (Substitution) obj;
        if (!Objects.equals(this.output, other.output)) {
            return false;
        }
        if (!Objects.equals(this.expression, other.expression)) {
            return false;
        }
        return true;
    }

    /**
     * the method is used when the substitions are written to a file.
     * @param doc XML Document object representing the output to which the node will be appended.
     * @param id a custom id number included into the created node.
     * @return an XML Document node containing the parameters of the substition.
     * @see fig.FigureMerger#writeSettings(java.io.File, boolean) 
     */
    public Element getXMLElement(Document doc, int id) {
        Element elem = doc.createElement("substitution");
        elem.setAttribute("id", ("" + id));
        elem.setAttribute("regexp", this.getExpression().getExpression());
        elem.setAttribute("replacement", this.getOutput());

        return elem;
    }
}
