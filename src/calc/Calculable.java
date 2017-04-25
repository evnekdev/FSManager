/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calc;

import java.io.File;

/**
 *
 * @author evnek
 */
public interface Calculable {

    // determines if the file is a valid for calculation in FactSage
    public boolean isValid();

//    public String getOutputName();
    public void setOutputDir(File file);
    
    public File getOutputDir();
    
    public File getOutputFile();

    public String getMacroContent();
}
