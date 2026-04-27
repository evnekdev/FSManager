/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;

/**
 * Performs <i>Equilib</i> macro calculations with possibility of output in four different formats: xls, xml, tab and res.
 * @see macro.EquilibOutputType
 * @author evnek
 * @since 1.1
 */
public class EquilibMacroManager extends MacroManager {

    private File excelOutputFile;
    private EquilibOutputType equiOutputType;

    public EquilibMacroManager() {
        super();
        excelOutputFile = null;
        equiOutputType = null;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    protected Class<? extends Calculable> getAcceptedCalculable() {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return EquilibFile.class;
    }
    /**
     * {@inheritDoc}
     * sets output type and Excel output file
     */
    @Override
    protected void configureBeforeCalculation(Calculable file) {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        EquilibFile equiFile = (EquilibFile) file;
        equiFile.setOutputType(this.getEquiOutputType()); // if null, will not be accepted
        equiFile.setExcelOutputFile(this.getExcelOutputFile()); // if null, will not be accepted
    }
    
    /**
     * {@inheritDoc }
     */
    @Override
    protected String getCommandPart() {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return " /EQUILIB /MACRO";
    }
    /**
     * @return defaults Excel output file
     * @deprecated 
     */
    public File getDefaultExcelOutputFile() {
        return DefaultValues.DEFAULT_EXCEL_OUTPUT_FILE;
    }
    /**
     * @return Excel output file which will be forced upon all {@link EquilibFile}, if null, each {@link EquilibFile} will have its own output file
     */
    public File getExcelOutputFile() {
        return this.excelOutputFile;
    }
    /**
     * @return output type which will be forced upon all {@link EquilibFile}, if null, each {@link EquilibFile} will have its own output type
     * @see EquilibOutputType
     */
    public EquilibOutputType getEquiOutputType() {
        return equiOutputType;
    }
    /**
     * @param equiOutputType output type which will be forced upon all {@link EquilibFile}; if null, each {@link EquilibFile} will have its own output type
     * @see EquilibOutputType
     */
    public void setEquiOutputType(EquilibOutputType equiOutputType) {
        // null indicates that the type will be defined by the EquilibFile
//        if (null != equiOutputType) {
        this.equiOutputType = equiOutputType;
//        }
    }
    /**
     * @param file Excel output file which will be forced upon all {@link EquilibFile}; if null, each {@link EquilibFile} will have its own output file
     */
    public void setExcelOutputFile(File file) {
        // null indicates that the file will be defined by the EquilibFile
//        if (null == file) {
//            return;
//        }
//        if (file.exists() && !file.isFile()) {
//            System.err.println(file.toString() + " is not a file");
//            return;
//        }
        this.excelOutputFile = file;
    }

    @Override
    public File getDefaultFactSagePath() {
        return DefaultValues.DEFAULT_FACTSAGE_EQUI;
    }

    @Override
    public File getDefaultMacroFile() {
        return DefaultValues.DEFAULT_MACRO_EQUI;
    }

    @Override
    public File getDefaultLogFile() {
        return DefaultValues.DEFAULT_LOG_EQUI;
    }
    
    
}
