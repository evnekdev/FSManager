/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package figure;

import com.fig.FigureMerger;
import macro.FigureFile;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author evnek
 */
public class FigureMergerTest {

    public static void main(String[] args) {
        File config = new File("c:\\FSManager\\config.xml");
        FigureMerger merger = new FigureMerger();
//        merger.addSubs(CustomListTest.generateList());
//        merger.writeSettings(config, true);
//        merger.readSettings(config);
        merger.addFiles(FigureMergerTest.generateFiles());
//        merger.mergeFiles();
//        merger.printSubs();
    }

    public static List<FigureFile> generateFiles(){
    List<FigureFile> list = new ArrayList<FigureFile>();
    list.add(new FigureFile("c:\\_STUDY\\ECOLE_POLITECH\\Evgenii\\Calculation\\EXP_Ca-Na-Si-O\\DOX63i_Ca-Na-Si-O_SiO2-Na2O-CaO_S00.FIG"));
    list.add(new FigureFile("c:\\_STUDY\\ECOLE_POLITECH\\Evgenii\\Calculation\\EXP_Ca-Na-Si-O\\DOX63i_Ca-Na-Si-O_SiO2-Na2O-CaO_S01.FIG"));
    list.add(new FigureFile("c:\\_STUDY\\ECOLE_POLITECH\\Evgenii\\Calculation\\EXP_Ca-Na-Si-O\\DOX63i_Ca-Na-Si-O_SiO2-Na2O-CaO_S02.FIG"));
    list.add(new FigureFile("c:\\_STUDY\\ECOLE_POLITECH\\Evgenii\\Calculation\\EXP_Ca-Na-Si-O\\DOX63i_Ca-Na-Si-O_SiO2-Na2O-CaO_S03.FIG"));
    return list;
    }
}
