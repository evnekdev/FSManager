/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cli;

/**
 * An interface for an abstract command line switch.
 * @author evnek
 */
public interface Switchable {
    /**
     * @return the name of the switch
     */
    public String getName();
    /**
     * @return the description of how to use the switch
     */
    public String getHelpLine();
    /**
     * @return true if the parameter is acceptable
     */
    public boolean setParameter(String parameter);
    /**
     * performs the action corresponding to the switch
     * @param manager a manager object whose state will be modified upon the action of the switch
     */
    public void perform(InputManager manager);
    
}
