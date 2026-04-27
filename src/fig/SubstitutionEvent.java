/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fig;

import java.util.EventObject;

/**
 * Custom event representing changes in name substitutions.
 * @see fig.SubstitutionListener
 * @author evnek
 */
public class SubstitutionEvent extends EventObject {
    public SubstitutionEvent(Object source){
    super(source);
    }
}
