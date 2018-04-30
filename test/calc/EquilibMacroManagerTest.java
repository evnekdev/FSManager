/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calc;

import macro.EquilibMacroManager;
import macro.EquilibOutputType;
import macro.EquilibFile;
import java.io.File;

/**
 * 
 * @author evnek
 */
public class EquilibMacroManagerTest {
 
    public static void main(String[] args){
    EquilibFile file1 = new EquilibFile("c:\\_STUDY\\ECOLE_POLITECH\\Borates\\Calculation\\EXP_B-Na-O\\equi70\\Equibn004.DAT");
    EquilibFile file2 = new EquilibFile("c:\\_STUDY\\ECOLE_POLITECH\\Borates\\Calculation\\EXP_B-Na-O\\equi70\\Equibn005.DAT");
    file1.setOutputType(EquilibOutputType.RES);
    EquilibMacroManager manager = new EquilibMacroManager();
    manager.setBatch(new File("c:\\_STUDY\\ECOLE_POLITECH\\Borates\\Calculation\\EXP_B-Na-O\\equi70\\batch"));
    manager.setMacroFile(new File("c:\\_STUDY\\ECOLE_POLITECH\\Borates\\Calculation\\EXP_B-Na-O\\equi70\\macro"));
//    manager.setEquiOutputType(EquilibOutputType.TAB);
    manager.addFile(file1);
    manager.addFile(file2);
    manager.setFactSagePath(new File("c:\\FactSage70"));
    manager.writeBatch();
    manager.writeMacro();
//    manager.calculate();
    }
}
