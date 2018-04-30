/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.equi;

import macro.EquilibFile;
import macro.EquilibOutputType;
import macro.FactSageManager;
import com.GraphicsScaler;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author evnek
 */
public class EquiDATFrame extends JFrame {

    public static final int FRAME_WIDTH = 300;
    public static final int FRAME_HEIGHT = 100;
//    public static final EquilibOutputType DEFAULT_TYPE = EquilibOutputType.XLS;
    public static final String FRAME_TITLE = "Equi*.DAT Manager";
    final String buttonCalculateText = "Calculate";
    final String buttonCancelText = "Cancel";
    final Dimension buttonCalculateSize = new Dimension(60, 26);
    final Dimension buttonCancelSize = new Dimension(60, 26);
    final String labelText = "Select the output format";
    private final JButton buttonCalculate, buttonCancel;
    private final JComboBox comboType;
    private final JLabel labelInfo;
    private final JPanel panelCenter, panelSouth;
    private final List<EquilibFile> fileList = new ArrayList<EquilibFile>();

    private final FactSageManager manager;

    public EquiDATFrame(FactSageManager manager) {
        // the main frame
        super();
        this.manager = manager;
        this.setTitle(EquiDATFrame.FRAME_TITLE);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(new Dimension(EquiDATFrame.FRAME_WIDTH, EquiDATFrame.FRAME_HEIGHT));
        this.setResizable(false);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);
        // buttons
        buttonCalculate = new JButton();
        buttonCalculate.setSize(this.buttonCalculateSize);
        buttonCalculate.setText(this.buttonCalculateText);
        buttonCancel = new JButton();
        buttonCancel.setSize(this.buttonCancelSize);
        buttonCancel.setText(this.buttonCancelText);

        putActions();

        // combo box
        comboType = new JComboBox(EquilibOutputType.values());
//        comboType.setSelectedItem(EquiDATFrame.DEFAULT_TYPE);
comboType.setSelectedItem(manager.getEquiOutputType());
        labelInfo = new JLabel(this.labelText);
        // panels
        panelCenter = new JPanel();
        panelCenter.setLayout(new FlowLayout());
        panelCenter.add(labelInfo);
        panelCenter.add(comboType);

        panelSouth = new JPanel();
        panelSouth.setLayout(new FlowLayout());
        panelSouth.add(buttonCalculate);
        panelSouth.add(buttonCancel);

        // add all the components to the main frame
        this.getContentPane().add(panelCenter, BorderLayout.CENTER);
        this.getContentPane().add(panelSouth, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    private void putActions() {
        this.buttonCalculate.addActionListener(new CustomActionListener());
        this.buttonCancel.addActionListener(new CustomActionListener());
    }

//    @Override
//    public void setVisible(boolean visible){
//    if (visible){
//    GraphicsScaler.INSTANCE.scaleContainer(this);
//    GraphicsScaler.INSTANCE.scaleContainer(this.getContentPane());
//    }
//    super.setVisible(visible);
//    }
//    public void setFiles(List<EquilibFile> files) {
//        this.fileList.addAll(files);
//    }
    class CustomActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == buttonCalculate) {
                calculate();
            }
            if (event.getSource() == buttonCancel) {
                System.exit(0);
            }
            dispose();
        }

    }

    private void calculate() {
        // set the chosen Output type
        manager.setEquiOutputType((EquilibOutputType) comboType.getSelectedItem());
        this.manager.performEquilibCalculation();
    }
}
