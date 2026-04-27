/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cli;

import macro.EquilibOutputType;
import java.io.File;

/**
 * an enumeration type of command line switches related to <i>Equilib</i> calculations.
 * @author evnek
 */
public class EquilibSwitch implements Switchable {

    private final Type type;
    private String parameter;

    private enum Type {
        factsage("factsage"), excelfile("excelfile"), xls("xls"), xml("xml"), tab("tab"), res("res"), macro("macro"), bat("bat"), outpath("outpath"), outnames("outnames");
        private final String command;

        Type(String command) {
            this.command = command;
        }

        public String getCommand() {
            return this.command;
        }
    }

    private EquilibSwitch(Type type) {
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
            case excelfile:
                return "Indicate the name of the output Excel file (if applicable). Overwrites the value contained in the settings file if -settings switch is used";
            case xls:
                return "Indicate that the resulting output must be saved in an Excel file. This is also the default output switch. If several output switches are used, only the last one will be kept.";
            case xml:
                return "Indicate that the resulting output must be saved in XML format. If several output switches are used, only the last one will be kept.";
            case tab:
                return "Indicate that the resulting output must be saved in TAB format. If several output switches are used, only the last one will be kept.";
            case res:
                return "Indicate that the resulting output must be saved in RES format. If several output switches are used, only the last one will be kept.";
            case macro:
                return "Define a file to which you want to write the macro file.";
            case bat:
                return "Define a name of *.bat file to re-run the created macro file. If no parameter is passed, the name of the file will coincide with that of the macro file. Use together with -" + Type.macro.getCommand() + " switch to avoid overwriting of the default macro file upon later use of the program";
            case outpath:
                return "Define the output path to save the calculated files; by default, the files are saved in the same directory as the input files (except for the case when -" + Type.excelfile.getCommand() + " switch is defined). For Excel output, if the Excel file path is absolute (defined by -" + Type.excelfile.getCommand() + " or in a settings file), it will be used instead. Otherwise, the output location is changed";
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
                    manager.setEquiFactSage(new File(this.parameter));
                }
                break;
            case excelfile:
                if (null != this.parameter) {
                    manager.setExcelFile(new File(this.parameter));
                }
                break;
            case xls:
                manager.setEquilibOutputType(EquilibOutputType.XLS);
                break;
            case xml:
                manager.setEquilibOutputType(EquilibOutputType.XML);
                break;
            case tab:
                manager.setEquilibOutputType(EquilibOutputType.TAB);
                break;
            case res:
                manager.setEquilibOutputType(EquilibOutputType.RES);
                break;
            case macro:
                if (null != this.parameter) {
                    manager.setEquiMacro(new File(this.parameter));
                }
                break;
            case bat:
                manager.setUseEquiBatch(true);
                if (null != this.parameter) {
                    manager.setEquiBatch(new File(this.parameter));
                }
                break;
            case outpath:
                if (null != this.parameter){
                manager.setEquiOutputDir(new File(this.parameter));
                }
                break;
            case outnames:
                manager.setLogEquiNames(true);
                if (null != this.parameter){
                manager.setEquiLogFile(new File(this.parameter));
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
            case excelfile:
                break;
            case xls:
                return false;
            case xml:
                return false;
            case tab:
                return false;
            case res:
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

    /**
     * 
     * @param command a string representation of the switch
     * @return a switch object
     */
    public static Switchable getInstance(String command) {
        Switchable value = null;
        Type[] values = Type.values();
        for (Type v : values) {
            if (v.getCommand().equals(command)) {
                value = new EquilibSwitch(v);
            }
        }
        return value;
    }

    /**
     * @return an array containing all switches defined in the enumeration.
     */
    public static Switchable[] getAllSwitches() {
        Switchable[] switches = new Switchable[Type.values().length];
        for (int i = 0; i < switches.length; i++) {
            switches[i] = new EquilibSwitch(Type.values()[i]);
        }
        return switches;
    }
}
