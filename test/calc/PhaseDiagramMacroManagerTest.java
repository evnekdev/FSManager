/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calc;

import macro.PhaseDiagramFile;
import macro.PhaseDiagramMacroManager;
import java.io.File;

/**
 *
 * @author evnek
 */
public class PhaseDiagramMacroManagerTest {

    public static void main(String[] args) {
        PhaseDiagramFile file = new PhaseDiagramFile("c:\\_STUDY\\ECOLE_POLITECH\\Borates\\Calculation\\EXP_B-Na-O\\PhasDOX71_B-Na-O_Na2O-B2O3.DAT");
        PhaseDiagramMacroManager manager = new PhaseDiagramMacroManager();
        manager.setFactSagePath(new File("c:\\FactSage70"));
        manager.addFile(file);
        manager.setSaveInside(true);
        manager.setKeepCopies(true);
//    manager.calculate();
        manager.extractFigureFiles();
        manager.importFigureFiles();
    }

}
