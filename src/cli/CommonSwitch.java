/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cli;

import java.io.File;

/**
 * an enumeration type of regular command line switches for options which are valid for all calculation types (<i>Equilib</i>, <i>Phase Diagram</i> and <i>Figure</i> merging).
 * @author evnek
 */
public class CommonSwitch implements Switchable {

    private final Type type;
    private String parameter;

    private enum Type {
        help("help"), nogui("nogui"), list("list"), filepath("filepath"), settings("settings"), about("about");
        private final String command;

        Type(String command) {
            this.command = command;
        }

        public String getCommand() {
            return this.command;
        }
    }

    private CommonSwitch(Type type) {
        this.type = type;
    }

    @Override
    public String getName() {
        return this.type.getCommand();
    }

    @Override
    public String getHelpLine() {
        switch (this.type) {
            case help:
                return "Prints out the help message";
            case nogui:
                return "Use to perform calculations without a graphical interface";
            case list:
                return "Indicate the file containing a list of file names to calculate";
            case filepath:
                return "Use to indicate the search path for the files to calculate. If several directories are to be used, they can be separated by semicolons";
            case settings:
                return "Indicate the settings file for FactSage Manager with FactSage directories and the output name for export to Excel (if applicable)";
            case about:
                return "About this program";
            default:
                return "";
        }
    }

    @Override
    public boolean setParameter(String parameter) {
        switch (this.type) {
            case help:
                if (!"equi".equals(parameter) && !"phase".equals(parameter) && !"figure".equals(parameter)) {
                    return false;
                } else {
                    break;
                }
            case nogui:
                return false;
            case list:
                break;
            case filepath:
                break;
            case settings:
                break;
            case about:
                return false;
            default:
                return false;
        }
        this.parameter = parameter;
        return true;
    }

    @Override
    public void perform(InputManager manager) {
        switch (this.type) {
            case help:
                if (null != this.parameter) {

                    switch (this.parameter) {
                        case "equi":
                            manager.printEquiHelpMessage();
                            break;
                        case "phase":
                            manager.printPhaseHelpMessage();
                            break;
                        case "figure":
                            manager.printFigureHelpMessage();
                            break;
                        default:
                    }

                } else {
                    manager.printHelpMessage();
                }
                break;
            case nogui:
                manager.setNogui(true);
                break;
            case list:
//                    manager.setListOfFiles(new File(this.parameter));

                manager.importFromFile(this.parameter);

                break;
            case filepath:
//                    manager.setFilePath(new File(this.parameter));
                manager.addSearchDirs(this.parameter);
                break;
            case settings:
                if (null != this.parameter) {
                    manager.setSettingsFile(new File(this.parameter));
                }
                break;
            case about:
                manager.printAboutMessage();
                break;
            default:
        }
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
                value = new CommonSwitch(v);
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
            switches[i] = new CommonSwitch(Type.values()[i]);
        }
        return switches;
    }

}
