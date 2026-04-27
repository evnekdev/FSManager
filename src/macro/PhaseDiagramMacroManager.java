/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author evnek
 */
public class PhaseDiagramMacroManager extends MacroManager {

    private boolean saveinside = false;
    private boolean keepcopies = true;

    /**
     * {@inheritDoc }
     */
    @Override
    protected Class<? extends Calculable> getAcceptedCalculable() {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return PhaseDiagramFile.class;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    protected void configureBeforeCalculation(Calculable file) {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
// nothing to do
    }

    /**
     * {@inheritDoc }
     */
    @Override
    protected String getCommandPart() {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return " /PHASEDIAGRAM /MACRO";
    }

    /**
     * @return true if the calculated figures are to be saved inside the corresponding Phas*.DAT files
     */
    public boolean isSaveInside() {
        return this.saveinside;
    }
    
    /**
     * @param saveinside true if the calculated figures are to be saved inside the corresponding Phas*.DAT files
     */
    public void setSaveInside(boolean saveinside) {
        this.saveinside = saveinside;
    }

    /**
     *  @return true if copies of figures are to be kept in the corresponding Phas*.DAT files after extraction
     */
    public boolean isKeepCopies() {
        return this.keepcopies;
    }

    /**
     * @param keepcopies true if copies of figures are to be kept in the corresponding Phas*.DAT files after extraction
     */
    public void setKeepCopies(boolean keepcopies) {
        this.keepcopies = keepcopies;
    }

    @Override
    public File getDefaultFactSagePath() {
        return DefaultValues.DEFAULT_FACTSAGE_PHASE;
    }

    @Override
    public File getDefaultMacroFile() {
        return DefaultValues.DEFAULT_MACRO_PHASE;
    }

    @Override
    public File getDefaultLogFile() {
        return DefaultValues.DEFAULT_LOG_PHASE;
    }

    
    
    
    /**
     * {@inheritDoc }
     */
    @Override
    public void calculate() {
        if (this.listFiles.isEmpty()) {
            return;
        }
        if (this.isSaveInside()) {
            deleteFigures();
            FigurePlacer placer = new FigurePlacer(this.listFiles);
            Thread thread = new Thread(placer);
            thread.start();
        }
        super.calculate();
    }

    /**
     * if there are figures appended in the Phas*.DAT files, their are written
     * into separate Phas*.FIG files. The appended figures are kept if {@link #isKeepCopies()
     * } returns true
     */
    public void extractFigureFiles() {
        if (this.listFiles.isEmpty()) {
            return;
        }
        PhaseDiagramFile current;
        Iterator<Calculable> iterator = this.listFiles.iterator();
        while (iterator.hasNext()) {
            current = (PhaseDiagramFile) iterator.next();
            if (this.isCreateMissingDirectory() && null != current.getOutputFile().getParentFile()) {
                current.getOutputFile().getParentFile().mkdirs();
            }
            current.extractFigureFile();
            if (!this.isKeepCopies()) {
                current.removeFigureFile();
            }
        }
        if (this.isLogNames()) {
            writeLog(listFiles, this.getLogFile(), true);
        }
    }

    /**
     * looks for Phas*.DAT files in a separate thread and appends their content
     * to the Phas*.DAT files
     *
     * @see #importFigureFiles()
     */
    public void importFigureFiles() {
        if (this.listFiles.isEmpty()) {
            return;
        }
        PhaseDiagramFile current;
        Iterator<Calculable> iterator = this.listFiles.iterator();
        if (this.isKeepCopies()) {
            while (iterator.hasNext()) {
                current = (PhaseDiagramFile) iterator.next();
                current.appendFigureFile(current.getOutputFile());

            }
        } else {
            Thread thread = new Thread(new FigurePlacer(this.listFiles));
            thread.start();
        }
    }

    /**
     * deletes Phas*.FIG files (if they exist) for the corresponding Phas*.DAT
     * files
     */
    public void deleteFigures() {
        for (int i = 0; i < this.listFiles.size(); i++) {
            if (this.listFiles.get(i).getOutputFile().delete()) {
                System.err.println("Warning: " + this.listFiles.get(i).getOutputFile() + " was deleted");
            }
        }
    }

    /**
     * checks if at least one Phas*.FIG exists for the list of the Phas*.DAT files
     *
     * @return true if Phas*.FIG exist
     */
    public boolean existFigures() {
        for (int i = 0; i < this.listFiles.size(); i++) {
            if (this.listFiles.get(i).getOutputFile().exists()) {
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

        /**
         * looks for newly calculated files in a separate thread and appends
         * their content to the calculation files
         *
         * @see #importFigureFiles()
         */
        @Override
        public void run() {
            for (int i = 0; i < this.files.size(); i++) {
                boolean performed = false;
                while (true) {
                    if (!performed && this.files.get(i).getOutputFile().exists()) {
                        this.files.get(i).appendFigureFile(this.files.get(i).getOutputFile());
                        performed = true;
                    }
                    if (performed && this.files.get(i).getOutputFile().delete()) {
                        break;
                    }
                }
            }
        }
    }
}
