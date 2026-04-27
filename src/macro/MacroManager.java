/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Performs Macro calculations for FactSage, different subclasses specialize on Equilib, Phase Diagram and Figure macros.
 *
 * @author evnek
 * @since 1.1
 */
public abstract class MacroManager {

//    public static final String MACRO_EXTENSION = "mac";
//    static public final String BATCH_EXTENSION = "bat";
    private boolean hideMacro = false;
    private boolean hideWindow = false;
    private boolean createMissingDirectory = false;
    private boolean useBatch = false;
    private boolean logNames = false;
    private boolean waitForExternalProcess = false;

    private File factSagePath;
    private File macroFile;
    private File batchFile;
    private File outputDir;
    private File logFile;
    private File chooseDir;

    protected final List<Calculable> listFiles;

    protected MacroManager() {
        factSagePath = null;
        macroFile = null;
        batchFile = null;
        outputDir = null;
        logFile = null;
        chooseDir = null;

        listFiles = new ArrayList<Calculable>();
    }
    /** verifies if directory contains valid FactSage installation
     * @param file a FactSage path to validate
     * @return true if contains EquiSage.exe
     */
    private boolean checkFactSagePath(File file) {
        // an absolute directory is required in order to assure it does not depend on the starting directory of the program
        boolean result = (null != file) && (file.isDirectory()) && file.exists() && file.isAbsolute() && new File(file, "EquiSage.exe").exists();
        if (!result && (null != file)) {
            System.err.println(file.getAbsolutePath() + " is not a valid FactSage path. The default path " + this.getFactSagePath().getAbsolutePath() + " will be used instead");
        }
        return result;
    }
    /** 
     * @return 
     */
    public abstract File getDefaultFactSagePath();
    /**
     * @return default macro name (depends on the subclass), by default is placed in the FactSage directory
     */
    public abstract File getDefaultMacroFile();
//    {
//        return new File(getFactSagePath(), this.getClass().getSimpleName() + "Run.mac");
//    }
    /**
     * @return default log name (depends on the subclass), by default is placed in the FactSage directory
     */
    public abstract File getDefaultLogFile();
//    {
//        return new File(getFactSagePath(), this.getClass().getSimpleName() + "Run.log");
//    }
    /** 
     * @return class implementing Calculable which are accepted in a subclass
     * @see macro.Calculable
     */
    // Override in order to define which files can be accepted
    protected abstract Class<? extends Calculable> getAcceptedCalculable();
    
    /** 
     * @param file non-default FactSage installation path, ignored if null or invalid
     */
    public void setFactSagePath(File file) {
        this.factSagePath = (checkFactSagePath(file)) ? file : this.factSagePath;
    }
    /**
     * @return current FactSage installation path returns the default path if was not set {@link #getDefaultFactSagePath() }
     */
    public File getFactSagePath() {
        return (null != this.factSagePath) ? this.factSagePath : getDefaultFactSagePath();
    }
    /**
     * @return macro file, if was not set, returns the default value {@link #getDefaultMacroFile() }
     */
    public File getMacroFile() {
        return (null != this.macroFile) ? this.macroFile : getDefaultMacroFile();
    }
    /**
     * @param file file with an old extension
     * @param extension the new extension
     * @return file with the new extension
     */
    private File correctFileExtension(File file, String extension) {
        if (null == file || file.isDirectory()) {
            return null;
        }
        String name = file.getName();
        int index = name.lastIndexOf('.');
        index = (index < 0) ? name.length() : index;
        // make sure the the extension is always .mac
        File newFile = new File(file.getParentFile(), (name.substring(0, index) + "." + extension));
        return newFile;
    }
    /** 
     * @param file non-default macro file, ignored if null, extension changed if invalid
     */
    public void setMacroFile(File file) {
        this.macroFile = (null != correctFileExtension(file, DefaultValues.MACRO_EXTENSION)) ? correctFileExtension(file, DefaultValues.MACRO_EXTENSION) : this.macroFile;
    }
    /**
     * @param useBatch true if a Windows batch file is to be generated
     */
    public void setUseBatch(boolean useBatch) {
        this.useBatch = useBatch;
    }
    /**
     * @return  true if a Windows batch file is to be generated
     */
    public boolean isUseBatch() {
        return this.useBatch;
    }
    /** 
     * @param file non-default Windows batch file, ignored if null, extension changed if invalid
     */
    public void setBatch(File file) {
        this.batchFile = (null != correctFileExtension(file, DefaultValues.BATCH_EXTENSION)) ? correctFileExtension(file, DefaultValues.BATCH_EXTENSION) : this.batchFile;
    }
    /**
     * @return Windows batch file, the default name is the same as macroFile (except for the file extension)
     */
    public File getBatch() {
        File file = (null != this.batchFile) ? this.batchFile.getAbsoluteFile() : correctFileExtension(this.getMacroFile(), DefaultValues.BATCH_EXTENSION);
        return file.getAbsoluteFile();
    }
    /**
     * @return true if a log file will be created on calculation ({@link #calculate()}) containing output file names
     */
    public boolean isLogNames() {
        return logNames;
    }
    /**
     * @param logNames true if a log file will be created on calculation ({@link #calculate()}) containing output file names
     */
    public void setLogNames(boolean logNames) {
        this.logNames = logNames;
    }
// not necessary?
//    public File getOutputDir() {
//    }
//
//    public void setOutputDir(File outputDir) {
//    }
    /**
     * @return log file with output file names, if was not set, returns the default value {@link #getDefaultLogFile() }
     */
    public File getLogFile() {
        return (this.logFile != null) ? this.logFile : getDefaultLogFile();
    }
    /**
     * @param logFile log file for output file names, ignored if null
     */
    public void setLogFile(File logFile) {
        this.logFile = (null != logFile) ? logFile : this.logFile;
    }
    /**
     * @return true if Macro window is to be hidden (HIDEMACRO option will be included in the macro file)
     */
    public boolean isHideMacro() {
        return hideMacro;
    }
    /**
     * @param state true if Macro window is to be hidden (HIDEMACRO option will be included in the macro file)
     */
    public void setHideMacro(boolean state) {
        hideMacro = state;
    }
    /**
     * @return true if FactSage window is to be hidden (HIDE option will be included in the macro file)
     */
    public boolean isHideWindow() {
        return hideWindow;
    }
    /**
     * @param state true if FactSage window is to be hidden (HIDE option will be included in the macro file)
     */
    public void setHideWindow(boolean state) {
        hideWindow = state;
    }
    /**
     * @return true if not-existent directories are to be created for output files
     */
    public boolean isCreateMissingDirectory() {
        return createMissingDirectory;
    }
    /**
     * @param createMissingDirectory true if not-existent directories are to be created for output files
     */
    public void setCreateMissingDirectories(boolean createMissingDirectory) {
        this.createMissingDirectory = createMissingDirectory;
    }
    /**
     * @param wait true if {@link #calculate()} will not return until the external process (console + FactSage) returns
     */
    public void setWaitForExternalProcess(boolean wait) {
        this.waitForExternalProcess = wait;
    }
    /**
     * @return true if {@link #calculate()} will not return until the external process (console + FactSage) returns
     */
    public boolean isWaitForExternalProcess() {
        return this.waitForExternalProcess;
    }
    /**
     * Override in subclasses if some additional action is required upon first file being added (instantiate a GUI, for example)
     */
    // called when the first file is added    
    protected void onFirstAddAction() {
    }
    /**
     * adds files for calculation, skipped if null or not of a good type (returned by {@link #getAcceptedCalculable() })
     * @param files list of files to be added
     * @see #addFile(calc.Calculable) 
     * @see #removeFile(calc.Calculable) 
     * @see #removeFiles(java.util.List) 
     * @see #removeFilesAll() 
     */
    public void addFiles(List<Calculable> files) {
        if (null == files) {
            return;
        }
        Iterator<Calculable> iterator = files.iterator();
        while (iterator.hasNext()) {
            this.addFile(iterator.next());
        }
    }
    /**
     * adds a file for calculation, skipped if null or not of a good type (returned by {@link #getAcceptedCalculable() })
     * @param file file to be added
     * @see #addFiles(java.util.List) 
     * @see #removeFile(calc.Calculable) 
     * @see #removeFiles(java.util.List) 
     * @see #removeFilesAll() 
     */
    public void addFile(Calculable file) {
        if (null == file) {
            return;
        }
        if (file.getClass() == getAcceptedCalculable()) {
            if (this.listFiles.isEmpty()) {
                // triggered only once
                this.onFirstAddAction();
            }
            if (!listFiles.contains(file)){
            this.listFiles.add(file);
            }
        }
    }
    /**
     * removes a file from the macro calculation, ignored if not present
     * @param file file to be removed
     * @see #addFile(calc.Calculable) 
     * @see #addFiles(java.util.List) 
     * @see #removeFiles(java.util.List) 
     * @see #removeFilesAll() 
     */
    public void removeFile(Calculable file) {
        listFiles.remove(file);
    }
    /**
     * removes files from the macro calculations, ignored if not present
     * @param files list of files to be removed
     * @see #addFile(calc.Calculable) 
     * @see #addFiles(java.util.List) 
     * @see #removeFile(calc.Calculable) 
     * @see #removeFilesAll() 
     */
    public void removeFiles(List<Calculable> files) {
        if (null == files) {
            return;
        }
        Iterator<Calculable> iterator = files.iterator();
        while (iterator.hasNext()) {
            this.removeFile(iterator.next());
        }
    }
    /**
     * clears all files from the macro calculation
     * @see #addFile(calc.Calculable) 
     * @see #addFiles(java.util.List) 
     * @see #removeFile(calc.Calculable) 
     * @see #removeFiles(java.util.List) 
     */
    public void removeFilesAll() {
        this.listFiles.clear();
    }
    /**
     * perform additional changes to a file if necessary before writing into the macro file
     * @param file instance of {@link macro.Calculable} to change
     */
    protected abstract void configureBeforeCalculation(Calculable file);

    /**
     * performs Macro calculation 
     */
    public void calculate() {
        if (this.listFiles.isEmpty()) {
            return;
        }
        if (writeMacro()) {
            if (this.isLogNames()) {
                writeLog(this.listFiles, this.getLogFile());
            }
            runMacroFile();
        }
    }
    
    /**
     * writes corresponding output files into the log file
     * @param files list of calculation files
     * @param logFile log file to write to
     * @see #writeLog(java.util.List, java.io.File, boolean) 
     */
    protected void writeLog(List<Calculable> files, File logFile) {
        writeLog(files, logFile, false);
    }
    /**
     * writes corresponding output files into the log file
     * @param files list of calculation files
     * @param logFile log file to write to
     * @param checkExistence true if existence of output files will be checked
     * @see #writeLog(java.util.List, java.io.File) 
     */    
    protected void writeLog(List<Calculable> files, File logFile, boolean checkExistence) {
        try {
            if (null != logFile.getAbsoluteFile().getParentFile()) {
                logFile.getAbsoluteFile().getParentFile().mkdirs();
            }
            PrintStream stream = new PrintStream(logFile);
            Iterator<Calculable> iterator = files.iterator();
            Calculable current;
            while (iterator.hasNext()) {
                current = iterator.next();
                if (checkExistence && !current.getOutputFile().exists()) {
                    continue;
                }
                if (current.isValid() && current.isActive()) {
                    stream.println(current.getOutputFile());
                }
            }
        } catch (Exception exc) {
            exc.printStackTrace();
        }
    }

    /**
     * @return true if successful
     * writes into the macro file without performing calculation and logging
     */
    public boolean writeMacro() {
        try {
            if (null != this.getMacroFile().getParentFile()) {
                this.getMacroFile().getParentFile().mkdirs();
            }
            PrintStream stream = new PrintStream(this.getMacroFile());
            Iterator<Calculable> iterator = listFiles.iterator();
            Calculable current;
            while (iterator.hasNext()) {
                current = iterator.next();
                configureBeforeCalculation(current);
                if (null != current.getOutputFile().getAbsoluteFile().getParentFile()) {
                    current.getOutputFile().getAbsoluteFile().getParentFile().mkdirs();
                }
            }
            writeMacro(this.listFiles, stream);
            return true;
        } catch (Exception exc) {
//            exc.printStackTrace(System.err);
            return false;
        }
    }

    /**
     * @param files
     * @param outStream
     * @see #writeMacro(java.util.List, java.io.PrintStream, boolean, boolean) 
     */
    private void writeMacro(List<Calculable> files, PrintStream outStream) {
        writeMacro(files, outStream, this.isHideWindow(), this.isHideMacro());
    }
    /**
     * @param files
     * @param outStream
     * @see #writeMacro(java.util.List, java.io.PrintStream) 
     */
    private void writeMacro(List<Calculable> files, PrintStream outStream, boolean hideWindow, boolean hideMacro) {
//        System.out.println("Hide window " + hideWindow);
//        System.out.println("Hide macro " + hideMacro);
        if (hideWindow) {
            outStream.print("HIDE\r\n");
        }
        if (hideMacro) {

            outStream.print("HIDEMACRO\r\n");
        }
        Iterator<Calculable> iterator = files.iterator();
        Calculable current;
        String content;
        boolean created;
        while (iterator.hasNext()) {
            current = iterator.next();
//            System.out.println(current.getMacroContent());
            content = current.getMacroContent();
//            System.out.println(content);
            outStream.print(content);
            if (this.isCreateMissingDirectory() && null != current.getOutputFile().getParentFile()) {
                created = current.getOutputFile().getParentFile().mkdirs();
//                System.out.println("FactSageManager:writeMacro " + current.getOutputFile().getParentFile() + " was created: " + created);
            }
        }
        outStream.print("END\r\n");
        outStream.flush();
        outStream.close();
    }
    /**
     * @return the command telling which type of calculation will be performed.
     * Example: " /EQUILIB /MACRO"
     */
    protected abstract String getCommandPart();
    public String getShellCommand(){
    StringBuilder command = new StringBuilder();
//        command.append("cmd.exe /c ");
        command.append("cd ");
        command.append(this.getFactSagePath());
        command.append('\\');
        command.append(" && ");
        command.append(this.getFactSagePath());
//        command.append("\\EquiSage.exe ");
        command.append("\\");
        command.append(DefaultValues.FACTSAGE_EXE);
        command.append(" ");
        command.append(getCommandPart());
        command.append(" ");
        command.append(this.getMacroFile());
        return command.toString();
    }
/**
 * compiles the console command and launches FactSage calculation 
 */
    private void runMacroFile() {
        String command = getShellCommand();
        if (this.isUseBatch()) {
            writeBatch();
        }
        runProcess(command.toString());
    }
/**
 * launches FactSage
 */
    private void runProcess(String command) {
        System.out.println(command);
        try {
            if (this.isWaitForExternalProcess()) {
                Runtime.getRuntime().exec("cmd.exe /c " + command).waitFor();
            } else {
                Runtime.getRuntime().exec("cmd.exe /c " + command);
            }
        } catch (IOException exc) {
            exc.printStackTrace(System.err);
        } catch (InterruptedException exc) {
            exc.printStackTrace(System.err);
        }
    }
/**
 * writes a Windows batch file for repeating calculations of the same files
 * @return true if successful
 * @see #setBatch(java.io.File) 
 * @see #setUseBatch(boolean) 
 */
    public boolean writeBatch() {
        String command = getShellCommand();
        File logFile = getBatch();
        try {
            PrintStream stream = new PrintStream(logFile);
            stream.println(command);
            stream.flush();
            stream.close();
            return true;
        } catch (FileNotFoundException exc) {
            return false;
//            exc.printStackTrace();            
        }
    }
}
