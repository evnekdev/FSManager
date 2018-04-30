/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;

/**
 * The Calculable interface declares methods required for any file which can be calculated with aid of FactSage macros.
 *
 * @author evnek
 */
public interface Calculable {

    // determines if the file is a valid for calculation in FactSage
    /** @return true if the file is valid for calculation (it exists and has corresponding format)*/
    public boolean isValid();

//    public String getOutputName();
    /** @param file defines the directory in which the calculated file will reside. By default, the output will be in the same directory as the original 
     * calculation file
     */
    public void setOutputDir(File file);
    /**
     * @return returns the user-defined output directory, null by default (in that case, use getOutputFile())
     */
    public File getOutputDir();
    /** @return returns the file to which output is going to be written*/
    public File getOutputFile();
    /** @return returns part of the macro file corresponding to loading of the file, calculation and saving of the output by FactSage*/
    public String getMacroContent();

    /**
     * @return true if file is activated (i.e. will be included in a macro if valid)
     * @see macro.Calculable
     */
    boolean isActive();

    /**
     * @param isactive if set to false, the file will be switched off from a macro
     */
    void setActive(boolean isactive);
}
