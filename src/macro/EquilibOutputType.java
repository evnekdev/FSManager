/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

/**
 * Enumeration of all possible output types which can be calculated for Equilib Equi*.DAT files
 * @author evnek
 * @see macro.EquilibFile
 */
public enum EquilibOutputType {
    // possible file formats to save to
    /**
     * XML files.
     */
    XML, 
    /**
     * tabulated text output.
     */
    TAB, 
    /**
     * <i>FactSage</i> RESults files.
     */
    RES, 
    /**
     * Excel output.
     */
    XLS;
}
