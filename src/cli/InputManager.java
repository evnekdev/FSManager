/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cli;

import macro.FactSageManagerWithSettings;
import macro.FactSageManagerWithGUI;
import macro.Calculable;
import macro.EquilibFile;
import macro.EquilibOutputType;
import macro.FigureFile;
import macro.PhaseDiagramFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

/**
 * the class coordinates all the settings available in the program.
 * @author evnek
 */
public class InputManager {

    // this class helps to coordinate the actions according to the command arguments passed to the programs
    private boolean nogui = false;
    private File settingsFile = null;
    private final String searchSeparator = ";";
    private File equiFactSage = null;
    private File excelFile = null;
    private EquilibOutputType equilibOutputType;
    
    private File phaseFactSage = null;
    private PhaseOption phaseOption;
    private boolean keepCopies = true;
    private boolean useEquiBatch = false;
    private boolean usePhaseBatch = false;
    private boolean useFigureBatch = false;
    private boolean logEquiNames = false;
    private boolean logPhaseNames = false;
    private boolean logFigureNames = false;
    
    private File equiMacro = null;
    private File phaseMacro = null;
    private File figureMacro = null;
    private File equiBatch = null;
    private File phaseBatch = null;
    private File figureBatch = null;
    private File equiOutputDir = null;
    private File phaseOutputDir = null;
    private File figureOutputDir = null;
    private File equiLogFile = null;
    private File phaseLogFile = null;
    private File figureLogFile = null;    
    
    private File figureFactSage = null;
    private File chooseDir = null;
//    private File ruleFile = null;
    
    private final List<Switchable> switches;
    private final List<Calculable> fileList;
    private final List<String> fileNames;
    private final List<File> searchDirs;
    private final List<File> subsFiles;
    private FactSageManagerWithSettings manager;
    
    public InputManager() {
        phaseOption = PhaseOption.CALCOUT;
        switches = new ArrayList<Switchable>();
        fileList = new ArrayList<Calculable>();
        fileNames = new ArrayList<String>();
        searchDirs = new ArrayList<File>();
        subsFiles = new ArrayList<File>();
    }
    
    /**
     * enumeration of possible options for <i>Phase Diagram</i> calculations.
     * 
     */
    public enum PhaseOption {
        /**
         * The calculated .FIG files will be saved separately from the original Phas*.DAT files.
         */
        CALCOUT,
        /**
         * The calculated .FIG files will be saved inside the original Phas*.DAT files.
         */
        CALCIN,
        /**
         * Export .FIG files nested inside Phas*.DAT files.
         * @see #isKeepCopies()
         * @see #setKeepCopies(boolean) 
         */
        EXPORT,
        /**
         * Import separate *.FIG files into the corresponding Phas*.DAT files.
         */
        IMPORT;
    }
    
    /**
     * @return true if the program is run without a Graphical User Interface.
     */
    public boolean isNogui() {
        return nogui;
    }
    
    /**
     * @param nogui true if the program needs to be run without a Graphical User Interface.
     */
    public void setNogui(boolean nogui) {
        this.nogui = nogui;
    }
    
    /**
     * 
     * @return true if copies of .FIG files will be kept inside the corresponding Phas*.DAT files on export
     * or as separate files on import.
     * @see PhaseOption#IMPORT
     * @see PhaseOption#EXPORT
     */
    public boolean isKeepCopies() {
        return keepCopies;
    }
    
    /**
     * @param keepCopies true if copies of *.FIG files will be kept inside the corresponding Phas*.DAT files on export
     * or as separate files on import.
     * @see PhaseOption#IMPORT
     * @see PhaseOption#EXPORT
     */
    public void setKeepCopies(boolean keepCopies) {
        this.keepCopies = keepCopies;
    }

//    public File getListOfFiles() {
//        return listOfFiles;
//    }
//
//    public void setListOfFiles(File listOfFiles) {
//        this.listOfFiles = listOfFiles;
//    }
//    public File getFilePath() {
//        return filePath;
//    }
//
//    public void setFilePath(File filePath) {
//        this.filePath = filePath;
//    }
    
    /**
     * @return an XML file containing <i>FactSage</i> configurations for different types of calculations as well as the name of the Excel output file.
     */
    public File getSettingsFile() {
        return settingsFile;
    }
    /**
     * @param settingsFile an XML file containing <i>FactSage</i> configurations for different types of calculations as well as the name of the Excel output file.
     */
    public void setSettingsFile(File settingsFile) {
        this.settingsFile = settingsFile;
    }
    
    /**
     * @return <i>FactSage</i> directory for <i>Equilib</i> calculations.
     */
    public File getEquiFactSage() {
        return equiFactSage;
    }
    
    /**
     * @param equiFactSage <i>FactSage</i> directory for <i>Equilib</i> calculations.
     */
    public void setEquiFactSage(File equiFactSage) {
        this.equiFactSage = equiFactSage;
    }
    
    /**
     * @param type type of output files for <i>Equilib</i> calculations.
     * @see macro.EquilibOutputType
     */
    public void setEquilibOutputType(EquilibOutputType type) {
        this.equilibOutputType = type;
    }
    /**
     * @return type of output files for <i>Equilib</i> calculations. 
     * @see macro.EquilibOutputType
     */
    public EquilibOutputType getEquilibOutputType() {
        return this.equilibOutputType;
    }
    
    /**
     * @return <i>FactSage</i> directory for <i>Phase Diagram</i> calculations.
     */
    public File getPhaseFactSage() {
        return phaseFactSage;
    }
    
    /**
     * @param phaseFactSage <i>FactSage</i> directory for <i>Phase Diagram</i> calculations.
     */
    public void setPhaseFactSage(File phaseFactSage) {
        this.phaseFactSage = phaseFactSage;
    }
    
    /**
     * @return <i>FactSage</i> directory for <i>Figure</i> merging operations.
     */
    public File getFigureFactSage() {
        return figureFactSage;
    }
    
    /**
     * @param figureFactSage <i>FactSage</i> directory for <i>Figure</i> merging operations.
     */
    public void setFigureFactSage(File figureFactSage) {
        this.figureFactSage = figureFactSage;
    }
    
    /**
     * @return the name of the Excel file for Excel output (if this output type was chosen).
     */
    public File getExcelFile() {
        return excelFile;
    }
    
    /**
     * @param excelFile the name of the Excel file for Excel output (if this output type was chosen).
     */
    public void setExcelFile(File excelFile) {
        this.excelFile = excelFile;
    }

//    public boolean isCalculate() {
//        return calculate;
//    }
//
//    public void setCalculate(boolean calculate) {
//        this.calculate = calculate;
//    }
//    public boolean isImport() {
//        return import_;
//    }
//
//    public void setImport(boolean import_) {
//        this.import_ = import_;
//    }
//
//    public boolean isExport() {
//        return export;
//    }
//
//    public void setExport(boolean export) {
//        this.export = export;
//    }
    
    /**
     * @param option an option for <i>Phase Diagram</i> calculations.
     * @see PhaseOption
     */
    public void setPhaseOption(PhaseOption option) {
        this.phaseOption = option;
    }
    
    /**
     * @return an option for <i>Phase Diagram</i> calculations.
     * @see PhaseOption
     */
    public PhaseOption getPhaseOption() {
        return this.phaseOption;
    }
    
    /**
     * @return true if the commands invoking the <i>Equilib</i> calculations should be written in a Windows Batch file (for further recalculations).
     */
    public boolean isUseEquiBatch() {
        return useEquiBatch;
    }
    
    /**
     * @param useEquiBatch true if the commands invoking the <i>Equilib</i> calculations should be written in a Windows Batch file (for further recalculations).
     */
    public void setUseEquiBatch(boolean useEquiBatch) {
        this.useEquiBatch = useEquiBatch;
    }
    /**
     * @return true if the commands invoking the <i>Phase Diagram</i> calculations should be written in a Windows Batch file (for further recalculations).
     */
    public boolean isUsePhaseBatch() {
        return usePhaseBatch;
    }
    /**
     * @param usePhaseBatch true if the commands invoking the <i>Phase Diagram</i> calculations should be written in a Windows Batch file (for further recalculations).
     */
    public void setUsePhaseBatch(boolean usePhaseBatch) {
        this.usePhaseBatch = usePhaseBatch;
    }
    
    /**
     * @return true if the commands invoking the <i>Figure</i> merging should be written in a Windows Batch file (for further recalculations).
     */
    public boolean isUseFigureBatch() {
        return useFigureBatch;
    }
    
    /**
     * @param useFigureBatch true if the commands invoking the <i>Figure</i> merging should be written in a Windows Batch file (for further recalculations).
     */
    public void setUseFigureBatch(boolean useFigureBatch) {
        this.useFigureBatch = useFigureBatch;
    }
    
    /**
     * @return the *.MAC file for <i>Equilib</i> calculations.
     */
    public File getEquiMacro() {
        return equiMacro;
    }
    /**
     * @param equiMacro the *.MAC file for <i>Equilib</i> calculations.
     */
    public void setEquiMacro(File equiMacro) {
        this.equiMacro = equiMacro;
    }
    
    /**
     * @return the *.MAC file for <i>Phase Diagram</i> calculations.
     */
    public File getPhaseMacro() {
        return phaseMacro;
    }
    
    /**
     * @param phaseMacro the *.MAC file for <i>Phase Diagram</i> calculations.
     */
    public void setPhaseMacro(File phaseMacro) {
        this.phaseMacro = phaseMacro;
    }
    
    /**
     * @return the *.MAC file for <i>Figure</i> merging.
     */
    public File getFigureMacro() {
        return figureMacro;
    }
    /**
     * @param figureMacro the *.MAC file for <i>Figure</i> merging.
     */
    public void setFigureMacro(File figureMacro) {
        this.figureMacro = figureMacro;
    }
    
    /**
     * @return Windows batch files with the commands invoking the <i>Equilib</i> module.
     */
    public File getEquiBatch() {
        return equiBatch;
    }
    /**
     * @param equiBatch Windows batch files with the commands invoking the <i>Equilib</i> module.
     */
    public void setEquiBatch(File equiBatch) {
        this.equiBatch = equiBatch;
    }
    /**
     * @return Windows batch files with the commands invoking the <i>Phase Diagram</i> module.
     */
    public File getPhaseBatch() {
        return phaseBatch;
    }
    
    /**
     * @param phaseBatch Windows batch files with the commands invoking the <i>Phase Diagram</i> module.
     */
    public void setPhaseBatch(File phaseBatch) {
        this.phaseBatch = phaseBatch;
    }
    
    /**
     * @return Windows batch files with the commands invoking the <i>Figure</i> module.
     */
    public File getFigureBatch() {
        return figureBatch;
    }
    
    /**
     * @param figureBatch Windows batch files with the commands invoking the <i>Figure</i> module.
     */
    public void setFigureBatch(File figureBatch) {
        this.figureBatch = figureBatch;
    }

//    public File getRuleFile() {
//        return ruleFile;
//    }
//    
//    public void setRuleFile(File ruleFile) {
//        this.ruleFile = ruleFile;
//    }
    
    /**
     * @return true if the Equi*.DAT files will be logged.
     */
    public boolean isLogEquiNames() {
        return logEquiNames;
    }
    
    /**
     * @param logEquiNames true if the Equi*.DAT files will be logged.
     */
    public void setLogEquiNames(boolean logEquiNames) {
        this.logEquiNames = logEquiNames;
    }
    
    /**
     * @return true if the Phas*.DAT files will be logged.
     */
    public boolean isLogPhaseNames() {
        return logPhaseNames;
    }
    
    /**
     * @param logPhaseNames true if the Phas*.DAT files will be logged.
     */
    public void setLogPhaseNames(boolean logPhaseNames) {
        this.logPhaseNames = logPhaseNames;
    }
    
    /**
     * @return true if the *.FIG files will be logged.
     */
    public boolean isLogFigureNames() {
        return logFigureNames;
    }
    
    /**
     * @param logFigureNames true if the *.FIG files will be logged.
     */
    public void setLogFigureNames(boolean logFigureNames) {
        this.logFigureNames = logFigureNames;
    }
    
    /**
     * @return the output directory for <i>Equilib</i> files in case the input files are not given with their absolute paths
     * //TODO change the behaviour???
     */
    public File getEquiOutputDir() {
        return equiOutputDir;
    }
    
    /**
     * @param equiOutputDir the output directory for <i>Equilib</i> files
     * //TODO change the behaviour???
     */
    public void setEquiOutputDir(File equiOutputDir) {
        this.equiOutputDir = equiOutputDir;
    }
    
    public File getPhaseOutputDir() {
        return phaseOutputDir;
    }
    
    public void setPhaseOutputDir(File phaseOutputDir) {
        this.phaseOutputDir = phaseOutputDir;
    }
    
    public File getFigureOutputDir() {
        return figureOutputDir;
    }
    
    public void setFigureOutputDir(File figureOutputDir) {
        this.figureOutputDir = figureOutputDir;
    }
    
    /**
     * @return a file to which all <i>Equilib</i> files are logged.
     */
    public File getEquiLogFile() {
        return equiLogFile;
    }
    
    /**
     * @param equiLogFile a file to which all <i>Equilib</i> files are logged.
     */
    public void setEquiLogFile(File equiLogFile) {
        this.equiLogFile = equiLogFile;
    }
    
    /**
     * @return a file to which all <i>Phase Diagram</i> files are logged.
     */
    public File getPhaseLogFile() {
        return phaseLogFile;
    }
    
    /**
     * @param phaseLogFile a file to which all <i>Phase Diagram</i> files are logged.
     */
    public void setPhaseLogFile(File phaseLogFile) {
        this.phaseLogFile = phaseLogFile;
    }
    
    
    /**
     * @return a file to which all <i>Figure</i> files are logged.
     */
    public File getFigureLogFile() {
        return figureLogFile;
    }
    
    /**
     * @param figureLogFile a file to which all <i>Figure</i> files are logged.
     */
    public void setFigureLogFile(File figureLogFile) {
        this.figureLogFile = figureLogFile;
    }

    public File getChooseDir() {
        return chooseDir;
    }

    public void setChooseDir(File chooseDir) {
        this.chooseDir = chooseDir;
    }
    
    
    public void addSubstitutionFile(File file) {
        this.subsFiles.add(file);
    }
    
    protected String getCommandPrefix() {
        return "-";
    }
    
    private String getEquiPrefix() {
        return "-equi:";
    }
    
    private String getPhasePrefix() {
        return "-phase:";
    }
    
    private String getFigurePrefix() {
        return "-figure:";
    }
    
    /**
     * prints the detailed help message related to <i>Equilib</i> calculations to the standard output.
     */
    public void printEquiHelpMessage() {
        StringBuilder builder = new StringBuilder();
//        Switchable[] equiCommands = EquiCommand.values();
        Switchable[] equiCommands = EquilibSwitch.getAllSwitches();
        for (Switchable o : equiCommands) {
            builder.append(printSwitch(o, this.getEquiPrefix()));
        }
        builder.append("\r\n");
        System.out.println(builder.toString());
    }
    /**
     * prints the detailed help message related to <i>Phase Diagram</i> calculations to the standard output.
     */
    public void printPhaseHelpMessage() {
        StringBuilder builder = new StringBuilder();
//        Switchable[] phaseCommands = PhaseCommand.values();
        Switchable[] phaseCommands = PhaseDiagramSwitch.getAllSwitches();
        for (Switchable o : phaseCommands) {
            builder.append(printSwitch(o, this.getPhasePrefix()));
        }
        builder.append("\r\n");
        System.out.println(builder.toString());
    }
    
    /**
     * prints the detailed help message related to <i>Figure</i> merging to the standard output.
     */
    public void printFigureHelpMessage() {
        StringBuilder builder = new StringBuilder();
//        Switchable[] figureCommands = FigureCommand.values();
        Switchable[] figureCommands = FigureSwitch.getAllSwitches();
        for (Switchable o : figureCommands) {
            builder.append(printSwitch(o, this.getFigurePrefix()));
        }
        builder.append("\r\n");
        System.out.println(builder.toString());
    }
    
    /**
     * print the general help message for the program to the standard output.
     */
    public void printHelpMessage() {
        StringBuilder builder = new StringBuilder();
        builder.append("The purpose of this program is to facilicate calculation and macro processing of FactSage files (Equi*.DAT, Phas*.DAT, *.FIG). Use:\r\n");
        builder.append("-switch1 param1 -switch2 param2 ... file1 file2 ...\r\n");
//        Switchable[] commands = Command.values();
        Switchable[] commands = CommonSwitch.getAllSwitches();
        
        for (Switchable o : commands) {
            builder.append(printSwitch(o, this.getCommandPrefix()));
        }
        builder.append("\r\n");
        builder.append("To get help on Equilib, Phase Diagram and Figure file operations, try one of the following:\r\n -help equi, -help phase, -help figure\r\n");
        System.out.println(builder.toString());
    }
    
    private String printSwitch(Switchable command, String prefix) {
        return String.format("%s%-20s %-500s\r\n", prefix, command.getName(), command.getHelpLine());
    }
    
    /**
     * print the about message to the standard output.
     */
    public void printAboutMessage() {
        System.out.println("This program was created by Evgenii Nekhoroshev, CRCT, Montreal, 2016. Please contact me at evgenii.nekhoroshev@polymtl.ca about any questions, propositions and bug reports\r\n");
    }
    
    public static void main(String[] args) {
        InputManager manager = new InputManager();
        manager.parseInput(args);
    }
    
    protected void parseInput(String[] args) {
        int nArgs = args.length;
        if (nArgs == 0) {
            this.printHelpMessage();
            return;
        }
        String current = null;
        String command = null;
        Switchable commandSwitch = null;
        
        for (int i = 0; i < nArgs; i++) {
            current = args[i];

            // get equi switches
            if (current.startsWith(this.getEquiPrefix())) {
                command = current.substring(this.getEquiPrefix().length());
//                commandSwitch = findSwitch(EquiCommand.values(), command);
                commandSwitch = EquilibSwitch.getInstance(command);
                if (null != commandSwitch) {
                    switches.add(commandSwitch);
                    commandSwitch = null;
                } else {
                    printWarning(current);
                }
                
                continue;
            }

            // get phase switches
            if (current.startsWith(this.getPhasePrefix())) {
                command = current.substring(this.getPhasePrefix().length());
//                commandSwitch = findSwitch(PhaseCommand.values(), command);
                commandSwitch = PhaseDiagramSwitch.getInstance(command);
                if (null != commandSwitch) {
                    switches.add(commandSwitch);
                    commandSwitch = null;
                } else {
                    printWarning(current);
                }
                
                continue;
            }

            // get figure switches
            if (current.startsWith(this.getFigurePrefix())) {
                command = current.substring(this.getFigurePrefix().length());
//                commandSwitch = findSwitch(FigureCommand.values(), command);
                commandSwitch = FigureSwitch.getInstance(command);
                if (null != commandSwitch) {
                    switches.add(commandSwitch);
                    commandSwitch = null;
                } else {
                    printWarning(current);
                }
                
                continue;
            }

            // get general switches
            if (current.startsWith(this.getCommandPrefix())) {
                command = current.substring(this.getCommandPrefix().length());
//                commandSwitch = findSwitch(Command.values(), command);
                commandSwitch = CommonSwitch.getInstance(command);
                if (null != commandSwitch) {
                    switches.add(commandSwitch);
                    commandSwitch = null;
                } else {
                    printWarning(current);
                }
                
                continue;
            }

            // get parameters for switches
            if (null != command) {
                // get the last switch and set the parameter to it
                if (switches.get(switches.size() - 1).setParameter(current)) {
                    // if the argument was accepted as a parameter to the last switch, skip the rest; otherwise, it is a name of a file
                    command = null;
//                    commandSwitch.perform(this);
//                    switches.get(switches.size() - 1).perform(this);
                    continue;
                }
            }

            // default case, it is a file name
//            fileList.add(new File(current));
            this.fileNames.add(current);
        }

//        System.out.println(switches);
//        System.out.println(fileList);
        for (int i = 0; i < switches.size(); i++) {
            switches.get(i).perform(this);
        }
        this.initialize();
    }
    
    protected void addSearchDirs(String input) {
        if (null == input) {
            return;
        }
        int index;
        String current = input;
        while (true) {
            index = current.indexOf(this.searchSeparator);
            if (index >= 0) {
                this.searchDirs.add(new File(current.substring(0, index)));
                current = current.substring(index + this.searchSeparator.length());
            } else {
                this.searchDirs.add(new File(current));
                break;
            }
        }
    }

//    protected Switchable findSwitch(Switchable[] values, String name) {
//        Switchable current = null;
////        System.out.println("name: " + name);
//        for (int i = 0; i < values.length; i++) {
////            System.out.println(String.format("%d   %s", i, values[i].getName()));
//            if ((values[i] != null) && values[i].getName().equals(name)) {
//                current = values[i];
//                break;
//            }
//        }
//        return current;
//    }
    protected void printWarning(String command) {
        System.err.println(String.format("Warning: the switch %s was not recognized\r\n", command));
    }
    
    public void initialize() {
        this.manager = (this.isNogui()) ? new FactSageManagerWithSettings() : new FactSageManagerWithGUI();
        this.manager.setPropertyFile(this.getSettingsFile());
        this.manager.setEquiFactSagePath(this.getEquiFactSage());
        this.manager.setPhaseFactSagePath(this.getPhaseFactSage());
        this.manager.setFigureFactSagePath(this.getFigureFactSage());
        this.manager.setEquiOutputType(this.getEquilibOutputType());
        
        this.manager.setUseEquiBatch(this.isUseEquiBatch());
        this.manager.setUsePhaseBatch(this.isUsePhaseBatch());
        this.manager.setUseFigureBatch(this.isUseFigureBatch());
        
        this.manager.setEquiBatch(this.getEquiBatch());
        this.manager.setPhaseBatch(this.getPhaseBatch());
        this.manager.setFigureBatch(this.getFigureBatch());
        
        this.manager.setEquiMacroFile(this.getEquiMacro());
        this.manager.setPhaseMacroFile(this.getPhaseMacro());
        this.manager.setFigureMacroFile(this.getFigureMacro());
        
        this.manager.setEquiOutputDir(this.getEquiOutputDir());
        this.manager.setPhaseOutputDir(this.getPhaseOutputDir());
        this.manager.setFigureOutputDir(this.getFigureOutputDir());
        
        this.manager.setLogEquiNames(this.isLogEquiNames());
        this.manager.setLogPhaseNames(this.isLogPhaseNames());
        this.manager.setLogFigureNames(this.isLogFigureNames());
        this.manager.setEquiLogFile(this.getEquiLogFile());
        this.manager.setPhaseLogFile(this.getPhaseLogFile());
        this.manager.setFigureLogFile(this.getFigureLogFile());
        
        this.manager.setChooseDir(this.getChooseDir());
        for (int i = 0; i < this.subsFiles.size(); i++) {
            this.manager.addSubstitutionFile(this.subsFiles.get(i));
        }
        
        this.manager.setSaveInside(this.phaseOption == PhaseOption.CALCIN);
        this.manager.setKeepCopies(this.isKeepCopies());
        this.includeFiles();
        this.manager.addFiles(this.fileList);
        if (this.isNogui()) {
            manager.performEquilibCalculation();            
            manager.performFigureCalculation();
//            manager.performPhaseDiagramCalculation();
            switch (this.phaseOption) {
                case CALCIN:
//                    this.manager.setSaveInside(true);
                // no break here
                case CALCOUT:
                    this.manager.performPhaseDiagramCalculation();
                    break;
                case EXPORT:
                    this.manager.extractFigureFiles();
                    break;
                case IMPORT:
                    this.manager.importFigureFiles();
                    break;
                default:
            }
        }
//        System.out.println(this.manager);
    }
    
    private void includeFiles() {
        String currentName;
        File currentFile, currentDir;
        Iterator<String> iteratorNames = this.fileNames.iterator();
        Iterator<File> iteratorDirs;
        while (iteratorNames.hasNext()) {
            currentName = iteratorNames.next();
            currentFile = new File(currentName);
            if (currentFile.isAbsolute()) {
                addCalculable(null, currentName);
            } else {
//                System.out.println("Search dirs: " + this.searchDirs);
                iteratorDirs = this.searchDirs.iterator();
                while (iteratorDirs.hasNext()) {
                    currentDir = iteratorDirs.next();
                    // here, not an absolute path as we need to attach the output path later
                    addCalculable(currentDir.getPath(), currentName);
                }
            }
        }
    }
    
    private void addCalculable(String dir, String name) {
        if (null == name) {
            return;
        }
        if (null == dir) {
            dir = null;
        }
        File checkFile = (null == dir || new File(name).isAbsolute()) ? new File(name) : new File(dir, name);
//        System.out.println("addCalculable(): " + new File(dir, name));
        if (checkFile.exists() && EquilibFile.isValidName(name)) {
            EquilibFile file = new EquilibFile(name);
            file.setSearchDir((null == dir) ? null : new File(dir));
            this.fileList.add(file);
            return;
        }        
        if (checkFile.exists() && PhaseDiagramFile.isValidName(name)) {
//            System.out.println("addCalculable: " + name);
            PhaseDiagramFile file = new PhaseDiagramFile(name);
            file.setSearchDir((null == dir) ? null : new File(dir));
            this.fileList.add(file);
        }
        if (checkFile.exists() && FigureFile.isValidName(name)) {
            FigureFile file = new FigureFile(name);
            file.setSearchDir((null == dir) ? null : new File(dir));
            this.fileList.add(file);
        }
    }
    
    public void importFromFile(String filename) {
        if (null == filename) {
            return;
        }
        try {
            Scanner scanner = new Scanner(new File(filename));
            // strings are delimited by arbitrary combinations of CR and LF
            scanner.useDelimiter("[\r\n]+");
            while (scanner.hasNext()) {
                this.fileNames.add(scanner.next());
            }
            scanner.close();
        } catch (FileNotFoundException exc) {
            System.err.println("Warning: " + new File(filename).getAbsolutePath() + " was not found");
//            exc.printStackTrace();
        }
    }
}
