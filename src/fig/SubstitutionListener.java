/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fig;

/**
 * A custom listener for substitution events.
 * @see fig.SubstitutionEvent
 * @author evnek
 */
public interface SubstitutionListener {
    
    public void substitutionChanged(SubstitutionEvent event);
    
}
