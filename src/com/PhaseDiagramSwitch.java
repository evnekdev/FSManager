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
public class PhaseDiagramSwitch implements Switchable {

    private final Type type;
    private String parameter;

    private enum Type {
        factsage("factsage"), calcout("calcout"), calcin("calcin"), export("export"), import_("import"), removecopies("removecopies"), macro("macro"), bat("bat"), outpath("outpath"), outnames("outnames");
        private final String command;

        Type(String command) {
            this.command = command;
        }

        public String getCommand() {
            return this.command;
        }
    }

    private PhaseDiagramSwitch(Type type) {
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
            case calcout:
                return "Calculate Phas*.DAT files and save the output in separate Phas*.FIG files. This is the default calculation mode. " + "If used with " + Type.calcin.getCommand() + ", " + Type.export.getCommand() + ", " + Type.import_.getCommand() + ", all but the last of the switches will be ignored";
            case calcin:
                return "Calculate Phas*.DAT files and save the output inside of them. " + "If used with " + Type.calcout.getCommand() + ", " + Type.export.getCommand() + ", " + Type.import_.getCommand() + ", all but the last of the switches will be ignored";
            case export:
                return "Extract figures contained in Phas*.DAT files if they exist, in separate files with the same names. " + "If used with " + Type.calcout.getCommand() + ", " + Type.calcin.getCommand() + ", " + Type.import_.getCommand() + ", all but the last of the switches will be ignored";
            case import_:
                return "Import figures contained in FILE-NAME.FIG files to FILE-NAME.DAT files (if exist, must have the same names). " + "If used with " + Type.calcout.getCommand() + ", " + Type.calcin.getCommand() + ", " + Type.export.getCommand() + ", all but the last of the switches will be ignored";
            case removecopies:
                return "Use if you want to remove copies of the processed Figure files in their original location (inside Phas*.DAT or *.FIG) when using -phase:export or -phase:import. Ignored if these switches are not used. The default value is off";
            case macro:
                return "Define a file to which you want to write the macro file.";
            case bat:
                return "Define a name of *.bat file to re-run the created macro file. If no parameter is passed, the name of the file will coincide with that of the macro file. Use together with -" + Type.macro.getCommand() + " switch to avoid overwriting of the default macro file upon later use of the program";
            case outpath:
                return "Define the output path to save the calculated files; by default, the files are saved in the same directory as the input files";
            case outnames:
                return "Creates a text file with output names generated during the calculation. The names are written according to the instructions sent to a macro file, the program doesn't check if for any reason FactSage was unable to complete the calculation; works only for -" + Type.calcout.getCommand() + "and -" + Type.export.getCommand() + "switches";
            default:
                return "";
        }
    }

    @Override
    public void perform(InputManager manager) {
        switch (this.type) {
            case factsage:
                if (null != this.parameter) {
                    manager.setPhaseFactSage(new File(this.parameter));
                }
                break;
            case calcout:
//                manager.setCalculate(true);
                manager.setPhaseOption(InputManager.PhaseOption.CALCOUT);
                break;
            case calcin:
                manager.setPhaseOption(InputManager.PhaseOption.CALCIN);
                break;
            case export:
//                manager.setExport(true);
                manager.setPhaseOption(InputManager.PhaseOption.EXPORT);
                break;
            case import_:
//                manager.setImport(true);
                manager.setPhaseOption(InputManager.PhaseOption.IMPORT);
                break;
            case removecopies:
                manager.setKeepCopies(false);
                break;
            case macro:
                if (null != this.parameter) {
                    manager.setPhaseMacro(new File(this.parameter));
                }
                break;
            case bat:
                manager.setUsePhaseBatch(true);
                if (null != this.parameter) {
                    manager.setPhaseBatch(new File(this.parameter));
                }
                break;
            case outpath:
                if (null != this.parameter) {
                    manager.setPhaseOutputDir(new File(this.parameter));
                }
                break;
            case outnames:
                manager.setLogPhaseNames(true);
                if (null != this.parameter) {
                    manager.setPhaseLogFile(new File(this.parameter));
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
            case calcout:
                return false;
            case calcin:
                return false;
            case export:
                return false;
            case import_:
                return false;
            case removecopies:
                return false;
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
                value = new PhaseDiagramSwitch(v);
            }
        }
        return value;
    }

    public static Switchable[] getAllSwitches() {
        Switchable[] switches = new Switchable[Type.values().length];
        for (int i = 0; i < switches.length; i++) {
            switches[i] = new PhaseDiagramSwitch(Type.values()[i]);
        }
        return switches;
    }
}
