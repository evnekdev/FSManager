/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com;

import java.io.File;

/**
 *
 * @author evnek
 */
public class FigureSwitch implements Switchable {

    private final Type type;
    private String parameter;

    private enum Type {
        factsage("factsage"), rulefile("rulefile"), choosedir("choosedir"), macro("macro"), bat("bat"), outpath("outpath"), outnames("outnames");
        private final String command;

        Type(String command) {
            this.command = command;
        }

        public String getCommand() {
            return this.command;
        }
    }

    private FigureSwitch(Type type) {
        this.type = type;
    }

    @Override
    public String getName() {
        return this.type.getCommand();
    }

    @Override
    public String getHelpLine() {
        switch (this.type) {
            case factsage:
                return "Indicate the directory in which FactSage is installed. If used together with -settings switch, the FactSage path is going to be overwritten in the corresponding settings file";
            case rulefile:
                return "Indicate the file containing substitution rules which define how the Figure files are going to be merged together. These files can be saved via GUI";
            case choosedir:
                return "Indicate the starting directory of the file chooser dialog";
            case macro:
                return "Define a file to which you want to write the macro file.";
            case bat:
                return "Define a name of *.bat file to re-run the created macro file. If no parameter is passed, the name of the file will coincide with that of the macro file. Use together with -" + Type.macro.getCommand() + " switch to avoid overwriting of the default macro file upon later use of the program";
            case outpath:
                return "Define the output path to save the calculated files; by default, the files are saved in the same directory as the input files";
            case outnames:
                return "Creates a text file with output names generated during the calculation. The names are written according to the instructions sent to a macro file, the program doesn't check if for any reason FactSage was unable to complete the calculation";
            default:
                return "";
        }
    }

    @Override
    public void perform(InputManager manager) {
        switch (this.type) {
            case factsage:
                if (null != this.parameter) {
                    manager.setFigureFactSage(new File(this.parameter));
                }
                break;
            case rulefile:
                if (null != this.parameter) {
                    manager.addSubstitutionFile(new File(this.parameter));
//                    manager.setRuleFile(new File(this.parameter));
                }
                break;
            case choosedir:
                if (null != this.parameter){
                manager.setChooseDir(new File(this.parameter));
                }
                break;
            case macro:
                if (null != this.parameter) {
                    manager.setFigureMacro(new File(this.parameter));
                }
                break;
            case bat:
                manager.setUseFigureBatch(true);
                if (null != this.parameter) {
                    manager.setFigureBatch(new File(this.parameter));
                }
                break;
            case outpath:
                if (null != this.parameter) {
                    manager.setFigureOutputDir(new File(this.parameter));
                }
                break;
            case outnames:
                manager.setLogFigureNames(true);
                if (null != this.parameter) {
                    manager.setFigureLogFile(new File(this.parameter));
                }
                break;
            default:
        }
    }

    @Override
    public boolean setParameter(String parameter) {
        switch (this.type) {
            case factsage:
                break;
            case rulefile:
                break;
            case choosedir:
                break;
            case macro:
                break;
            case bat:
                break;
            case outpath:
                break;
            case outnames:
                break;
            default:
                return false;
        }
        this.parameter = parameter;
        return true;
    }

    public static Switchable getInstance(String command) {
        Switchable value = null;
        Type[] values = Type.values();
        for (Type v : values) {
            if (v.getCommand().equals(command)) {
                value = new FigureSwitch(v);
            }
        }
        return value;
    }

    public static Switchable[] getAllSwitches() {
        Switchable[] switches = new Switchable[Type.values().length];
        for (int i = 0; i < switches.length; i++) {
            switches[i] = new FigureSwitch(Type.values()[i]);
        }
        return switches;
    }
}
