/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com;

import com.phase.PhaseDATFrame;
import com.equi.EquiDATFrame;
import macro.Calculable;
import macro.EquilibFile;
import macro.FigureFile;
import macro.PhaseDiagramFile;
import com.fig.gui.MergeFrame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;

/**
 *
 * @author evnek
 */
public class LauncherWithGUI extends Launcher {

    @Override
    public void processFileNames(String[] names) {
        List<EquilibFile> listEqui = new ArrayList<EquilibFile>();
        List<PhaseDiagramFile> listPhase = new ArrayList<PhaseDiagramFile>();
        List<FigureFile> listFigure = new ArrayList<FigureFile>();
        for (int i = 0; i < names.length; i++) {
            if (EquilibFile.isValidName(names[i])) {
                listEqui.add(new EquilibFile(names[i]));
                continue;
            }
            if (PhaseDiagramFile.isValidName(names[i])) {
                listPhase.add(new PhaseDiagramFile(names[i]));
            }
            if (FigureFile.isValidName(names[i])){
            listFigure.add(new FigureFile(names[i]));
            }
        }
        if (!listFigure.isEmpty()){
        SwingUtilities.invokeLater(new Runnable(){
        @Override
        public void run(){
//            System.out.println("launching MergeFrame");
//        new MergeFrame().setFiles(listFigure);
        }
        
        });
        
        }
        
        if (!listEqui.isEmpty()) {
//            FactSageManager manager = new FactSageManagerWithSettings();
//            manager.performCalculation(listEqui.toArray(new Calculable[listEqui.size()]));
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
//                    new EquiDATFrame().setFiles(listEqui);
                }
            });
        }
        if (!listPhase.isEmpty()) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
//                    new PhaseDATFrame().setFiles(listPhase);
                }
            });
        }

//        List<Calculable> listAll = new ArrayList<Calculable>();
//        listAll.addAll(listEqui);
//        listAll.addAll(listPhase);
//        FactSageManager manager = new FactSageManagerWithSettings();
//        manager.performCalculation(listAll.toArray(new Calculable[listAll.size()]));
    }

    public static void main(String[] args) {
        new LauncherWithGUI().processInput(args);
    }
}
