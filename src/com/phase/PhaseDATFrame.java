/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.phase;

import macro.Calculable;
import macro.FactSageManager;
import macro.PhaseDiagramFile;
import macro.FactSageManagerWithSettings;
import com.GraphicsScaler;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

/**
 *
 * @author evnek
 */
public class PhaseDATFrame extends JFrame {

    public static final int FRAME_WIDTH = 360;
    public static final int FRAME_HEIGHT = 100;
    public static final String FRAME_TITLE = "Phas*.DAT Manager";
    final String buttonCalculateText = "Calculate";
    final String buttonCalculateToolTipText = "Calculate the selected Phas*.DAT files";
    final Dimension panelSize = new Dimension(100, 60);
    final Dimension buttonCalculateDimension = new Dimension(60, 26);
    final String buttonExtractText = "Extract";
    final String buttonExtractToolTipText = "Extract the figures from the Phas*.DAT files into Phas*.FIG";
    final Dimension buttonExtractDimension = new Dimension(60, 26);
    final String buttonImportText = "Import";
    final String buttonImportToolTipText = "Include the corresponding Phas*.FIG files into the Phas*.DAT";
    final Dimension buttonImportDimension = new Dimension(60, 26);
    final String checkExtractText = "Keep copies";
    final String checkExtractToolTipText = "Select if you want to keep the original figures inside the Phas*.DAT files";
    final String checkImportText = "Keep copies";
    final String checkImportToolTipText = "Select if you want to keep the original Phas*.FIG files";
    final String radioInsideText = "Save inside ";
    final String radioInsideToolTextTip = "The resulting figures will be saved inside the Phas*.DAT files";
    final String radioOutsideText = "Save outside";
    final String radioOutsideToolTextTip = "The resulting figures will be stored separately as Phas*.FIG files";

    private JButton buttonCalculate, buttonExtract, buttonImport;
    private JPanel panelCalculate, panelExtract, panelImport, panelRadio;
    private JCheckBox checkExtract, checkImport;
    private JRadioButton radioInside, radioOutside;

//    private final List<PhaseDiagramFile> fileList = new ArrayList<PhaseDiagramFile>();

    private final FactSageManager manager;

    public PhaseDATFrame(FactSageManager manager) {
        // the main frame 
        super();
        this.manager = manager;
        this.setTitle(PhaseDATFrame.FRAME_TITLE);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(new Dimension(PhaseDATFrame.FRAME_WIDTH, PhaseDATFrame.FRAME_HEIGHT));
        this.setResizable(false);
//        this.setLayout(new GridLayout(1, 3));
        this.setLayout(new FlowLayout());
        this.setLocationRelativeTo(null);
        // buttons
        buttonCalculate = prepareButton(this.buttonCalculateDimension,
                this.buttonCalculateText, this.buttonCalculateToolTipText);

        buttonExtract = prepareButton(this.buttonExtractDimension,
                this.buttonExtractText, this.buttonExtractToolTipText);

        buttonImport = prepareButton(this.buttonImportDimension,
                this.buttonImportText, this.buttonImportToolTipText);

        putActions();

        // radio buttons
        radioInside = new JRadioButton();
        radioInside.setText(this.radioInsideText);
        radioInside.setToolTipText(this.radioInsideToolTextTip);
        System.out.println("save inside: " + manager.isSaveInside());
        radioInside.setSelected(this.manager.isSaveInside());
        radioOutside = new JRadioButton();
        radioOutside.setText(this.radioOutsideText);
        radioOutside.setToolTipText(this.radioOutsideToolTextTip);
        radioOutside.setSelected(!this.manager.isSaveInside());

        ButtonGroup group = new ButtonGroup();
        group.add(radioInside);
        group.add(radioOutside);

        panelRadio = new JPanel();
        panelRadio.setLayout(new GridLayout(2, 1));
        panelRadio.add(radioInside);
        panelRadio.add(radioOutside);

        // check boxes
        checkExtract = new JCheckBox();
        checkImport = new JCheckBox();
        checkExtract.setText(this.checkExtractText);
        checkExtract.setToolTipText(this.checkExtractToolTipText);
        checkExtract.setSelected(this.manager.isKeepCopies());
        checkImport.setText(this.checkImportText);
        checkImport.setToolTipText(this.checkImportToolTipText);
        checkImport.setSelected(this.manager.isKeepCopies());

        // hierarchical panels
        panelCalculate = new JPanel();
        panelCalculate.setPreferredSize(this.panelSize);
        panelCalculate.setLayout(new BorderLayout());
        panelCalculate.add(panelRadio);
        panelCalculate.add(buttonCalculate, BorderLayout.SOUTH);

        panelExtract = new JPanel();
        panelExtract.setPreferredSize(this.panelSize);
        panelExtract.setLayout(new BorderLayout());
        panelExtract.add(checkExtract, BorderLayout.CENTER);
        panelExtract.add(buttonExtract, BorderLayout.SOUTH);

        panelImport = new JPanel();
        panelImport.setPreferredSize(this.panelSize);
        panelImport.setLayout(new BorderLayout());
        panelImport.add(checkImport, BorderLayout.CENTER);
        panelImport.add(buttonImport, BorderLayout.SOUTH);

        // add all the components to the main frame
        this.getContentPane().add(panelCalculate);
        this.getContentPane().add(panelExtract);
        this.getContentPane().add(panelImport);

        this.setVisible(true);
    }

    private JButton prepareButton(Dimension dim, String text, String toolTipText) {
        JButton button = new JButton();
        button.setSize(dim);
        button.setPreferredSize(dim);
        button.setText(text);
        button.setToolTipText(toolTipText);
        return button;
    }

    private void putActions() {
        // desactivate the other buttons then one of them is under the cursor
        this.buttonCalculate.addMouseListener(new CustomMouseListener());
        this.buttonExtract.addMouseListener(new CustomMouseListener());
        this.buttonImport.addMouseListener(new CustomMouseListener());
        this.buttonCalculate.addActionListener(new CustomActionListener());
        this.buttonExtract.addActionListener(new CustomActionListener());
        this.buttonImport.addActionListener(new CustomActionListener());
    }

//    @Override
//    public void setVisible(boolean visible){
//    if (visible){
//    GraphicsScaler.INSTANCE.scaleContainer(this);
//    GraphicsScaler.INSTANCE.scaleContainer(this.getContentPane());
//    }
//    super.setVisible(visible);
//    }
//    
    class CustomMouseListener implements MouseListener {

        @Override
        public void mouseExited(MouseEvent event) {
            if (event.getSource() == buttonCalculate) {
                buttonExtract.setEnabled(true);
                buttonImport.setEnabled(true);
                checkExtract.setEnabled(true);
                checkImport.setEnabled(true);
            }
            if (event.getSource() == buttonExtract) {
                buttonCalculate.setEnabled(true);
                buttonImport.setEnabled(true);
                checkImport.setEnabled(true);
                radioInside.setEnabled(true);
                radioOutside.setEnabled(true);
            }
            if (event.getSource() == buttonImport) {
                buttonCalculate.setEnabled(true);
                buttonExtract.setEnabled(true);
                checkExtract.setEnabled(true);
                radioInside.setEnabled(true);
                radioOutside.setEnabled(true);
            }
        }

        @Override
        public void mouseEntered(MouseEvent event) {
            if (event.getSource() == buttonCalculate) {
                buttonExtract.setEnabled(false);
                buttonImport.setEnabled(false);
                checkExtract.setEnabled(false);
                checkImport.setEnabled(false);
            }
            if (event.getSource() == buttonExtract) {
                buttonCalculate.setEnabled(false);
                buttonImport.setEnabled(false);
                checkImport.setEnabled(false);
                radioInside.setEnabled(false);
                radioOutside.setEnabled(false);
            }
            if (event.getSource() == buttonImport) {
                buttonCalculate.setEnabled(false);
                buttonExtract.setEnabled(false);
                checkExtract.setEnabled(false);
                radioInside.setEnabled(false);
                radioOutside.setEnabled(false);
            }
        }

        @Override
        public void mouseReleased(MouseEvent event) {
            // do nothing
        }

        @Override
        public void mousePressed(MouseEvent event) {
            // do nothing
        }

        @Override
        public void mouseClicked(MouseEvent event) {
            // do nothing
        }
    }
//    
//    public void setFiles(List<PhaseDiagramFile> files) {
//        this.fileList.addAll(files);
//    }

    class CustomActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == buttonCalculate) {
                calculate(radioInside.isSelected());
            }
            if (event.getSource() == buttonExtract) {
//                extractFigureFiles(checkExtract.isSelected());
                manager.setKeepCopies(checkExtract.isSelected());
                manager.extractFigureFiles();
            }
            if (event.getSource() == buttonImport) {
//                importFigureFiles(checkImport.isSelected());
                manager.setKeepCopies(checkImport.isSelected());
                manager.importFigureFiles();
            }
            dispose();
        }
    }

//    private void extractFigureFiles(boolean keepcopies) {
//        for (int i = 0; i < this.fileList.size(); i++) {
//            this.fileList.get(i).extractFigureFile();
//            if (!keepcopies) {
//                this.fileList.get(i).removeFigureFile();
//            }
//        }
//    }
//    private void importFigureFiles(boolean keepcopies) {
//        for (int i = 0; i < this.fileList.size(); i++) {
//            this.fileList.get(i).appendFigureFile(this.fileList.get(i).getOutputFile());
//            if (!keepcopies) {
////                System.out.println("Delete status: " + this.fileList.get(i).getOutputFile().delete());
////                while(!this.fileList.get(i).getOutputFile().delete()){};
////                System.out.println("Status: deleted");
//                this.fileList.get(i).getOutputFile().delete();
//            }
//        }
//    }
    private void calculate(boolean saveinside) {
        if (saveinside) {
            if (manager.existFigures()) {
                deleteDialog();
            }            
        }
        manager.setSaveInside(saveinside);
            manager.performPhaseDiagramCalculation();
//        FactSageManager manager = new FactSageManagerWithSettings();
//        manager.performCalculation(this.fileList.toArray(new Calculable[this.fileList.size()]));
    }


    private void deleteDialog() {
        int response = JOptionPane.showConfirmDialog(null, "To proceed, the program needs to delete the existing Phas*.FIG files.", "Confirm", JOptionPane.OK_CANCEL_OPTION);
        if (response == JOptionPane.OK_OPTION) {
//            manager.deleteFigures();
        }
        if (response == JOptionPane.CANCEL_OPTION) {
            this.dispose();
        }
        if (response == JOptionPane.CLOSED_OPTION) {
//            System.exit(0);
        }
    }

}
