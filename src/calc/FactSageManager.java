/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calc;

import calc.Calculable;
import calc.EquilibFile;
import calc.EquilibOutputType;
import calc.FigureFile;
import calc.PhaseDiagramFile;
import com.fig.FigureMerger;
import java.io.File;
import java.io.FileNotFoundException;
//import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author evnek
 */
public class FactSageManager {

    static public final File DEFAULT_EXCEL_OUTPUT_FILE = new File("Equilib.xls");
    static public final File DEFAULT_FACTSAGE_PATH_EQUI = new File("c:\\FactSage64\\");
    static public final File DEFAULT_FACTSAGE_PATH_PHASE = new File("c:\\FactSage64\\");
    static public final File DEFAULT_FACTSAGE_PATH_FIGURE = new File("c:\\FactSage64\\");
    static public final String DEFAULT_MACRO_EQUI_NAME = "FSManagerEquiRun.mac";
    static public final String DEFAULT_MACRO_PHASE_NAME = "FSManagerPhaseRun.mac";
    static public final String DEFAULT_MACRO_FIGURE_NAME = "FSManagerFigureRun.mac";
    static public final EquilibOutputType DEFAULT_EQUILIB_OUTPUT_TYPE = EquilibOutputType.XLS;
    static public final String MACRO_EXTENSION = "mac";
    static public final String BATCH_EXTENSION = "bat";
    static public final String FACTSAGE_EXE = "EquiSage.exe";
    static public final String DEFAULT_EQUI_LOG = "EquiNames.txt";
    static public final String DEFAULT_PHASE_LOG = "PhaseNames.txt";
    static public final String DEFAULT_FIGURE_LOG = "FigureNames.txt";

    protected boolean hideMacro = false;
    protected boolean hideWindow = false;
    protected boolean createMissingDirectory = false;
    protected boolean saveinside = false;
    protected boolean keepcopies = true;
    protected boolean useEquiBatch = false;
    protected boolean usePhaseBatch = false;
    protected boolean useFigureBatch = false;
    protected boolean logEquiNames = false;
    protected boolean logPhaseNames = false;
    protected boolean logFigureNames = false;
    protected boolean waitForExternalProcess = false;

    private File excelOutputFile;
    private File phaseFactSagePath;
    private File equiFactSagePath;
    private File figureFactSagePath;
    private File equiMacroFile;
    private File phaseMacroFile;
    private File figureMacroFile;
    private File equiBatchFile;
    private File phaseBatchFile;
    private File figureBatchFile;
    private File equiOutputDir;
    private File phaseOutputDir;
    private File figureOutputDir;
    private File equiLogFile;
    private File phaseLogFile;
    private File figureLogFile;
    private File chooseDir;

    private EquilibOutputType equiOutputType;

    protected final List<Calculable> listEqui;
    protected final List<Calculable> listPhase;
//    protected List<Calculable> listFigure;
    protected FigureMerger merger;
    protected final List<File> listSubsFiles;

    public FactSageManager() {
        this.excelOutputFile = FactSageManager.DEFAULT_EXCEL_OUTPUT_FILE;
        this.equiFactSagePath = FactSageManager.DEFAULT_FACTSAGE_PATH_EQUI;
        this.phaseFactSagePath = FactSageManager.DEFAULT_FACTSAGE_PATH_PHASE;
        this.figureFactSagePath = FactSageManager.DEFAULT_FACTSAGE_PATH_FIGURE;
// changed from the previous, if no output type set, the type, supplied with Equilib files will be used
//        this.equiOutputType = FactSageManager.DEFAULT_EQUILIB_OUTPUT_TYPE;
        this.equiOutputType = null;

//        this.equiMacroFile = new File(FactSageManager.DEFAULT_MACRO_EQUI_NAME);
//        this.phaseMacroFile = new File(FactSageManager.DEFAULT_MACRO_PHASE_NAME);
//        this.figureMacroFile = new File(FactSageManager.DEFAULT_MACRO_FIGURE_NAME);
        this.equiBatchFile = null;
        this.phaseBatchFile = null;
        this.figureBatchFile = null;

        this.listEqui = new ArrayList<Calculable>();
        this.listPhase = new ArrayList<Calculable>();

        this.listSubsFiles = new ArrayList<File>();
        /*come back here later*/
//        this.merger = new FigureMerger();
        configureFigureMerger();
//        this.listFigure = new ArrayList<Calculable>();

    }

    protected void configureFigureMerger() {
        if (null == this.merger) {
            this.merger = new FigureMerger();
        }
        merger.setOutputDir(this.getFigureOutputDir());
        merger.setChooseDir(this.getChooseDir());
        for (int i = 0; i < this.listSubsFiles.size(); i++) {
            this.merger.readSettings(this.listSubsFiles.get(i));
        }
    }

    public void setChooseDir(File file) {
        this.chooseDir = file;
        if (null != merger) {
            merger.setChooseDir(file);
        }
    }

    public File getChooseDir() {
        return this.chooseDir;
    }

    public void addSubstitutionFile(File file) {
        this.listSubsFiles.add(file);
        if (null != this.merger) {
            this.merger.readSettings(file);
        }
    }

    public EquilibOutputType getEquiOutputType() {
        return equiOutputType;
    }

    public void setEquiOutputType(EquilibOutputType equiOutputType) {
        if (null != equiOutputType) {
            this.equiOutputType = equiOutputType;
        }
    }

    public void setExcelOutputFile(File file) {
        if (null == file) {
            return;
        }
        if (file.exists() && !file.isFile()) {
            System.err.println(file.toString() + " is not a file");
            return;
        }
        this.excelOutputFile = file;
    }

    private boolean checkFactSagePath(File file) {
        // an absolute directory is required in order to assure it does not depend on the starting directory of the program
        boolean result = (null != file) && (file.isDirectory()) && file.exists() && file.isAbsolute() && new File(file, FactSageManager.FACTSAGE_EXE).exists();
        if (!result && (null != file)) {
            System.err.println(file.getAbsolutePath() + " is not a valid FactSage path. The default path " + this.getEquiFactSagePath().getAbsolutePath() + " will be used instead");
        }
        return result;
    }

    public void setEquiFactSagePath(File file) {
        this.equiFactSagePath = (checkFactSagePath(file)) ? file : this.equiFactSagePath;
    }

    public void setPhaseFactSagePath(File file) {
        this.phaseFactSagePath = (checkFactSagePath(file)) ? file : this.phaseFactSagePath;
    }

    public void setFigureFactSagePath(File file) {
        this.figureFactSagePath = (checkFactSagePath(file)) ? file : this.figureFactSagePath;
    }

    public File getExcelOutputFile() {
        return this.excelOutputFile;
    }

    public File getEquiFactSagePath() {
        return this.equiFactSagePath;
    }

    public File getPhaseFactSagePath() {
//        System.out.println(this.phaseFactSagePath);
        return this.phaseFactSagePath;
    }

    public File getFigureFactSagePath() {
        return this.figureFactSagePath;
    }

    public File getEquiMacroFile() {
//        return new File(this.getEquiFactSagePath().getAbsolutePath() + '\\' + FactSageManager.DEFAULT_MACRO_EQUI_NAME);
        return (null == this.equiMacroFile) ? new File(this.getEquiFactSagePath() + "\\" + FactSageManager.DEFAULT_MACRO_EQUI_NAME) : this.equiMacroFile.getAbsoluteFile();
    }

    public File getPhaseMacroFile() {
//        return new File(this.getPhaseFactSagePath().getAbsolutePath() + '\\' + FactSageManager.DEFAULT_MACRO_PHASE_NAME);
        return (null == this.phaseMacroFile) ? new File(this.getPhaseFactSagePath() + "\\" + FactSageManager.DEFAULT_MACRO_PHASE_NAME) : this.phaseMacroFile.getAbsoluteFile();
    }

    public File getFigureMacroFile() {
//        return new File(this.getFigureFactSagePath().getAbsolutePath() + '\\' + FactSageManager.DEFAULT_MACRO_FIGURE_NAME);
        return (null == this.figureMacroFile) ? new File(this.getFigureFactSagePath() + "\\" + FactSageManager.DEFAULT_MACRO_FIGURE_NAME) : this.figureMacroFile.getAbsoluteFile();
    }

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

    public void setEquiMacroFile(File file) {
        this.equiMacroFile = (null != correctFileExtension(file, MACRO_EXTENSION)) ? correctFileExtension(file, MACRO_EXTENSION) : this.equiMacroFile;
    }

    public void setPhaseMacroFile(File file) {
        this.phaseMacroFile = (null != correctFileExtension(file, MACRO_EXTENSION)) ? correctFileExtension(file, MACRO_EXTENSION) : this.phaseMacroFile;
    }

    public void setFigureMacroFile(File file) {
        this.figureMacroFile = (null != correctFileExtension(file, MACRO_EXTENSION)) ? correctFileExtension(file, MACRO_EXTENSION) : this.figureMacroFile;
    }

    public void setUseEquiBatch(boolean useEquiBatch) {
        this.useEquiBatch = useEquiBatch;
    }

    public void setUsePhaseBatch(boolean usePhaseBatch) {
        this.usePhaseBatch = usePhaseBatch;
    }

    public void setUseFigureBatch(boolean useFigureBatch) {
        this.useFigureBatch = useFigureBatch;
    }

    public boolean isUseEquiBatch() {
        return this.useEquiBatch;
    }

    public boolean isUsePhaseBatch() {
        return this.usePhaseBatch;
    }

    public boolean isUseFigureBatch() {
        return this.useFigureBatch;
    }

    public void setEquiBatch(File file) {
        this.equiBatchFile = (null != correctFileExtension(file, BATCH_EXTENSION)) ? correctFileExtension(file, BATCH_EXTENSION) : this.equiBatchFile;
    }

    public void setPhaseBatch(File file) {
        this.phaseBatchFile = (null != correctFileExtension(file, BATCH_EXTENSION)) ? correctFileExtension(file, BATCH_EXTENSION) : this.phaseBatchFile;
    }

    public void setFigureBatch(File file) {
        this.figureBatchFile = (null != correctFileExtension(file, BATCH_EXTENSION)) ? correctFileExtension(file, BATCH_EXTENSION) : this.figureBatchFile;
    }

    public File getEquiBatch() {
        File file = (null != this.equiBatchFile) ? this.equiBatchFile.getAbsoluteFile() : correctFileExtension(this.getEquiMacroFile(), BATCH_EXTENSION);
        return file.getAbsoluteFile();
    }

    public File getPhaseBatch() {
        File file = (null != this.phaseBatchFile) ? this.phaseBatchFile.getAbsoluteFile() : correctFileExtension(this.getPhaseMacroFile(), BATCH_EXTENSION);
        return file.getAbsoluteFile();
    }

    public File getFigureBatch() {
        File file = (null != this.figureBatchFile) ? this.figureBatchFile.getAbsoluteFile() : correctFileExtension(this.getFigureMacroFile(), BATCH_EXTENSION);
        return file.getAbsoluteFile();
    }

    public boolean isLogEquiNames() {
        return logEquiNames;
    }

    public void setLogEquiNames(boolean logEquiNames) {
        this.logEquiNames = logEquiNames;
    }

    public boolean isLogPhaseNames() {
        return logPhaseNames;
    }

    public void setLogPhaseNames(boolean logPhaseNames) {
        this.logPhaseNames = logPhaseNames;
    }

    public boolean isLogFigureNames() {
        return logFigureNames;
    }

    public void setLogFigureNames(boolean logFigureNames) {
        this.logFigureNames = logFigureNames;
    }

    public File getEquiOutputDir() {
        return equiOutputDir;
    }

    public void setEquiOutputDir(File equiOutputDir) {
        this.equiOutputDir = equiOutputDir;
        for (int i = 0; i < this.listEqui.size(); i++) {
            this.listEqui.get(i).setOutputDir(equiOutputDir);
        }
    }

    public File getPhaseOutputDir() {
        return phaseOutputDir;
    }

    public void setPhaseOutputDir(File phaseOutputDir) {
        this.phaseOutputDir = phaseOutputDir;
        for (int i = 0; i < this.listPhase.size(); i++) {
            this.listPhase.get(i).setOutputDir(phaseOutputDir);
        }
    }

    public File getFigureOutputDir() {
        return figureOutputDir;
    }

    public void setFigureOutputDir(File figureOutputDir) {
        this.figureOutputDir = figureOutputDir;
        if (null != merger) {
            merger.setOutputDir(figureOutputDir);
        }
    }

    public File getEquiLogFile() {
        return (equiLogFile == null) ? new File(FactSageManager.DEFAULT_EQUI_LOG) : equiLogFile;
    }

    public void setEquiLogFile(File equiLogFile) {
//        System.out.println(equiLogFile.getAbsolutePath() + " is a dir " + equiLogFile.isDirectory());
        this.equiLogFile = (null == equiLogFile || !equiLogFile.isDirectory()) ? equiLogFile : new File(equiLogFile, FactSageManager.DEFAULT_EQUI_LOG);
    }

    public File getPhaseLogFile() {
        return (phaseLogFile == null) ? new File(FactSageManager.DEFAULT_PHASE_LOG) : phaseLogFile;
    }

    public void setPhaseLogFile(File phaseLogFile) {
        this.phaseLogFile = (null == phaseLogFile || !phaseLogFile.isDirectory()) ? phaseLogFile : new File(phaseLogFile, FactSageManager.DEFAULT_PHASE_LOG);
    }

    public File getFigureLogFile() {
        return (figureLogFile == null) ? new File(FactSageManager.DEFAULT_FIGURE_LOG) : figureLogFile;
    }

    public void setFigureLogFile(File figureLogFile) {
        this.figureLogFile = (null == figureLogFile || !figureLogFile.isDirectory()) ? figureLogFile : new File(figureLogFile, FactSageManager.DEFAULT_FIGURE_LOG);
    }

//    public void performCalculation(Calculable[] files) {
//        this.performCalculation(files, this.getEquiMacroFile(), this.getPhaseMacroFile(), this.getFigureMacroFile());
//    }
    public boolean isHideMacro() {
        return hideMacro;
    }

    public void setHideMacro(boolean state) {
        hideMacro = state;
    }

    public boolean isHideWindow() {
        return hideWindow;
    }

    public void setHideWindow(boolean state) {
        hideWindow = state;
    }

    public boolean isCreateMissingDirectory() {
        return createMissingDirectory;
    }

    public void setCreateMissingDirectories(boolean createMissingDirectory) {
        this.createMissingDirectory = createMissingDirectory;
    }

    public boolean isSaveInside() {
        return this.saveinside;
    }

    public void setSaveInside(boolean saveinside) {
        this.saveinside = saveinside;
    }

    public boolean isKeepCopies() {
        return this.keepcopies;
    }

    public void setKeepCopies(boolean keepcopies) {
        this.keepcopies = keepcopies;
    }

    public void setWaitForExternalProcess(boolean wait) {
        this.waitForExternalProcess = wait;
    }

    public boolean isWaitForExternalProcess() {
        return this.waitForExternalProcess;
    }

    // to be overriden in derived classes if some action must happen (load GUI, for example)
    protected void actionEquilib() {
    }

    // to be overriden in derived classes if some action must happen (load GUI, for example)
    protected void actionPhaseDiagram() {
    }

    // to be overriden in derived classes if some action must happen (load GUI, for example)
    protected void actionFigure() {
        // here, it launches FigureMerger
//        System.out.println("FactSageManager.actionFigure()");
//        configureFigureMerger();
    }

    public void addFiles(List<Calculable> files) {
        if (null == files) {
            return;
        }
        Iterator<Calculable> iterator = files.iterator();
        while (iterator.hasNext()) {
            this.addFile(iterator.next());
        }
    }

    public void addFile(Calculable file) {
        if (file instanceof EquilibFile) {
            if (this.listEqui.isEmpty()) {
                // triggered only once
                this.actionEquilib();
            }
            file.setOutputDir(this.getEquiOutputDir());
            this.listEqui.add((EquilibFile) file);

        }
        if (file instanceof PhaseDiagramFile) {
            if (this.listPhase.isEmpty()) {
                this.actionPhaseDiagram();
            }
            file.setOutputDir(this.getPhaseOutputDir());
            this.listPhase.add((PhaseDiagramFile) file);

        }
        if (file instanceof FigureFile) {
            if (this.merger == null) {
//                System.out.println("FactSageManager.addFile()");
                this.configureFigureMerger();
            }
//            this.listFigure.add((FigureFile) file);
// the outputDirectory will be set in the merger
            this.merger.addFile((FigureFile) file);

        }
        // otherwise, do nothing
    }

    public void removeFile(Calculable file) {
        this.listEqui.remove(file);
        this.listPhase.remove(file);
//        this.listFigure.remove(file);
        if (file instanceof FigureFile && null != merger) {
            this.merger.removeFile((FigureFile) file);
        }
    }

    public void removeFiles(List<Calculable> files) {
        if (null == files) {
            return;
        }
        Iterator<Calculable> iterator = files.iterator();
        while (iterator.hasNext()) {
            this.removeFile(iterator.next());
        }
    }

    public void removeFilesAll() {
        this.listEqui.clear();
        this.listPhase.clear();
        if (null != merger) {
            this.merger.removeAllFiles();
        }
//        this.listFigure.clear();
    }

    public void performEquilibCalculation() {
        if (this.listEqui.isEmpty()) {
            return;
        }
        try {
            if (null != this.getEquiMacroFile().getParentFile()) {
                this.getEquiMacroFile().getParentFile().mkdirs();
            }

            PrintStream streamEqui = new PrintStream(this.getEquiMacroFile());
            Iterator<Calculable> iterator = listEqui.iterator();
            EquilibFile current;
            while (iterator.hasNext()) {
                current = (EquilibFile) iterator.next();
                current.setExcelOutputFile(this.getExcelOutputFile());
                // changed from the previous version
                if (null != this.getEquiOutputType()) {
                    current.setOutputType(this.getEquiOutputType());
                }
//                current.setOutputDir(this.equiOutputDir);
                if (null != current.getOutputFile().getParentFile()) {
                    current.getOutputFile().getParentFile().mkdirs();
                }

//                    ((EquilibFile) iterator.next()).setExcelOutputFile(this.getExcelOutputFile());
            }
            writeMacro(this.listEqui, streamEqui);
//            System.out.println("isLogEquiNames " + this.isLogEquiNames() + " file: " + this.getEquiLogFile());
            if (this.isLogEquiNames()) {
                writeLog(this.listEqui, this.getEquiLogFile());
            }
            runEquiMacroFile();
        } catch (Exception exc) {
            exc.printStackTrace(System.err);
        }
    }

//    public void performPhaseDiagramCalculation() {
//        performPhaseDiagramCalculation(false);
//    }
    public void performPhaseDiagramCalculation() {
        if (this.listPhase.isEmpty()) {
            return;
        }
        if (this.isSaveInside()) {
            deleteFigures();
            FigurePlacer placer = new FigurePlacer(this.listPhase);
            Thread thread = new Thread(placer);
            thread.start();
        }
        // the calculation itself
        try {
            this.getPhaseMacroFile().getParentFile().mkdirs();
            PrintStream streamPhase = new PrintStream(this.getPhaseMacroFile());
            Iterator<Calculable> iterator = listPhase.iterator();
            PhaseDiagramFile current;
            while (iterator.hasNext()) {
                current = (PhaseDiagramFile) iterator.next();
//                current.setOutputDir(phaseOutputDir);
                if (null != current.getOutputFile().getParentFile()) {
                    current.getOutputFile().getParentFile().mkdirs();
                }

            }
            writeMacro(this.listPhase, streamPhase);
            if (this.isLogPhaseNames() && !this.isSaveInside()) {
                writeLog(this.listPhase, this.getPhaseLogFile());
            }
            runPhaseMacroFile();
        } catch (Exception exc) {
            exc.printStackTrace(System.err);
        }
    }

    public void performFigureCalculation() {
        if (null == this.merger) {
            return;
        }
        List<Calculable> listFigure = this.merger.getMergeFiles();
        if (listFigure.isEmpty()) {
            return;
        }
        try {
            if (null != this.getFigureMacroFile().getParentFile()) {
                this.getFigureMacroFile().getParentFile().mkdirs();
            }

            PrintStream streamFigure = new PrintStream(this.getFigureMacroFile());
            Iterator<Calculable> iterator = listFigure.iterator();
            FigureFile current;
            while (iterator.hasNext()) {
                current = (FigureFile) iterator.next();
//                current.setOutputDir(figureOutputDir);
//                System.out.println("performFigureCalculation() " + current.getOutputFile());
                if (null != current.getOutputFile().getParentFile()) {
                    current.getOutputFile().getParentFile().mkdirs();

                }
            }
            /*macro cannot be hidden - FactSage bug*/
            writeMacro(listFigure, streamFigure, true, false);
            if (this.isLogFigureNames()) {
                writeLog(listFigure, this.getFigureLogFile());
            }
            runFigureMacroFile();
        } catch (Exception exc) {
            exc.printStackTrace(System.err);
        }

    }

    private void writeLog(List<Calculable> files, File logFile) {
        writeLog(files, logFile, false);
    }

    private void writeLog(List<Calculable> files, File logFile, boolean checkExistence) {
        try {
//            System.out.println("log file: " + logFile);
//            System.out.println("log file parent: " + logFile.getParentFile());
            if (null != logFile.getParentFile()) {
                logFile.getParentFile().mkdirs();
            }

//            System.out.println("Log file: " + logFile.getAbsolutePath());
            PrintStream stream = new PrintStream(logFile);
            Iterator<Calculable> iterator = files.iterator();
            File current;
            while (iterator.hasNext()) {
                current = iterator.next().getOutputFile();
                if (checkExistence && !current.exists()) {
                    continue;
                }
                stream.println(current);
            }
        } catch (Exception exc) {
            exc.printStackTrace();
        }
    }
//    public void performCalculation(Calculable[] files, File macroFileEqui, File macroFilePhase, File macroFileFigure) {
//        List<Calculable> listEqui = new ArrayList<Calculable>();
//        List<Calculable> listPhase = new ArrayList<Calculable>();
//        List<Calculable> listFigure = new ArrayList<Calculable>();
//        for (int i = 0; i < files.length; i++) {
//            if (files[i] instanceof EquilibFile) {
//                listEqui.add(files[i]);
//            }
//            if (files[i] instanceof PhaseDiagramFile) {
//                listPhase.add(files[i]);
//            }
//            if (files[i] instanceof FigureFile) {
//                listFigure.add(files[i]);
//            }
//        }
//        
//        if (!listFigure.isEmpty()) {
//            try {
//                PrintStream streamFigure = new PrintStream(macroFileFigure);
////                Iterator<Calculable> iterator = listFigure.iterator();
////                while (iterator.hasNext()) {
////                    
////                }
//                this.setHideWindow(true);
//                writeMacro(listFigure, streamFigure, true, false);
//                runFigureMacroFile();
//            } catch (Exception exc) {
//                exc.printStackTrace(System.err);
//            }
//        }
//        
//        if (!listEqui.isEmpty()) {
//            try {
//                PrintStream streamEqui = new PrintStream(macroFileEqui);
//                Iterator<Calculable> iterator = listEqui.iterator();
//                EquilibFile current;
//                while (iterator.hasNext()) {
//                    current = (EquilibFile) iterator.next();
//                    current.setExcelOutputFile(this.getExcelOutputFile());
//                    current.setOutputType(this.getEquiOutputType());
////                    ((EquilibFile) iterator.next()).setExcelOutputFile(this.getExcelOutputFile());
//                }
//                writeMacro(listEqui, streamEqui, false, false);
//                runEquiMacroFile();
//            } catch (Exception exc) {
//                exc.printStackTrace(System.err);
//            }
//        }
//        if (!listPhase.isEmpty()) {
//            try {
//                PrintStream streamPhase = new PrintStream(macroFilePhase);
//                writeMacro(listPhase, streamPhase, false, false);
//                runPhaseMacroFile();
//            } catch (Exception exc) {
//                exc.printStackTrace(System.err);
//            }
//        }
//    }

    private void writeMacro(List<Calculable> files, PrintStream outStream) {
        writeMacro(files, outStream, this.isHideWindow(), this.isHideMacro());
    }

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
// C:\FactSage\EquiSage.exe /PHASEDIAGRAM /MACRO c:\_STUDY\ECOLE_POLITECH\Evgenii\Calculation\_OPT_NAS\NAS_Sections.mac

    private void runFigureMacroFile() {
        StringBuilder command = new StringBuilder();
//        command.append("cmd.exe /c ");
        command.append("cd ");
        command.append(this.getFigureFactSagePath());
        command.append('\\');
        command.append(" && ");
        command.append(this.getFigureFactSagePath());
//        command.append("\\EquiSage.exe ");
        command.append("\\");
        command.append(FactSageManager.FACTSAGE_EXE);
        command.append(" /PHASEDIAGRAM /MACRO ");
        command.append(this.getFigureMacroFile());
        if (this.isUseFigureBatch()) {
            writeBatch(this.getFigureBatch(), command.toString());
        }
        runProcess(command.toString());
    }

    private void runPhaseMacroFile() {
        StringBuilder command = new StringBuilder();
//        command.append("cmd.exe /c ");
        command.append("cd ");
        command.append(this.getPhaseFactSagePath());
        command.append('\\');
        command.append(" && ");
        command.append(this.getPhaseFactSagePath());
//        command.append("\\EquiSage.exe ");
        command.append("\\");
        command.append(FactSageManager.FACTSAGE_EXE);
        command.append(" /PHASEDIAGRAM /MACRO ");
        command.append(this.getPhaseMacroFile());
        if (this.isUsePhaseBatch()) {
            writeBatch(this.getPhaseBatch(), command.toString());
        }
        runProcess(command.toString());
    }

    private void runEquiMacroFile() {
        StringBuilder command = new StringBuilder();
//        command.append("cmd.exe /c ");
        command.append("cd ");
        command.append(this.getEquiFactSagePath());
        command.append('\\');
        command.append(" && ");
        command.append(this.getEquiFactSagePath());
//        command.append("\\EquiSage.exe ");
        command.append("\\");
        command.append(FactSageManager.FACTSAGE_EXE);
        command.append(" /EQUILIB /MACRO ");
        command.append(this.getEquiMacroFile());
        if (this.isUseEquiBatch()) {
            writeBatch(this.getEquiBatch(), command.toString());
        }
        runProcess(command.toString());
    }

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

    private void writeBatch(File file, String command) {
        try {
            PrintStream stream = new PrintStream(file);
            stream.println(command);
            stream.flush();
            stream.close();
        } catch (FileNotFoundException exc) {
            exc.printStackTrace();
        }
    }

    public void extractFigureFiles() {
        if (this.listPhase.isEmpty()) {
            return;
        }
        PhaseDiagramFile current;
        Iterator<Calculable> iterator = this.listPhase.iterator();
        while (iterator.hasNext()) {
            current = (PhaseDiagramFile) iterator.next();
            current.extractFigureFile();
            if (!this.isKeepCopies()) {
                current.removeFigureFile();
            }
        }
        if (this.isLogPhaseNames()) {
            writeLog(listPhase, this.getPhaseLogFile(), true);
        }
    }

    public void importFigureFiles() {
        if (this.listPhase.isEmpty()) {
            return;
        }
        PhaseDiagramFile current;
        Iterator<Calculable> iterator = this.listPhase.iterator();
        if (this.isKeepCopies()) {
            while (iterator.hasNext()) {
                current = (PhaseDiagramFile) iterator.next();
                current.appendFigureFile(current.getOutputFile());

            }
        } else {
            Thread thread = new Thread(new FigurePlacer(this.listPhase));
            thread.start();
        }
    }

    public void deleteFigures() {
        for (int i = 0; i < this.listPhase.size(); i++) {
            if (this.listPhase.get(i).getOutputFile().delete()) {
                System.err.println("Warning: " + this.listPhase.get(i).getOutputFile() + " was deleted");
            }
        }
    }

    public boolean existFigures() {
        for (int i = 0; i < this.listPhase.size(); i++) {
            if (this.listPhase.get(i).getOutputFile().exists()) {
                return true;
            }
        }
        return false;
    }

    class FigurePlacer implements Runnable {

        private final List<PhaseDiagramFile> files;

        public FigurePlacer(List<Calculable> files) {
            this.files = new ArrayList<PhaseDiagramFile>();
            for (int i = 0; i < files.size(); i++) {
                this.files.add((PhaseDiagramFile) files.get(i));
            }
        }
//        public FigurePlacer(List<Calculable> files){}

        @Override
        public void run() {
            for (int i = 0; i < this.files.size(); i++) {
                boolean performed = false;
                while (true) {
//                    try {
//                        Thread.sleep(100);
                    if (!performed && this.files.get(i).getOutputFile().exists()) {
//                        System.out.println("Operation with " + this.files.get(i).getOutputFile());
                        this.files.get(i).appendFigureFile(this.files.get(i).getOutputFile());
                        performed = true;
                    }
                    if (performed && this.files.get(i).getOutputFile().delete()) {
//                        System.out.println(this.files.get(i).getOutputFile() + " was deleted");
                        break;
                    }
//                        if (this.files.get(i).getOutputFile().canWrite()) {
//                            this.files.get(i).appendFigureFile(this.files.get(i).getOutputFile());
//                            System.out.println("The thread is activated, i = " + i);
//                            System.out.println(this.files.get(i).getOutputFile().delete());
//                            break;
//                        }
//                    } catch (InterruptedException exc) {
//                        exc.printStackTrace(System.err);
//                    }
                }
            }
        }
    }
}
