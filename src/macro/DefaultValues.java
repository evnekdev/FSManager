/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package macro;

import java.io.File;

/**
 *
 * @author evnek
 */
public class DefaultValues {
    
    static public final File DEFAULT_EXCEL_OUTPUT_FILE = new File("Equilib.xls");
    static public final File DEFAULT_FACTSAGE_EQUI = new File("c:\\FactSage64\\");
    static public final File DEFAULT_FACTSAGE_PHASE = new File("c:\\FactSage64\\");
    static public final File DEFAULT_FACTSAGE_FIGURE = new File("c:\\FactSage64\\");
    static public final File DEFAULT_MACRO_EQUI = new File("FSManagerEquiRun.mac");
    static public final File DEFAULT_MACRO_PHASE = new File("FSManagerPhaseRun.mac");
    static public final File DEFAULT_MACRO_FIGURE = new File("FSManagerFigureRun.mac");
    static public final File DEFAULT_LOG_EQUI = new File("EquiNames.txt");
    static public final File DEFAULT_LOG_PHASE = new File("PhaseNames.txt");
    static public final File DEFAULT_LOG_FIGURE = new File("FigureNames.txt");
    static public final EquilibOutputType DEFAULT_EQUILIB_OUTPUT_TYPE = EquilibOutputType.XLS;
    static public final String MACRO_EXTENSION = "mac";
    static public final String BATCH_EXTENSION = "bat";
    static public final String FACTSAGE_EXE = "EquiSage.exe";
    
    
    private DefaultValues() {}
}
