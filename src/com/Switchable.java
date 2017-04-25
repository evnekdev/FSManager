/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com;

/**
 *
 * @author evnek
 */
public interface Switchable {
    // get the name of the switch
    public String getName();
    // get the description of how to use the switch
    public String getHelpLine();
    // returns true if the parameter is acceptable
    public boolean setParameter(String parameter);
    // perform the action corresponding to the switch
    public void perform(InputManager manager);
    
}
