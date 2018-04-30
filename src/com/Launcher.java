/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com;

import macro.FactSageManagerWithSettings;
import macro.FactSageManager;
import macro.Calculable;
import macro.EquilibFile;
import macro.PhaseDiagramFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author evnek
 */
public class Launcher {

    public void processInput(String[] args) {
        try {
            Scanner scanner = new Scanner(new File(args[0]));
            scanner.useDelimiter("\r\n");
            List<String> list = new ArrayList<String>();

            String current;
            while (scanner.hasNext()) {
                current = scanner.next();
//                System.out.println(current);
                list.add(current);
            }

            scanner.close();
            this.processFileNames(list.toArray(new String[list.size()]));
        } catch (FileNotFoundException exc) {
            exc.printStackTrace(System.err);
        }
    }

    public void processFileNames(String[] names) {
//        for (String string : args) {
//            System.out.println(string);
//        }

        List<Calculable> listEqui = new ArrayList<Calculable>();
        List<Calculable> listPhase = new ArrayList<Calculable>();
        for (int i = 0; i < names.length; i++) {
            if (EquilibFile.isValidName(names[i])) {
                listEqui.add(new EquilibFile(names[i]));
                continue;
            }
            if (PhaseDiagramFile.isValidName(names[i])) {
                listPhase.add(new PhaseDiagramFile(names[i]));
            }
        }
        List<Calculable> listAll = new ArrayList<Calculable>();
        listAll.addAll(listEqui);
        listAll.addAll(listPhase);
        FactSageManager manager = new FactSageManagerWithSettings();
//        manager.performCalculation(listAll.toArray(new Calculable[listAll.size()]));
    }

//    public static void testConsole() {
//        System.out.println("This is a test message to be sure that the external console is used\n");
//    }

    public static void main(String[] args) {
//        Launcher.testConsole();
        new Launcher().processInput(args);
    }

}
