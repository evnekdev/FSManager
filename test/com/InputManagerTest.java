/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com;

import cli.InputManager;

/**
 *
 * @author evnek
 */
public class InputManagerTest {
    
    public static void main(String[] args){
    InputManager manager = new InputManager();
    manager.printHelpMessage();
    manager.printEquiHelpMessage();
    manager.printPhaseHelpMessage();
    manager.printFigureHelpMessage();
    }
}
